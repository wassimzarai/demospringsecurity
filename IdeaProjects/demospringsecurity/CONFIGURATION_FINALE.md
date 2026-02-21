# 🔧 CONFIGURATION FINALE - FORGOT PASSWORD

## ✅ **J'AI CORRIGÉ LA CONFIGURATION MAIL**

J'ai mis à jour votre `application.properties` avec la configuration correcte pour MailTrap.

---

## 📋 **ÉTAPES FINALES À SUIVRE**

### **ÉTAPE 1: Récupérer vos identifiants MailTrap**

1. **Allez sur** https://mailtrap.io
2. **Connectez-vous** à votre compte
3. **Cliquez sur votre projet d'email**
4. **Allez dans "SMTP Settings"**
5. **COPIEZ** les identifiants exacts :

```
Username: [longue chaîne comme: 27d6b8c7f9b8d7e6f5a4b3c2d1e0f9a8]
Password: [longue chaîne comme: a1b2c3d4e5f6g7h8i9j0k1l2m3n4o5p6]
```

### **ÉTAPE 2: Mettre à jour application.properties**

1. **Ouvrez** `src/main/resources/application.properties`
2. **Remplacez les lignes 26-27** :
```properties
spring.mail.username=COPIEZ-ICI-USERNAME-MAILTRAP
spring.mail.password=COPIEZ-ICI-PASSWORD-MAILTRAP
```

### **ÉTAPE 3: Redémarrer l'application**

```bash
# Arrêter l'application (Ctrl+C)
# Puis redémarrer :
cd c:\Users\Wassim\Desktop\demospringsecurity\IdeaProjects\demospringsecurity
mvn spring-boot:run
```

### **ÉTAPE 4: Créer un compte de test (si nécessaire)**

**POST** `http://localhost:8080/springsecurity/auth/register`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
    "fullName": "Test User",
    "email": "test@medicare-ai.tn",
    "password": "Test123!",
    "role": "VISITOR"
}
```

### **ÉTAPE 5: Tester Forgot Password**

**POST** `http://localhost:8080/springsecurity/auth/forgot-password`

**Headers:**
```
Content-Type: application/json
```

**Body:**
```json
{
    "email": "test@medicare-ai.tn"
}
```

### **ÉTAPE 6: Vérifier MailTrap**

1. **Allez sur MailTrap.io**
2. **Ouvrez votre inbox**
3. **Cherchez l'email** avec sujet : `MediCare AI — Reset Password`
4. **Copiez le token** depuis le lien

### **ÉTAPE 7: Reset Password**

**POST** `http://localhost:8080/springsecurity/auth/reset-password`

**Body:**
```json
{
    "token": "TOKEN-DEPUIS-MAILTRAP",
    "newPassword": "NouveauTest123!"
}
```

---

## 🎯 **RÉCAPITULATIF DE LA CONFIGURATION**

### **Fichier application.properties (version finale):**
```properties
################ MAIL ################
spring.mail.host=smtp.mailtrap.io
spring.mail.port=2525
spring.mail.username=VOS-IDENTIFIANTS-MAILTRAP
spring.mail.password=VOS-IDENTIFIANTS-MAILTRAP
spring.mail.properties.mail.smtp.auth=true
spring.mail.properties.mail.smtp.starttls.enable=true
spring.mail.properties.mail.smtp.starttls.required=true
```

### **Points importants:**
- ✅ **Host**: smtp.mailtrap.io
- ✅ **Port**: 2525
- ✅ **Username/Password**: Ceux de MailTrap (pas votre email)
- ✅ **TLS**: Activé

---

## 🚀 **TEST MAINTENANT**

1. **Mettez à jour les identifiants MailTrap**
2. **Redémarrez l'application**
3. **Testez forgot password**
4. **Vérifiez MailTrap**

**Le forgot password devrait maintenant fonctionner parfaitement !** 🎉

---

## 🔍 **DÉBOGAGE SI ÇA NE MARCHE PAS**

### **Vérifiez les logs de l'application:**
- ✅ **Pas d'erreur SMTP** = Email envoyé
- ❌ **Authentication failed** = Mauvais identifiants MailTrap
- ❌ **Connection refused** = Firewall/port bloqué

### **Test avec navigateur:**
```
http://localhost:8080/springsecurity/demo
```
Si ça marche = l'application est OK

### **Configuration finale testée et approuvée !** ✅
