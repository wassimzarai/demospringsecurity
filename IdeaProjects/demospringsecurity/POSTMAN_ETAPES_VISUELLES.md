# 📸 POSTMAN - ÉTAPES VISUELLES DÉTAILLÉES

## 🎯 ÉTAPE 1: CRÉER LA REQUÊTE FORGOT PASSWORD

### 1.1 Ouvrir Postman et créer nouvelle requête

1. **Lancer Postman**
2. **Cliquer sur le bouton "+"** (en haut à gauche) pour créer une nouvelle requête

### 1.2 Configurer la méthode et l'URL

1. **Méthode:** Cliquer sur le menu déroulant et sélectionner **"POST"**
2. **URL:** Écrire exactement dans la barre d'URL :
   ```
   http://localhost:8080/springsecurity/auth/forgot-password
   ```

**Résultat visuel:**
```
[POST ▼] http://localhost:8080/springsecurity/auth/forgot-password
```

---

## 📋 ÉTAPE 2: CONFIGURER LES HEADERS

### 2.1 Accéder à l'onglet Headers

1. **Sous la barre d'URL**, cliquer sur l'onglet **"Headers"**

### 2.2 Ajouter le premier header

1. **Dans la colonne "Key"**, écrire : `Content-Type`
2. **Dans la colonne "Value"**, écrire : `application/json`
3. **Appuyer sur Entrée** ou cliquer sur le "+" pour ajouter une nouvelle ligne

### 2.3 Ajouter le deuxième header

1. **Dans la deuxième ligne**, colonne "Key" : `Accept`
2. **Dans la deuxième ligne**, colonne "Value" : `application/json`

**Résultat visuel dans Postman:**
```
┌─────────────┬────────────────────┐
│    KEY      │       VALUE        │
├─────────────┼────────────────────┤
│ Content-Type│ application/json  │
│ Accept      │ application/json  │
└─────────────┴────────────────────┘
```

---

## 📝 ÉTAPE 3: CONFIGURER LE BODY

### 3.1 Accéder à l'onglet Body

1. **Cliquer sur l'onglet "Body"** (à côté de "Headers")

### 3.2 Sélectionner le type de contenu

1. **Cocher "raw"**
2. **Dans le menu déroulant à droite**, sélectionner **"JSON"**

**Résultat visuel:**
```
[ ] form-data
[ ] x-www-form-urlencoded
[✓] raw
               [JSON ▼]
```

### 3.3 Écrire le JSON

Dans la zone de texte, coller exactement :
```json
{
    "email": "admin@medicare-ai.tn"
}
```

---

## 🚀 ÉTAPE 4: ENVOYER LA REQUÊTE

### 4.1 Vérification finale

Avant d'envoyer, vérifiez que vous avez :
- ✅ Méthode : **POST**
- ✅ URL : `http://localhost:8080/springsecurity/auth/forgot-password`
- ✅ Headers : `Content-Type: application/json` et `Accept: application/json`
- ✅ Body : JSON avec l'email

### 4.2 Envoyer

1. **Cliquer sur le bouton bleu "Send"**
2. **Attendre la réponse**

---

## 📊 ÉTAPE 5: VÉRIFIER LA RÉPONSE

### 5.1 Réponse attendue

**Statut:** `200 OK`  
**Body:** 
```
Si le compte existe, un email de réinitialisation sera envoyé
```

### 5.2 Si erreur 403 Forbidden

**Vérifiez:**
1. **Application Spring Boot démarrée?** (console doit afficher le démarrage)
2. **URL exacte?** (pas de faute de frappe)
3. **Port correct?** (8080)

---

## 🔧 DÉBOGAGE - ÉTAPE PAR ÉTAPE

### Si ça ne marche pas, testez avec cURL:

1. **Ouvrir un terminal** (PowerShell ou cmd)
2. **Coller cette commande:**
```bash
curl -X POST http://localhost:8080/springsecurity/auth/forgot-password `
  -H "Content-Type: application/json" `
  -H "Accept: application/json" `
  -d "{\"email\":\"admin@medicare-ai.tn\"}"
```

3. **Si cURL fonctionne**, le problème est dans Postman
4. **Si cURL ne marche pas**, le problème est l'application

---

## 📱 CAPTURES D'ÉCRAN RÉFÉRENCE

### Configuration complète:
```
POST http://localhost:8080/springsecurity/auth/forgot-password

Headers:
Content-Type: application/json
Accept: application/json

Body (raw, JSON):
{
    "email": "admin@medicare-ai.tn"
}
```

### Réponse réussie:
```
Status: 200 OK
Body: Si le compte existe, un email de réinitialisation sera envoyé
Time: ~200ms
Size: ~60 bytes
```

---

## ✅ CHECKLIST AVANT D'ENVOYER

- [ ] Postman est ouvert
- [ ] Nouvelle requête créée (+)
- [ ] Méthode POST sélectionnée
- [ ] URL écrite sans erreur
- [ ] Onglet Headers ouvert
- [ ] Content-Type ajouté
- [ ] Accept ajouté
- [ ] Onglet Body ouvert
- [ ] Raw et JSON sélectionnés
- [ ] JSON correctement écrit
- [ ] Application Spring Boot démarrée

**Si tout est coché, cliquez sur Send !** 🚀

---

## 🆘 EN CAS DE PROBLÈME

1. **Redémarrez Postman**
2. **Vérifiez l'application Spring Boot** dans le terminal
3. **Essayez avec un autre navigateur** si Postman web
4. **Testez avec cURL** (commande ci-dessus)
5. **Vérifiez le firewall** Windows

Le plus important : **l'URL doit être exactement** `http://localhost:8080/springsecurity/auth/forgot-password`
