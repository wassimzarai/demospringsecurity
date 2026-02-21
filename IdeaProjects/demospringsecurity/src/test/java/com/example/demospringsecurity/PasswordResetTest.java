package com.example.demospringsecurity;

import com.example.demospringsecurity.domain.PasswordResetToken;
import com.example.demospringsecurity.domain.Role;
import com.example.demospringsecurity.domain.User;
import com.example.demospringsecurity.dto.ForgotPasswordRequest;
import com.example.demospringsecurity.dto.ResetPasswordRequest;
import com.example.demospringsecurity.repository.PasswordResetTokenRepository;
import com.example.demospringsecurity.repository.UserRepository;
import com.example.demospringsecurity.service.PasswordResetService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PasswordResetTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordResetTokenRepository tokenRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private com.example.demospringsecurity.service.EmailService emailService;

    @InjectMocks
    private PasswordResetService passwordResetService;

    private User testUser;
    private PasswordResetToken testToken;

    @BeforeEach
    void setUp() {
        testUser = User.builder()
                .id(1L)
                .email("test@medicare-ai.tn")
                .password("oldPassword")
                .role(Role.VISITOR)
                .build();

        testToken = PasswordResetToken.builder()
                .id(1L)
                .token(UUID.randomUUID().toString())
                .user(testUser)
                .expiresAt(LocalDateTime.now().plusMinutes(15))
                .used(false)
                .createdAt(LocalDateTime.now())
                .build();
    }

    @Test
    void forgotPassword_WithExistingEmail_ShouldSendResetEmail() {
        // Given
        String email = "test@medicare-ai.tn";
        ForgotPasswordRequest request = new ForgotPasswordRequest();
        request.setEmail(email);

        when(userRepository.findByEmail(email)).thenReturn(Optional.of(testUser));
        when(tokenRepository.save(any(PasswordResetToken.class))).thenReturn(testToken);

        // When
        assertDoesNotThrow(() -> passwordResetService.forgotPassword(request));

        // Then
        verify(tokenRepository).deleteByUserAndUsedFalse(testUser);
        verify(tokenRepository).save(any(PasswordResetToken.class));
        verify(emailService).sendPasswordResetEmail(eq(email), any(String.class));
    }

    @Test
    void forgotPassword_WithNonExistingEmail_ShouldNotThrowException() {
        // Given
        String email = "nonexistent@medicare-ai.tn";
        ForgotPasswordRequest request = new ForgotPasswordRequest();
        request.setEmail(email);

        when(userRepository.findByEmail(email)).thenReturn(Optional.empty());

        // When & Then
        assertDoesNotThrow(() -> passwordResetService.forgotPassword(request));
        verify(emailService, never()).sendPasswordResetEmail(any(), any());
    }

    @Test
    void resetPassword_WithValidToken_ShouldUpdatePassword() {
        // Given
        String newPassword = "NewPass123";
        ResetPasswordRequest request = new ResetPasswordRequest();
        request.setToken(testToken.getToken());
        request.setNewPassword(newPassword);

        when(tokenRepository.findByToken(testToken.getToken())).thenReturn(Optional.of(testToken));
        when(passwordEncoder.encode(newPassword)).thenReturn("encodedNewPassword");

        // When
        assertDoesNotThrow(() -> passwordResetService.resetPassword(request));

        // Then
        verify(tokenRepository).findByToken(testToken.getToken());
        verify(passwordEncoder).encode(newPassword);
        verify(userRepository).save(testUser);
        assertTrue(testToken.isUsed());
        verify(tokenRepository).save(testToken);
        verify(tokenRepository).deleteByUserAndUsedFalse(testUser);
    }

    @Test
    void resetPassword_WithInvalidToken_ShouldThrowException() {
        // Given
        String invalidToken = "invalid-token";
        ResetPasswordRequest request = new ResetPasswordRequest();
        request.setToken(invalidToken);
        request.setNewPassword("NewPass123");

        when(tokenRepository.findByToken(invalidToken)).thenReturn(Optional.empty());

        // When & Then
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> passwordResetService.resetPassword(request)
        );

        assertEquals("Token invalide", exception.getMessage());
    }

    @Test
    void resetPassword_WithExpiredToken_ShouldThrowException() {
        // Given
        PasswordResetToken expiredToken = PasswordResetToken.builder()
                .id(1L)
                .token("expired-token")
                .user(testUser)
                .expiresAt(LocalDateTime.now().minusMinutes(1))
                .used(false)
                .createdAt(LocalDateTime.now())
                .build();

        ResetPasswordRequest request = new ResetPasswordRequest();
        request.setToken("expired-token");
        request.setNewPassword("NewPass123");

        when(tokenRepository.findByToken("expired-token")).thenReturn(Optional.of(expiredToken));

        // When & Then
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> passwordResetService.resetPassword(request)
        );

        assertEquals("Token expiré", exception.getMessage());
    }

    @Test
    void resetPassword_WithUsedToken_ShouldThrowException() {
        // Given
        PasswordResetToken usedToken = PasswordResetToken.builder()
                .id(1L)
                .token("used-token")
                .user(testUser)
                .expiresAt(LocalDateTime.now().plusMinutes(15))
                .used(true)
                .createdAt(LocalDateTime.now())
                .build();

        ResetPasswordRequest request = new ResetPasswordRequest();
        request.setToken("used-token");
        request.setNewPassword("NewPass123");

        when(tokenRepository.findByToken("used-token")).thenReturn(Optional.of(usedToken));

        // When & Then
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> passwordResetService.resetPassword(request)
        );

        assertEquals("Token déjà utilisé", exception.getMessage());
    }
}
