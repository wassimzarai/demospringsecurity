package com.example.demospringsecurity.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import com.example.demospringsecurity.domain.PasswordResetToken;
import com.example.demospringsecurity.domain.User;
import com.example.demospringsecurity.dto.ForgotPasswordRequest;
import com.example.demospringsecurity.dto.ResetPasswordRequest;
import com.example.demospringsecurity.repository.PasswordResetTokenRepository;
import com.example.demospringsecurity.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class PasswordResetService {

    private final UserRepository userRepository;
    private final PasswordResetTokenRepository tokenRepository;
    private final PasswordEncoder passwordEncoder;
    private final EmailService emailService;

    @Transactional
    public void forgotPassword(ForgotPasswordRequest request) {
        String email = request.getEmail();
        
        // Generic response for security - don't reveal if email exists
        Optional<User> userOpt = userRepository.findByEmail(email);
        
        if (userOpt.isPresent()) {
            User user = userOpt.get();
            
            // Invalidate existing tokens for this user
            tokenRepository.deleteByUserAndUsedFalse(user);
            
            // Generate new token
            String resetToken = UUID.randomUUID().toString();
            
            // Create and save token
            PasswordResetToken passwordResetToken = PasswordResetToken.builder()
                    .token(resetToken)
                    .user(user)
                    .expiresAt(LocalDateTime.now().plusMinutes(15))
                    .used(false)
                    .build();
            
            tokenRepository.save(passwordResetToken);
            
            // Send email
            emailService.sendPasswordResetEmail(email, resetToken);
        }
        // Always return success to prevent email enumeration
    }

    @Transactional
    public void resetPassword(ResetPasswordRequest request) {
        String token = request.getToken();
        String newPassword = request.getNewPassword();
        
        // Find token
        Optional<PasswordResetToken> tokenOpt = tokenRepository.findByToken(token);
        
        if (tokenOpt.isEmpty()) {
            throw new IllegalArgumentException("Token invalide");
        }
        
        PasswordResetToken resetToken = tokenOpt.get();
        
        // Validate token
        if (resetToken.isUsed()) {
            throw new IllegalArgumentException("Token déjà utilisé");
        }
        
        if (resetToken.getExpiresAt().isBefore(LocalDateTime.now())) {
            throw new IllegalArgumentException("Token expiré");
        }
        
        // Update user password
        User user = resetToken.getUser();
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        
        // Mark token as used
        resetToken.setUsed(true);
        tokenRepository.save(resetToken);
        
        // Invalidate other tokens for this user
        tokenRepository.deleteByUserAndUsedFalse(user);
    }
}
