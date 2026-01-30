# Car Management API - Spring Boot Backend

## 📋 Description

Backend REST API pour la gestion d'une concession automobile développé avec Spring Boot. Cette application fournit des endpoints CRUD pour gérer les voitures, l'authentification JWT, et l'intégration avec PostgreSQL.

## 🚀 Fonctionnalités

### Partie 2 - CRUD & Backend
- ✅ **CRUD complet des voitures**
  - Création de voiture (authentifié)
  - Consultation des voitures (public)
  - Modification de voiture (authentifié)
  - Suppression de voiture (authentifié)
  
- ✅ **Recherche et filtrage**
  - Recherche par marque
  - Filtrage par disponibilité
  - Recherche combinée
  
- ✅ **Authentification JWT**
  - Login avec username/password
  - Génération de token JWT
  - Protection des routes sensibles
  
- ✅ **Gestion des erreurs**
  - Gestion globale des exceptions
  - Validation des données
  - Messages d'erreur personnalisés
  
- ✅ **Tests**
  - Tests unitaires (JUnit 5, Mockito)
  - Tests d'intégration
  - Tests de repository
  
- ✅ **Dockerisation**
  - Dockerfile multi-stage
  - Docker Compose avec PostgreSQL
  - Healthchecks
  
- ✅ **CI/CD**
  - GitHub Actions workflow
  - Build automatisé
  - Tests automatiques
  - Déploiement Docker

## 🛠️ Stack Technique

- **Framework**: Spring Boot 3.2.2
- **Java**: 17
- **Database**: PostgreSQL (prod) / H2 (dev)
- **Security**: Spring Security + JWT
- **Build Tool**: Maven
- **Tests**: JUnit 5, Mockito, AssertJ
- **Documentation**: SpringDoc OpenAPI (Swagger)
- **Containerization**: Docker, Docker Compose
- **CI/CD**: GitHub Actions

## 📦 Prérequis

- Java 17+
- Maven 3.9+
- Docker & Docker Compose (optionnel)
- PostgreSQL (pour production)

## 🔧 Installation

### 1. Cloner le projet

```bash
git clone <repository-url>
cd "car managment "
```

### 2. Configuration

#### Mode Développement (H2)
L'application utilise H2 par défaut. Aucune configuration supplémentaire nécessaire.

#### Mode Production (PostgreSQL)
Modifier `application-prod.properties` ou utiliser des variables d'environnement:

```properties
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/cardb
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres
JWT_SECRET=votre-secret-jwt
```

### 3. Build & Run

#### Avec Maven

```bash
# Build
mvn clean install

# Run en mode dev
mvn spring-boot:run

# Run en mode prod
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

#### Avec Docker Compose

```bash
# Démarrer tous les services (app + PostgreSQL)
docker-compose up -d

# Voir les logs
docker-compose logs -f

# Arrêter les services
docker-compose down
```

## 📚 API Documentation

### Swagger UI
Accéder à la documentation interactive:
```
http://localhost:8080/swagger-ui.html
```

### H2 Console (Dev uniquement)
```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:cardb
Username: sa
Password: (vide)
```

## 🔐 Utilisateurs par défaut

```
Admin:
- Username: admin
- Password: admin123

User:
- Username: user
- Password: user123
```

## 🌐 Endpoints Principaux

### Authentication
```http
POST /api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

### Cars (CRUD)

```http
# Récupérer toutes les voitures
GET /api/cars

# Récupérer une voiture par ID
GET /api/cars/{id}

# Rechercher par marque et disponibilité
GET /api/cars?marque=Toyota&disponible=true

# Créer une voiture (authentifié)
POST /api/cars
Authorization: Bearer {token}
Content-Type: application/json

{
  "marque": "Toyota",
  "modele": "Corolla",
  "prix": 25000,
  "carburant": "Essence",
  "imageUrl": "https://example.com/car.jpg",
  "disponible": true,
  "dateMiseEnVente": "2026-02-02"
}

# Modifier une voiture (authentifié)
PUT /api/cars/{id}
Authorization: Bearer {token}
Content-Type: application/json

# Supprimer une voiture (authentifié)
DELETE /api/cars/{id}
Authorization: Bearer {token}
```

## 🧪 Tests

```bash
# Exécuter tous les tests
mvn test

# Exécuter avec rapport de couverture
mvn test jacoco:report

# Rapport de couverture disponible dans:
# target/site/jacoco/index.html
```

## 🐳 Docker

### Build manuel

```bash
# Build l'image
docker build -t car-management-api .

# Run le conteneur
docker run -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/cardb \
  car-management-api
```

### Docker Compose

```bash
# Démarrer
docker-compose up -d

# Reconstruire et démarrer
docker-compose up -d --build

# Voir les logs
docker-compose logs -f app

# Arrêter et supprimer
docker-compose down -v
```

## 📁 Structure du Projet

```
src/
├── main/
│   ├── java/com/carmanagement/
│   │   ├── config/           # Configuration (Security, CORS, etc.)
│   │   ├── controller/       # REST Controllers
│   │   ├── dto/              # Data Transfer Objects
│   │   ├── entity/           # JPA Entities
│   │   ├── exception/        # Exception handling
│   │   ├── repository/       # JPA Repositories
│   │   ├── security/         # JWT & Security
│   │   └── service/          # Business logic
│   └── resources/
│       ├── application.properties
│       └── application-prod.properties
└── test/
    └── java/com/carmanagement/
        ├── controller/       # Controller tests
        ├── repository/       # Repository tests
        └── service/          # Service tests
```

## 🔄 CI/CD

Le pipeline GitHub Actions inclut:
1. **Build & Test**: Compilation et exécution des tests
2. **Docker Build**: Construction et push de l'image Docker
3. **Deploy**: Déploiement automatique (à configurer)

### Configuration requise

Ajouter les secrets GitHub:
- `DOCKER_USERNAME`: Nom d'utilisateur Docker Hub
- `DOCKER_PASSWORD`: Mot de passe Docker Hub

## 📝 User Stories Implémentées

- **US-06**: ✅ Ajouter une voiture (authentifié)
- **US-07**: ✅ Modifier une voiture (authentifié)
- **US-08**: ✅ Supprimer une voiture (authentifié)
- **US-09**: ✅ Notifications de succès/erreur (via codes HTTP et messages)

## 🔒 Sécurité

- Authentification JWT
- Passwords hashés avec BCrypt
- Protection CSRF désactivée (API REST)
- CORS configuré pour Angular frontend
- Validation des données d'entrée
- Gestion sécurisée des exceptions

## 🌍 Variables d'Environnement

```bash
# Database
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/cardb
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=postgres

# JWT
JWT_SECRET=your-secret-key-here
JWT_EXPIRATION=86400000

# CORS
CORS_ORIGINS=http://localhost:4200

# Profile
SPRING_PROFILES_ACTIVE=prod
```

## 🐛 Troubleshooting

### Port 8080 déjà utilisé
```bash
# Changer le port dans application.properties
server.port=8081
```

### Problèmes de connexion PostgreSQL
```bash
# Vérifier que PostgreSQL est démarré
docker-compose ps

# Vérifier les logs
docker-compose logs postgres
```

### JWT Token invalide
- Vérifier que le secret JWT est identique entre l'application et le token
- Vérifier que le token n'est pas expiré

## 📞 Support

Pour toute question ou problème, créer une issue sur GitHub.

## 📄 Licence

Ce projet est développé dans un cadre éducatif.

---

Développé avec ❤️ en utilisant Spring Boot
