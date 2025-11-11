# TP-Exchange : Plateforme E-Commerce avec Conversion de Devises

[![Java](https://img.shields.io/badge/Java-17-red.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![MySQL](https://img.shields.io/badge/MySQL-8.0-blue.svg)](https://www.mysql.com/)
[![Maven](https://img.shields.io/badge/Maven-3.6+-yellow.svg)](https://maven.apache.org/)

## 📋 Table des Matières

- [Ce que fait ce projet](#ce-que-fait-ce-projet)
- [Comment ça marche](#comment-ça-marche)
- [Résultats du projet](#résultats-du-projet)
- [Technologies utilisées](#technologies-utilisées)
- [Installation et configuration](#installation-et-configuration)
- [Test du système](#test-du-système)
- [Points de terminaison API](#points-de-terminaison-api)
- [Acquis pédagogiques](#acquis-pédagogiques)

## 🎯 Ce que fait ce projet

**TP-Exchange** est un système e-commerce qui permet aux utilisateurs de :

1. **Gérer les produits** - Ajouter et consulter des produits avec des prix en EUR
2. **Effectuer des achats** - Acheter des produits avec conversion automatique de devises
3. **Obtenir des taux de change en temps réel** - Convertir les prix en USD, MAD, ou autres devises
4. **Suivre les commandes** - Consulter l'historique et les détails des achats

### Problème du monde réel résolu
Imaginez que vous gérez une boutique e-commerce internationale. Les produits sont tarifés en EUR, mais les clients veulent voir les prix dans leur devise locale (USD, MAD, etc.). Ce système convertit automatiquement les prix en utilisant des taux de change en direct lors des achats.

### Résultats clés obtenus

✅ **Deux services indépendants** qui peuvent fonctionner séparément  
✅ **Conversion automatique de devises** utilisant des taux de change réels  
✅ **Communication entre services** - Le service d'achat communique avec le service produit  
✅ **Séparation des bases de données** - Chaque service a sa propre base de données  
✅ **APIs RESTful** - Points de terminaison de service web standards

## 🔄 Comment ça marche

### Flux de processus simple

```mermaid
graph LR
    A[L'utilisateur veut acheter un produit] --> B[Requête envoyée au Service d'Achat]
    B --> C[Obtenir le prix du produit depuis le Service Produit]
    C --> D[Convertir le prix EUR dans la devise demandée]
    D --> E[Calculer le montant total]
    E --> F[Enregistrer l'achat]
    F --> G[Retourner la confirmation à l'utilisateur]
    
    style A fill:#e3f2fd
    style G fill:#e8f5e8
```

### Processus étape par étape

1. **Le client fait une demande d'achat** en spécifiant :
   - L'ID du produit qu'il veut acheter
   - La quantité nécessaire
   - La devise préférée (USD, MAD, etc.)

2. **Le Service d'Achat (msAchat) traite la requête** :
   - Appelle le Service Produit pour obtenir les détails et le prix en EUR
   - Appelle l'API de devises externe pour obtenir les taux de change actuels
   - Calcule le prix total dans la devise demandée

3. **Le système sauvegarde l'achat** et retourne la confirmation

### Exemple de scénario
```
📦 Produit : "Ordinateur Portable Gaming" coûte 1000 EUR
💰 Le client veut payer en USD
🔄 Le système convertit : 1000 EUR = 1080 USD (taux en direct)
✅ Achat sauvegardé avec le montant en USD
```

## 📊 Résultats du projet

### Ce qui a été construit

#### 🏪 **Service Produit (msProduct)**
- **Objectif** : Gère le catalogue de produits
- **Port** : 8080
- **Base de données** : productsDB
- **Fonctions** : 
  - Stocker les informations produit (nom, catégorie, prix en EUR)
  - Fournir les détails produit aux autres services
  - Gérer la création et la récupération de produits

**Fichiers clés créés** :
- `Product.java` - Modèle de données produit
- `ProductController.java` - Points de terminaison API REST
- `ProductService.java` - Logique métier

#### 💰 **Service d'Achat (msAchat)**
- **Objectif** : Gère les achats clients avec conversion de devises
- **Port** : 8081  
- **Base de données** : achatsDB
- **Fonctions** :
  - Traiter les demandes d'achat
  - Obtenir les prix produits depuis le Service Produit
  - Convertir les prix EUR dans la devise préférée du client
  - Sauvegarder les enregistrements d'achat

**Fichiers clés créés** :
- `Achat.java` - Modèle de données achat
- `AchatController.java` - Points de terminaison API REST  
- `AchatServiceImp.java` - Logique métier + appels de service
- `CurrencyService.java` - Intégration API externe

### Intégrations réussies

✅ **Intégration base de données** : Les deux services se connectent aux bases MySQL  
✅ **Communication entre services** : msAchat appelle msProduct avec succès  
✅ **API externe** : Taux de change réels depuis exchangerate-api.com  
✅ **Conversion de devises** : EUR → USD, MAD, etc.  
✅ **Mapping de données** : Les DTOs se mappent correctement aux entités de base  

### Résultats mesurables

| Fonctionnalité | Statut | Preuve |
|----------------|--------|--------|
| Gestion des produits | ✅ Fonctionnel | Peut ajouter/récupérer produits via API |
| Traitement des achats | ✅ Fonctionnel | Peut créer des achats avec conversion |
| Communication services | ✅ Fonctionnel | msAchat appelle msProduct avec succès |
| Conversion de devises | ✅ Fonctionnel | Taux de change en direct intégrés |
| Persistance des données | ✅ Fonctionnel | Toutes les données sauvées en MySQL |

## 🛠️ Technologies utilisées

| Technologie | Objectif | Pourquoi nous l'avons utilisée |
|------------|----------|--------------------------------|
| **Java 17** | Langage de programmation | Version moderne et stable avec les dernières fonctionnalités |
| **Spring Boot 3.5.6** | Framework | Configuration facile, fonctionnalités intégrées pour services web |
| **MySQL** | Base de données | Système de base de données fiable et largement utilisé |
| **Maven** | Outil de build | Gère les dépendances et construit le projet |
| **MapStruct** | Mapping de données | Convertit automatiquement entre différents formats de données |
| **RestTemplate** | Communication services | Permet aux services de s'appeler via HTTP |
| **ExchangeRate-API** | Données de devises | Fournit des taux de change en temps réel |

### Pattern d'architecture utilisé
**Microservices** - Chaque service est indépendant et peut être développé, déployé et mis à l'échelle séparément.

## 🚀 Installation et configuration

### Prérequis
- Java 17 ou supérieur
- Base de données MySQL
- Maven (fourni avec la plupart des IDEs Java)
- Connexion Internet (pour l'API de devises)

### Étapes de configuration rapide

1. **Cloner le projet**
```bash
git clone https://github.com/Jalilaa-cpu/TP-Exchange-Microservices-Based-E-Commerce-Platform.git
cd TP-Exchange-Microservices-Based-E-Commerce-Platform
```

2. **Créer les bases de données MySQL**
```sql
CREATE DATABASE productsDB;
CREATE DATABASE achatsDB;
```

3. **Mettre à jour les mots de passe de base** (si nécessaire)
- Éditer `msProduct/src/main/resources/application.properties`
- Éditer `msAchat/src/main/resources/application.properties`
- Changer la valeur `spring.datasource.password`

4. **Démarrer les services**

**Terminal 1 (Service Produit) :**
```bash
cd msProduct
mvn spring-boot:run
```

**Terminal 2 (Service d'Achat) :**
```bash
cd msAchat
mvn spring-boot:run
```

### Vérifier la configuration
- Service Produit : http://localhost:8080
- Service d'Achat : http://localhost:8081

## 🧪 Test du système

### Scénario de test complet

**Étape 1 : Ajouter un produit**
```bash
curl -X POST http://localhost:8080/api/products/add \
  -H "Content-Type: application/json" \
  -d '{
    "productName": "Ordinateur Portable Gaming",
    "category": "Électronique",
    "price": 1200.00
  }'
```
**Résultat attendu** : Produit créé avec ID 1

**Étape 2 : Effectuer un achat (EUR vers USD)**
```bash
curl -X POST http://localhost:8081/api/achats/add \
  -H "Content-Type: application/json" \
  -d '{
    "productId": 1,
    "quantity": 1,
    "currency": "USD"
  }'
```
**Résultat attendu** : Achat créé avec prix USD converti

**Étape 3 : Voir l'achat**
```bash
curl http://localhost:8081/api/achats/1
```
**Résultat attendu** : Détails de l'achat avec total en USD

### Ce qui se passe pendant les tests

1. **Test communication services** : msAchat appelle msProduct ✅
2. **Test conversion devises** : Prix EUR converti en USD ✅
3. **Test stockage base** : Achat sauvegardé avec succès ✅
4. **Test réponse API** : JSON approprié retourné ✅

### Vérification rapide
- Vérifier les bases de données MySQL pour les données sauvegardées
- Vérifier que les deux services répondent aux vérifications de santé
- Tester différentes devises (USD, MAD, GBP)

## 📚 Points de terminaison API

### Service Produit (Port 8080)

| Méthode | Point de terminaison | Objectif | Exemple |
|---------|----------------------|----------|---------|
| POST | `/api/products/add` | Ajouter nouveau produit | Ajouter "Ordinateur Gaming" pour 1200 EUR |
| GET | `/api/products/{id}` | Obtenir détails produit | Obtenir produit avec ID 1 |

### Service d'Achat (Port 8081)

| Méthode | Point de terminaison | Objectif | Exemple |
|---------|----------------------|----------|---------|
| POST | `/api/achats/add` | Créer achat | Acheter produit 1, quantité 2, en USD |
| GET | `/api/achats/{id}` | Obtenir détails achat | Voir achat avec ID 1 |
| GET | `/api/achats/achats` | Obtenir tous achats | Lister tous les achats clients |

### Exemples Requête/Réponse

**Requête d'ajout produit :**
```json
{
    "productName": "Souris Gaming",
    "category": "Électronique",
    "price": 89.99
}
```

**Requête d'achat :**
```json
{
    "productId": 1,
    "quantity": 2,
    "currency": "USD"
}
```

**Réponse d'achat :**
```json
{
    "id": 1,
    "productId": 1,
    "quantity": 2,
    "originalPrice": 89.99,
    "currency": "USD",
    "convertedPrice": 97.19,
    "totalAmount": 194.38
}
```

## 🎓 Acquis pédagogiques

### Compétences techniques démontrées

#### **Développement Backend**
- ✅ Construit des APIs REST avec Spring Boot
- ✅ Implémenté la communication service-à-service
- ✅ Intégré des APIs externes pour données temps réel
- ✅ Utilisé les méthodes HTTP et codes de statut appropriés

#### **Gestion de base de données**  
- ✅ Conçu le schéma de base pour deux services
- ✅ Utilisé JPA pour le mapping objet-relationnel
- ✅ Implémenté le pattern repository pour l'accès aux données
- ✅ Géré les transactions de base de données

#### **Patterns d'architecture**
- ✅ Implémenté l'architecture microservices
- ✅ Appliqué le principe de séparation des préoccupations
- ✅ Utilisé le pattern DTO pour des contrats API propres
- ✅ Démontré le couplage faible entre services

#### **Intégration externe**
- ✅ Consommé des APIs REST tierces
- ✅ Géré la conversion de devises temps réel
- ✅ Géré les réponses API et gestion d'erreurs
- ✅ Implémenté la configuration de service appropriée

### Défis du projet résolus

1. **Communication services** : Comment faire qu'un service appelle l'autre en sécurité
2. **Cohérence des données** : Assurer l'intégrité des données à travers plusieurs bases  
3. **Dépendances externes** : Gérer les échecs d'API externe gracieusement
4. **Conversion devises** : Calcul temps réel avec taux de change en direct
5. **Gestion configuration** : Configurer plusieurs services avec ports/bases différents

### Compétences pertinentes pour l'industrie

- **Développement Microservices** - Essentiel pour applications modernes
- **Intégration API** - Critique pour l'interopérabilité système  
- **Conception base données** - Fondamental pour gestion des données
- **Communication services** - Clé pour systèmes distribués
- **Gestion d'erreurs** - Important pour systèmes de production

---

## 📞 Support et contact

**Questions sur le projet ?**
- Revoir attentivement les étapes de configuration
- Vérifier que les deux bases MySQL sont créées
- S'assurer que les deux services fonctionnent sur les bons ports
- Vérifier la connexion Internet pour l'API de devises

**Pour demandes académiques :**
- Ce projet démontre l'application pratique des concepts Spring Boot
- Montre l'implémentation réelle de communication microservices
- Fournit une expérience pratique d'intégration API externe

---

*Ce projet a été développé dans le cadre de travaux académiques pour démontrer la compréhension pratique du développement backend Java moderne, de l'architecture microservices, et de l'intégration système.*