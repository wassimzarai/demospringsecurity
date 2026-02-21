# Guide Complet - Test Register/Login/Reset Password avec Postman

## 🚀 ÉTAPE 0: PRÉPARATION

### 1. Démarrer l'application Spring Boot
```bash
cd c:\Users\Wassim\Desktop\demospringsecurity\IdeaProjects\demospringsecurity
mvn spring-boot:run
```
**Attendez que l'application démarre sur** `http://localhost:8080`

### 2. Importer la collection Postman
- Ouvrir Postman
- File → Import → Sélectionner `Test_Tous_Roles_Register.json`
- La collection "Test Register Tous Les Rôles" apparaîtra

---

## 📝 ÉTAPE 1: TEST REGISTER

### 1.1 Créer un utilisateur ADMIN
**Méthode:** `POST`  
**URL:** `http://localhost:8080/springsecurity/auth/register`

**Headers:**
```json
{
  "Content-Type": "application/json"
}
```

**Body (raw JSON):**
```json
{
    "fullName": "Admin Principal",
    "email": "admin@medicare-ai.tn",
    "password": "Admin123!",
    "role": "ADMIN"
}
```

**Réponse attendue (200 OK):**
```
User created: admin@medicare-ai.tn
```

### 1.2 Créer un utilisateur DOCTOR
**Méthode:** `POST`  
**URL:** `http://localhost:8080/springsecurity/auth/register`

**Headers:**
```json
{
  "Content-Type": "application/json"
}
```

**Body (raw JSON):**
```json
{
    "fullName": "Dr Mohamed Ben Ali",
    "email": "doctor@medicare-ai.tn",
    "password": "Doctor123!",
    "role": "DOCTOR"
}
```

**Réponse attendue (200 OK):**
```
User created: doctor@medicare-ai.tn
```

### 1.3 Créer un utilisateur VISITOR
**Méthode:** `POST`  
**URL:** `http://localhost:8080/springsecurity/auth/register`

**Headers:**
```json
{
  "Content-Type": "application/json"
}
```

**Body (raw JSON):**
```json
{
    "fullName": "Visiteur Simple",
    "email": "visitor@medicare-ai.tn",
    "password": "Visitor123!",
    "role": "VISITOR"
}
```

**Réponse attendue (200 OK):**
```
User created: visitor@medicare-ai.tn
```

---

## 🔐 ÉTAPE 2: TEST LOGIN

### 2.1 Login ADMIN
**Méthode:** `POST`  
**URL:** `http://localhost:8080/springsecurity/auth/login`

**Headers:**
```json
{
  "Content-Type": "application/json"
}
```

**Body (raw JSON):**
```json
{
    "email": "admin@medicare-ai.tn",
    "password": "Admin123!"
}
```

**Réponse attendue (200 OK):**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbkBtZWRpY2FyZS1haS50biIsImlhdCI6MTY5...",
    "email": "admin@medicare-ai.tn",
    "role": "ROLE_ADMIN"
}
```

**📋 COPIEZ LE TOKEN** - vous en aurez besoin pour l'étape 4

### 2.2 Login DOCTOR
**Méthode:** `POST`  
**URL:** `http://localhost:8080/springsecurity/auth/login`

**Headers:**
```json
{
  "Content-Type": "application/json"
}
```

**Body (raw JSON):**
```json
{
    "email": "doctor@medicare-ai.tn",
    "password": "Doctor123!"
}
```

**Réponse attendue (200 OK):**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJkb2N0b3JAbWVkaWNhcmUtYWkudG4iLCJpYXQiOjE2OT...",
    "email": "doctor@medicare-ai.tn",
    "role": "ROLE_DOCTOR"
}
```

---

## 🔄 ÉTAPE 3: TEST FORGOT PASSWORD

### 3.1 Demander reset password pour ADMIN
**Méthode:** `POST`  
**URL:** `http://localhost:8080/springsecurity/auth/forgot-password`

**Headers:**
```json
{
  "Content-Type": "application/json"
}
```

**Body (raw JSON):**
```json
{
    "email": "admin@medicare-ai.tn"
}
```

**Réponse attendue (200 OK):**
```
Si le compte existe, un email de réinitialisation sera envoyé
```

### 3.2 Vérifier l'email dans MailTrap
1. Allez sur [MailTrap](https://mailtrap.io)
2. Connectez-vous avec vos identifiants
3. Ouvrez votre inbox
4. Cherchez l'email avec le sujet: "MediCare AI — Reset Password"
5. **COPIEZ LE TOKEN** dans le lien de réinitialisation

**Exemple de lien reçu:**
```
http://localhost:4200/reset-password?token=a1b2c3d4-e5f6-7890-abcd-ef1234567890
```
**Le token est:** `a1b2c3d4-e5f6-7890-abcd-ef1234567890`

---

## 🔧 ÉTAPE 4: TEST RESET PASSWORD

### 4.1 Réinitialiser le mot de passe
**Méthode:** `POST`  
**URL:** `http://localhost:8080/springsecurity/auth/reset-password`

**Headers:**
```json
{
  "Content-Type": "application/json"
}
```

**Body (raw JSON):**
```json
{
    "token": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "newPassword": "NouveauAdmin123!"
}
```

**📝 REMPLACEZ** `a1b2c3d4-e5f6-7890-abcd-ef1234567890` par le token reçu par email

**Réponse attendue (200 OK):**
```
Mot de passe réinitialisé avec succès
```

---

## ✅ ÉTAPE 5: VÉRIFICATION FINALE

### 5.1 Tester login avec nouveau mot de passe
**Méthode:** `POST`  
**URL:** `http://localhost:8080/springsecurity/auth/login`

**Headers:**
```json
{
  "Content-Type": "application/json"
}
```

**Body (raw JSON):**
```json
{
    "email": "admin@medicare-ai.tn",
    "password": "NouveauAdmin123!"
}
```

**Réponse attendue (200 OK):**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJhZG1pbkBtZWRpY2FyZS1haS50biIsImlhdCI6MTY5...",
    "email": "admin@medicare-ai.tn",
    "role": "ROLE_ADMIN"
}
```

---

## 🎯 RÉCAPITULATIF DES TESTS

| Test | URL | Statut |
|------|-----|--------|
| Register ADMIN | `POST /auth/register` | ✅ |
| Register DOCTOR | `POST /auth/register` | ✅ |
| Register VISITOR | `POST /auth/register` | ✅ |
| Login ADMIN | `POST /auth/login` | ✅ |
| Login DOCTOR | `POST /auth/login` | ✅ |
| Forgot Password | `POST /auth/forgot-password` | ✅ |
| Reset Password | `POST /auth/reset-password` | ✅ |
| Login nouveau password | `POST /auth/login` | ✅ |

---

## 🔍 DÉBOGAGE

### Erreurs possibles:
- **400 Bad Request**: Vérifiez le format JSON
- **401 Unauthorized**: Email ou mot de passe incorrect
- **404 Not Found**: URL incorrecte (vérifiez `/springsecurity`)
- **500 Internal Server**: Vérifiez les logs de l'application

### URL de base:
```
http://localhost:8080/springsecurity
```

### Endpoints disponibles:
- `POST /auth/register` - Inscription
- `POST /auth/login` - Connexion  
- `POST /auth/forgot-password` - Mot de passe oublié
- `POST /auth/reset-password` - Réinitialiser mot de passe

---

## 📞 CONTACT

Si vous rencontrez des problèmes:
1. Vérifiez que l'application Spring Boot est bien démarrée
2. Vérifiez la configuration MailTrap dans `application.properties`
3. Consultez les logs de l'application pour plus de détails
