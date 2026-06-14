# 🏠 KotbiHousing — Plateforme de Gestion et de Location de Chambres Étudiantes

KotbiHousing est une application web full-stack permettant de mettre en relation **propriétaires** et **étudiants** pour la location de chambres. La plateforme permet de publier des annonces, rechercher des chambres selon plusieurs critères, soumettre des demandes de location et (bientôt) échanger via une messagerie intégrée.

Le projet a été développé dans le cadre d'un module **DevOps et Cloud Computing**, en appliquant les pratiques de gestion de versions (GitFlow), de conteneurisation (Docker) et d'intégration continue (CI/CD avec GitLab).

## 🎯 Fonctionnalités

- ✅ Authentification sécurisée avec JWT
- ✅ Deux profils utilisateurs distincts : **Propriétaire** et **Étudiant**
- ✅ Navigation publique : consultation des annonces sans inscription
- ✅ Inscription avec redirection automatique selon le rôle choisi
- ✅ Tableau de bord propriétaire : publication, modification et suppression des annonces (avec photos et équipements)
- ✅ Tableau de bord étudiant : recherche intelligente avec filtres combinables (prix, quartier/ville, nom, disponibilité)
- ✅ Système de demandes de location (statut en attente / traitée)
- ✅ Profil utilisateur : modification des informations personnelles, changement de mot de passe
- ✅ Interface responsive (mobile-friendly)
- 🚧 Messagerie intégrée propriétaire ↔ étudiant (en cours de développement)
- ✅ API REST documentée
- ✅ Conteneurisation Docker et pipeline CI/CD GitLab

## 🏗️ Architecture

Le projet est structuré en trois couches :

```
projet-kotbihousing/
├── backend/          # API Spring Boot
├── frontend/         # Interface React
├── BD/               # Scripts de base de données
├── .gitlab-ci.yml    # Pipeline CI/CD
└── docker-compose.yml # Orchestration des services
```

### Stack Technologique

**Frontend**
- React 19
- Vite (bundler moderne)
- React Router DOM (navigation)
- Axios (requêtes HTTP)
- Lucide React (icônes)

**Backend**
- Spring Boot 3.4.5
- Java 17
- Spring Security
- JWT (authentification)
- JPA/Hibernate (ORM)
- MySQL 8.0

**Infrastructure**
- Docker & Docker Compose
- GitLab CI/CD (pipeline build / test / deploy)
- GitLab Runner (exécuteur Docker)

## 👥 Rôles utilisateurs

| Rôle | Accès après connexion | Actions principales |
|---|---|---|
| **Propriétaire** | Tableau de bord de gestion des annonces | Publier, modifier, supprimer des chambres ; gérer son profil ; traiter les demandes de location |
| **Étudiant** | Tableau de bord étudiant | Rechercher des chambres avec filtres, consulter le détail d'une annonce, soumettre une demande de location, suivre l'historique de ses demandes |

Un visiteur non connecté peut parcourir librement la liste des annonces et consulter le détail de chaque chambre. L'authentification n'est demandée que lorsqu'une action la nécessite (ex. soumettre une demande de location).

## 📋 Prérequis

Avant de commencer, assurez-vous d'avoir installé :

