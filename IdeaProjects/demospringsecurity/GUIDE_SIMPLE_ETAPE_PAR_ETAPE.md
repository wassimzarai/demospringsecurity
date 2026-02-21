# 📋 GUIDE SIMPLE - FORGOT PASSWORD ÉTAPE PAR ÉTAPE

---

## 🎯 **ÉTAPE 1: CONFIGURATION MAILTRAP**

### 1.1 Allez sur MailTrap
1. Ouvrez votre navigateur → **https://mailtrap.io**
2. Connectez-vous avec votre email et mot de passe
3. Cliquez sur votre projet d'email

### 1.2 Copiez les identifiants SMTP
1. Cliquez sur **"SMTP Settings"** (menu à gauche)
2. Vous verrez 4 informations :
   ```
   Host: smtp.mailtrap.io
   Port: 2525
   Username: [longue chaîne de caractères]
   Password: [longue chaîne de caractères]
   ```
3. **Copiez le Username** (Ctrl+C)
4. **Copiez le Password** (Ctrl+C)

---

## 🔧 **ÉTAPE 2: METTRE À JOUR APPLICATION.PROPERTIES**

### 2.1 Ouvrez le fichier
1. Allez dans votre projet
2. Ouvrez : `src/main/resources/application.properties`

### 2.2 Remplacez les lignes 26-27
Trouvez ces lignes :
```properties
spring.mail.username=votre-username-mailtrap-ici
spring.mail.password=votre-password-mailtrap-ici
```

Remplacez par :
```properties
spring.mail.username=COLLEZ-USERNAME-MAILTRAP-ICI
spring.mail.password=COLLEZ-PASSWORD-MAILTRAP-ICI
```

### 2.3 Sauvegardez
- **Ctrl+S** pour sauvegarder le fichier

---

## 🚀 **ÉTAPE 3: REDÉMARRER L'APPLICATION**

### 3.1 Arrêter l'application
1. Allez dans le terminal où tourne l'application
2. **Ctrl+C** pour l'arrêter

### 3.2 Redémarrer
1. Dans le même terminal :
```bash
mvn spring-boot:run
```
2. **Attendez** le message : `Started DemospringsecurityApplication`

---

## 👤 **ÉTAPE 4: CRÉER UN COMPTE DE TEST**

### 4.1 Ouvrir Postman
1. Lancez Postman
2. Cliquez sur **"+"** pour nouvelle requête

### 4.2 Configurer la requête
- **Méthode :** `POST`
- **URL :** `http://localhost:8080/springsecurity/auth/register`
- **Headers :** `Content-Type: application/json`
- **Body :** Sélectionnez `raw` → `JSON`
- **Contenu :**
```json
{
    "fullName": "Test User",
    "email": "test@medicare-ai.tn",
    "password": "Test123!",
    "role": "VISITOR"
}
```

### 4.3 Envoyer
1. Cliquez sur **"Send"**
2. Vous devez voir : `User created: test@medicare-ai.tn`

---

## 🔄 **ÉTAPE 5: TEST FORGOT PASSWORD**

### 5.1 Nouvelle requête Postman
1. Cliquez sur **"+"** pour nouvelle requête
2. **Méthode :** `POST`
3. **URL :** `http://localhost:8080/springsecurity/auth/forgot-password`
4. **Headers :** `Content-Type: application/json`
5. **Body :** `raw` → `JSON`
6. **Contenu :**
```json
{
    "email": "test@medicare-ai.tn"
}
```

### 5.2 Envoyer
1. Cliquez sur **"Send"**
2. Réponse attendue : `Si le compte existe, un email de réinitialisation sera envoyé`

---

## 📧 **ÉTAPE 6: VÉRIFIER L'EMAIL DANS MAILTRAP**

### 6.1 Retourner sur MailTrap
1. Allez sur **https://mailtrap.io**
2. Ouvrez votre inbox
3. **Cherchez l'email** avec sujet : `MediCare AI — Reset Password`

### 6.2 Extraire le token
1. Ouvrez l'email
2. Vous verrez un lien comme :
   ```
   http://localhost:4200/reset-password?token=a1b2c3d4-e5f6-7890-abcd-ef1234567890
   ```
3. **Copiez le token** : `a1b2c3d4-e5f6-7890-abcd-ef1234567890`

---

## 🔧 **ÉTAPE 7: RESET PASSWORD**

### 7.1 Nouvelle requête Postman
1. **Méthode :** `POST`
2. **URL :** `http://localhost:8080/springsecurity/auth/reset-password`
3. **Headers :** `Content-Type: application/json`
4. **Body :** `raw` → `JSON`
5. **Contenu :**
```json
{
    "token": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "newPassword": "NouveauTest123!"
}
```

### 7.2 Envoyer
1. Cliquez sur **"Send"**
2. Réponse attendue : `Mot de passe réinitialisé avec succès`

---

## ✅ **ÉTAPE 8: VÉRIFICATION FINALE**

### 8.1 Test de connexion
1. **Nouvelle requête Postman**
2. **Méthode :** `POST`
3. **URL :** `http://localhost:8080/springsecurity/auth/login`
4. **Body :**
```json
{
    "email": "test@medicare-ai.tn",
    "password": "NouveauTest123!"
}
```

### 8.2 Résultat
- **Si succès :** Vous recevez un token JWT
- **Si erreur :** Vérifiez les étapes précédentes

---

## 🎯 **RÉCAPITULATIF DES URL**

| Action | Méthode | URL |
|--------|----------|-----|
| Register | POST | `http://localhost:8080/springsecurity/auth/register` |
| Forgot Password | POST | `http://localhost:8080/springsecurity/auth/forgot-password` |
| Reset Password | POST | `http://localhost:8080/springsecurity/auth/reset-password` |
| Login | POST | `http://localhost:8080/springsecurity/auth/login` |

---

## ✅ **CHECKLIST**

- [ ] Identifiants MailTrap copiés
- [ ] application.properties mis à jour
- [ ] Application redémarrée
- [ ] Compte de test créé
- [ ] Forgot password envoyé
- [ ] Email reçu dans MailTrap
- [ ] Token copié
- [ ] Reset password réussi
- [ ] Login avec nouveau mot de passe

**Si tout est coché ✅, votre forgot password fonctionne parfaitement !** 🎉

---

## 🔍 **PROBLÈMES COURANTS**

| Problème | Solution |
|-----------|----------|
| **403 Forbidden** | Vérifiez que l'application est démarrée |
| **Email non reçu** | Vérifiez les identifiants MailTrap |
| **Token invalide** | Le token a expiré (15 minutes) |
| **Connection refused** | Redémarrez l'application |

---

## 📞 **BESOIN D'AIDE ?**

Si vous êtes bloqué à une étape :
1. **Vérifiez les logs** de l'application
2. **Assurez-vous que MailTrap est configuré**
3. **Testez chaque étape séparément**

**Le plus important : suivez les étapes dans l'ordre !** 🚀
