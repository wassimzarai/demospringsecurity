# 🔄 ÉTAPE PAR ÉTAPE - FORGOT PASSWORD

## 📋 PRÉREQUIS

✅ **Application Spring Boot démarrée** sur `http://localhost:8080`  
✅ **Compte ADMIN créé** avec l'email `admin@medicare-ai.tn`  
✅ **Postman ouvert** et prêt

---

## 🎯 ÉTAPE 1: TEST FORGOT PASSWORD

### 1.1 Créer nouvelle requête dans Postman

1. Ouvrir Postman
2. Cliquer sur **"New"** → **"HTTP Request"**
3. Configurer la requête :

**Méthode:** `POST`  
**URL:** `http://localhost:8080/springsecurity/auth/forgot-password`

### 1.2 Configurer les Headers

1. Aller dans l'onglet **"Headers"**
2. Ajouter deux headers :

| Key | Value |
|-----|-------|
| Content-Type | application/json |
| Accept | application/json |

**Résultat dans Postman:**
```
KEY           VALUE
Content-Type  application/json
Accept        application/json
```

### 1.3 Configurer le Body

1. Aller dans l'onglet **"Body"**
2. Sélectionner **"raw"** et **"JSON"**
3. Coller ce JSON exact :

```json
{
    "email": "admin@medicare-ai.tn"
}
```

### 1.4 Envoyer la requête

1. Cliquer sur le bouton **"Send"**
2. **Réponse attendue (200 OK):**
```
Si le compte existe, un email de réinitialisation sera envoyé
```

---

## 📧 ÉTAPE 2: VÉRIFIER L'EMAIL DANS MAILTRAP

### 2.1 Accéder à MailTrap

1. Aller sur [https://mailtrap.io](https://mailtrap.io)
2. Se connecter avec vos identifiants
3. Ouvrir votre inbox

### 2.2 Trouver l'email de reset

1. Chercher l'email avec le sujet : 
   ```
   MediCare AI — Reset Password (Réinitialisation du mot de passe)
   ```

2. Ouvrir cet email

### 2.3 Extraire le token

Dans l'email, vous trouverez un lien comme :
```
http://localhost:4200/reset-password?token=a1b2c3d4-e5f6-7890-abcd-ef1234567890
```

**📋 COPIEZ LE TOKEN :** `a1b2c3d4-e5f6-7890-abcd-ef1234567890`

**Le token est la partie après `?token=`**

---

## 🔧 ÉTAPE 3: RESET PASSWORD

### 3.1 Créer nouvelle requête Reset Password

1. Cliquer sur **"New"** → **"HTTP Request"**
2. Configurer la requête :

**Méthode:** `POST`  
**URL:** `http://localhost:8080/springsecurity/auth/reset-password`

### 3.2 Configurer les Headers

Mêmes headers que précédemment :

| Key | Value |
|-----|-------|
| Content-Type | application/json |
| Accept | application/json |

### 3.3 Configurer le Body

1. Aller dans l'onglet **"Body"**
2. Sélectionner **"raw"** et **"JSON"**
3. Coller ce JSON en remplaçant le token :

```json
{
    "token": "VOTRE_TOKEN_ICI",
    "newPassword": "NouveauAdmin123!"
}
```

**📝 REMPLACEZ** `VOTRE_TOKEN_ICI` par le token copié depuis MailTrap

**Exemple avec token réel:**
```json
{
    "token": "a1b2c3d4-e5f6-7890-abcd-ef1234567890",
    "newPassword": "NouveauAdmin123!"
}
```

### 3.4 Envoyer la requête

1. Cliquer sur **"Send"**
2. **Réponse attendue (200 OK):**
```
Mot de passe réinitialisé avec succès
```

---

## ✅ ÉTAPE 4: VÉRIFICATION FINALE

### 4.1 Tester login avec nouveau mot de passe

1. Créer nouvelle requête :
   - **Méthode:** `POST`
   - **URL:** `http://localhost:8080/springsecurity/auth/login`

2. **Headers:**
```
Content-Type: application/json
```

3. **Body:**
```json
{
    "email": "admin@medicare-ai.tn",
    "password": "NouveauAdmin123!"
}
```

4. **Réponse attendue (200 OK):**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "email": "admin@medicare-ai.tn",
    "role": "ROLE_ADMIN"
}
```

---

## 🚨 DÉBOGAGE - ERREURS POSSIBLES

### Erreur 403 Forbidden
**Cause:** URL incorrecte ou application non démarrée  
**Solution:** Vérifiez que l'URL est exactement `http://localhost:8080/springsecurity/auth/forgot-password`

### Erreur 400 Bad Request
**Cause:** JSON mal formaté  
**Solution:** Vérifiez que le JSON est valide et que l'email est correct

### Email non reçu
**Cause:** Configuration MailTrap ou email incorrect  
**Solution:** Vérifiez la configuration dans `application.properties`

### Token invalide
**Cause:** Token expiré (15 minutes) ou incorrect  
**Solution:** Demandez un nouveau forgot password

---

## 📞 RÉCAPITULATIF DES URL

| Action | Méthode | URL |
|--------|----------|-----|
| Forgot Password | POST | `http://localhost:8080/springsecurity/auth/forgot-password` |
| Reset Password | POST | `http://localhost:8080/springsecurity/auth/reset-password` |
| Login | POST | `http://localhost:8080/springsecurity/auth/login` |

---

## ✅ CHECKLIST

- [ ] Application Spring Boot démarrée
- [ ] Compte ADMIN existe déjà
- [ ] Requête forgot password envoyée (200 OK)
- [ ] Email reçu dans MailTrap
- [ ] Token copié depuis l'email
- [ ] Requête reset password envoyée (200 OK)
- [ ] Login avec nouveau mot de passe réussi

**Si tout est coché ✅, le forgot password fonctionne parfaitement !**