- Docker et Docker Compose ([Installation Docker](https://docs.docker.com/get-docker/))
- Node.js 16+ (pour le développement frontend)
- Java 17+ (pour le développement backend)
- Maven (pour le développement backend)
- Git

## 🚀 Installation et Démarrage Rapide

### Option 1 : Avec Docker Compose (Recommandé)

```bash
# Cloner le repository
git clone https://github.com/khadijaourahou/projet-kotbihousing.git
cd projet-kotbihousing

# Lancer l'application complète
docker-compose up -d
```

Accéder aux services :
- Frontend : http://localhost:3000
- Backend API : http://localhost:8080
- Base de données : localhost:3307

### Option 2 : Démarrage Manuel

**Backend**
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
Le backend démarre sur http://localhost:8080

**Frontend**
```bash
cd frontend
npm install
npm run dev
```
Le frontend démarre sur http://localhost:5173

**Base de Données**
```bash
mysql -u root -p < BD/rooms_db.sql
```

## 💻 Développement

### Frontend
```bash
cd frontend

npm install        # Installation des dépendances
npm run dev        # Développement en mode watch
npm run build      # Build production
npm run lint       # Vérification avec linter
npm run preview    # Preview build
```

### Backend
```bash
cd backend

mvn clean compile   # Compilation
mvn test            # Tests
mvn clean package   # Build
mvn spring-boot:run # Exécution
```

## 📡 API

Toutes les requêtes (hors authentification et consultation publique des annonces) doivent inclure le token JWT dans le header `Authorization: Bearer <token>`.

### Authentification
- `POST /api/auth/register` - Inscription (choix du rôle : propriétaire ou étudiant)
- `POST /api/auth/login` - Connexion
- `POST /api/auth/logout` - Déconnexion

### Chambres / Annonces
- `GET /api/rooms` - Liste toutes les chambres (accès public)
- `GET /api/rooms/{id}` - Détails d'une chambre (accès public)
- `GET /api/rooms/search` - Recherche avec filtres (prix min/max, quartier/ville, nom, disponibilité)
- `POST /api/rooms` - Créer une annonce (propriétaire)
- `PUT /api/rooms/{id}` - Modifier une annonce (propriétaire)
- `DELETE /api/rooms/{id}` - Supprimer une annonce (propriétaire)

### Demandes de location
- `GET /api/requests` - Liste des demandes (propriétaire : demandes reçues / étudiant : demandes envoyées)
- `POST /api/requests` - Soumettre une demande de location (statut initial : en attente)
- `PUT /api/requests/{id}` - Mettre à jour le statut d'une demande (propriétaire)
- `DELETE /api/requests/{id}` - Annuler une demande (étudiant)

### Profil utilisateur
- `GET /api/users/me` - Informations du profil connecté
- `PUT /api/users/me` - Modifier les informations personnelles
- `PUT /api/users/me/password` - Changer le mot de passe

### Messagerie *(en cours de développement)*
- `GET /api/messages/{conversationId}` - Historique d'une conversation
- `POST /api/messages` - Envoyer un message

> ⚠️ Ces endpoints de messagerie sont en cours d'implémentation (branche `feature/msg`). À adapter une fois la fonctionnalité finalisée.

## 🗄️ Base de Données

Le schéma de base de données est situé dans `BD/rooms_db.sql` et inclut les tables principales :

- `users` - Utilisateurs, authentification et rôle (propriétaire / étudiant)
- `rooms` - Catalogue des chambres et annonces
- `categories` - Catégories de logements
- `rental_requests` - Demandes de location avec statut (en attente, acceptée, refusée)
- `messages` - Conversations entre propriétaires et étudiants *(en cours de développement)*

## 🔐 Configuration de Sécurité

Variables d'environnement (Backend) :

```env
SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/rooms_db
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=root
SPRING_JPA_HIBERNATE_DDL_AUTO=update
JWT_SECRET=votre_clé_secrète_jwt
JWT_EXPIRATION=86400000
```

## 🔄 Workflow Git et CI/CD

Le projet suit une stratégie **GitFlow** :

- `main` : version stable / production
- `develop` : intégration des fonctionnalités validées
- `feature/*` : développement de chaque fonctionnalité (ex. `feature/auth`, `feature/rooms`, `feature/search`, `feature/booking`, `feature/msg`)
- `hotfix/*` : corrections critiques appliquées directement sur `main`, puis synchronisées avec `develop`

Toute nouvelle fonctionnalité est intégrée via une **Merge Request** vers `develop`, après revue de code et validation des pipelines.

### Pipeline CI/CD (`.gitlab-ci.yml`)

Le pipeline s'exécute automatiquement à chaque `git push`, via un **GitLab Runner Docker**, et comprend trois stages :

| Stage | Job | Description |
|---|---|---|
| build | `build-backend` | Compilation Maven du backend (`maven:3.9-eclipse-temurin-17`) |
| build | `build-frontend` | Build du frontend React/Vite (`node:20-alpine`) |
| test | `test-backend` | Vérification de la compilation backend |
| test | `test-frontend` | Vérification du build frontend |
| deploy | `deploy-job` | Simulation de déploiement (branches `main` et `develop`) |

Les artefacts (`.jar` et dossier `dist/`) sont conservés pendant 1 heure après chaque build réussi.

## 📦 Déploiement

```bash
# Build des images
docker-compose build

# Démarrage en production
docker-compose up -d

# Vérifier les logs
docker-compose logs -f

# Arrêter l'application
docker-compose down
```

### À Distance (Azure, AWS, Heroku, etc.)

Consultez la documentation spécifique de votre plateforme cloud.

## 🐛 Dépannage

**La base de données ne démarre pas**
```bash
docker volume ls
docker volume inspect kotbihousing-mysql-data

# Nettoyer et redémarrer
docker-compose down -v
docker-compose up -d
```

**Erreurs de connexion au backend**
- Vérifier que le backend écoute sur le port 8080
- Vérifier la connexion base de données : `docker-compose logs backend`
- Vérifier l'URL API dans le frontend

**Frontend ne charge pas**
- Nettoyer le cache : `npm run build && npm run preview`
- Vérifier les dépendances : `npm install`

## 📝 Scripts Utiles

```bash
docker-compose up -d                       # Démarrage complet
docker-compose down                        # Arrêt gracieux
docker-compose logs -f                     # Logs temps réel
docker-compose restart backend             # Redémarrer un service spécifique
docker-compose down -v && docker-compose up -d  # Réinitialiser la base de données
```

## 🤝 Contribution

1. Fork le repository
2. Créer une branche (`git checkout -b feature/ma-feature`)
3. Commiter vos changements (`git commit -m 'Ajouter ma-feature'`)
4. Pousser vers la branche (`git push origin feature/ma-feature`)
5. Ouvrir une Merge Request vers `develop`

### Directives de code
- Suivre le style de code existant
- Ajouter des tests pour les nouvelles fonctionnalités
- Mettre à jour la documentation si nécessaire
- Vérifier que le lint passe : `npm run lint`

## 📄 Licence

Ce projet est sous licence MIT. Voir le fichier `LICENSE` pour plus de détails.

## 👨‍💻 Équipe

Projet réalisé dans le cadre du module **DevOps et Cloud Computing** — Faculté des Sciences et Techniques de Guéliz, Université Cadi Ayyad (2025/2026).

- Khadija Ourahou
- Chaima Charif
- Hanane Elfadil
- Samia Rouigui
- Asmae Hatti

Répartition des fonctionnalités (approche feature-driven, chaque membre couvrant frontend, backend, base de données et tests) :

| Branche | Fonctionnalité |
|---|---|
| `feature/auth` | Authentification et gestion des utilisateurs |
| `feature/rooms` | Gestion des chambres et publication des annonces |
| `feature/search` | Recherche avancée et filtres des chambres |
| `feature/booking` | Demandes de location et leur gestion |
| `feature/msg` | Messagerie et système de notifications |

## 📞 Support

Pour toute question ou problème :
- Ouvrir une Issue sur GitHub/GitLab
- Consulter la documentation existante
- Contacter l'équipe de développement

## 🗺️ Roadmap

- [ ] Finalisation de la messagerie intégrée propriétaire/étudiant
- [ ] Système de notifications par e-mail
- [ ] Intégration paiement (Stripe, PayPal)
- [ ] Avis et notes des utilisateurs
- [ ] Application mobile (React Native)
- [ ] Tableau de bord admin avancé
- [ ] Analytics et rapports

---

**Dernière mise à jour** : Juin 2026
**Statut** : En développement actif ✅
