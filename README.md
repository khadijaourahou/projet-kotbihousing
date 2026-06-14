# KotbiHousing - Plateforme de Gestion de Logements

Une application web complète pour la gestion et la location de logements. Cette plateforme permet aux utilisateurs de parcourir, rechercher et réserver des logements avec une interface intuitive et un backend sécurisé.

## 🎯 Fonctionnalités

- ✅ **Authentification sécurisée** avec JWT
- ✅ **Gestion des utilisateurs** (inscription, connexion, profil)
- ✅ **Catalogue de logements** avec recherche et filtres
- ✅ **Réservation de logements**
- ✅ **Tableau de bord utilisateur**
- ✅ **Interface responsive** (mobile-friendly)
- ✅ **API REST** bien documentée

## 🏗️ Architecture

Le projet est structuré en trois couches :

```
projet-kotbihousing/
├── backend/          # API Spring Boot
├── frontend/         # Interface React
├── BD/              # Scripts de base de données
└── docker-compose.yml # Orchestration des services
```

### Stack Technologique

**Frontend:**
- React 19.2.5
- Vite (bundler moderne)
- React Router DOM (navigation)
- Axios (requêtes HTTP)
- Lucide React (icônes)

**Backend:**
- Spring Boot 3.4.5
- Java 17
- Spring Security
- JWT (authentification)
- JPA/Hibernate (ORM)
- MySQL 8.0

**Infrastructure:**
- Docker & Docker Compose
- MySQL (base de données)

## 📋 Prérequis

Avant de commencer, assurez-vous d'avoir installé :

- **Docker** et **Docker Compose** ([Installation Docker](https://docs.docker.com/get-docker/))
- **Node.js 16+** (pour le développement frontend)
- **Java 17+** (pour le développement backend)
- **Maven** (pour le développement backend)
- **Git**

## 🚀 Installation et Démarrage Rapide

### Option 1: Avec Docker Compose (Recommandé)

1. **Cloner le repository**
```bash
git clone https://github.com/khadijaourahou/projet-kotbihousing.git
cd projet-kotbihousing
```

2. **Lancer l'application complète**
```bash
docker-compose up -d
```

3. **Accéder aux services**
- Frontend: http://localhost:3000
- Backend API: http://localhost:8080
- Base de données: localhost:3307

### Option 2: Démarrage Manuel

#### Backend
```bash
cd backend
mvn clean install
mvn spring-boot:run
```
Le backend démarre sur `http://localhost:8080`

#### Frontend
```bash
cd frontend
npm install
npm run dev
```
Le frontend démarre sur `http://localhost:5173`

#### Base de Données
```bash
# Importer le schéma
mysql -u root -p < BD/rooms_db.sql
```

## 💻 Développement

### Frontend

```bash
cd frontend

# Installation des dépendances
npm install

# Développement en mode watch
npm run dev

# Build production
npm run build

# Vérification avec linter
npm run lint

# Preview build
npm run preview
```

### Backend

```bash
cd backend

# Compilation
mvn clean compile

# Tests
mvn test

# Build
mvn clean package

# Exécution
mvn spring-boot:run
```

## 📡 API

Le backend fournit une API REST sécurisée avec les endpoints principaux :

### Authentification
- `POST /api/auth/register` - Inscription
- `POST /api/auth/login` - Connexion
- `POST /api/auth/logout` - Déconnexion

### Logements
- `GET /api/rooms` - Liste tous les logements
- `GET /api/rooms/{id}` - Détails d'un logement
- `POST /api/rooms` - Créer un logement (admin)
- `PUT /api/rooms/{id}` - Modifier un logement (admin)
- `DELETE /api/rooms/{id}` - Supprimer un logement (admin)

### Réservations
- `GET /api/reservations` - Mes réservations
- `POST /api/reservations` - Créer une réservation
- `PUT /api/reservations/{id}` - Modifier une réservation
- `DELETE /api/reservations/{id}` - Annuler une réservation

> Toutes les requêtes doivent inclure le token JWT dans le header `Authorization: Bearer <token>`

## 🗄️ Base de Données

Le schéma de base de données est situé dans `BD/rooms_db.sql` et inclut les tables principales :

- `users` - Utilisateurs et authentification
- `rooms` - Catalogue de logements
- `reservations` - Réservations d'utilisateurs
- `categories` - Catégories de logements

## 🔐 Configuration de Sécurité

### Variables d'Environnement (Backend)

```properties
SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/rooms_db
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=root
SPRING_JPA_HIBERNATE_DDL_AUTO=update
JWT_SECRET=votre_clé_secrète_jwt
JWT_EXPIRATION=86400000
```

## 📦 Déploiement

### Déploiement avec Docker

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

### La base de données ne démarre pas
```bash
# Vérifier les volumes Docker
docker volume ls
docker volume inspect kotbihousing-mysql-data

# Nettoyer et redémarrer
docker-compose down -v
docker-compose up -d
```

### Erreurs de connexion au backend
- Vérifier que le backend écoute sur le port 8080
- Vérifier la connexion base de données : `docker-compose logs backend`
- Vérifier l'URL API dans le frontend

### Frontend ne charge pas
- Nettoyer le cache : `npm run build && npm run preview`
- Vérifier les dépendances : `npm install`

## 📝 Scripts Utiles

```bash
# Démarrage complet
docker-compose up -d

# Arrêt gracieux
docker-compose down

# Logs temps réel
docker-compose logs -f

# Redémarrer un service spécifique
docker-compose restart backend

# Réinitialiser la base de données
docker-compose down -v && docker-compose up -d
```

## 🤝 Contribution

Les contributions sont bienvenues ! Pour contribuer :

1. **Fork** le repository
2. Créer une branche (`git checkout -b feature/ma-feature`)
3. Commiter vos changements (`git commit -m 'Ajouter ma-feature'`)
4. Pousser vers la branche (`git push origin feature/ma-feature`)
5. Ouvrir une **Pull Request**

### Directives de code
- Suivre le style de code existant
- Ajouter des tests pour les nouvelles fonctionnalités
- Mettre à jour la documentation si nécessaire
- Vérifier que le lint passe : `npm run lint`

## 📄 Licence

Ce projet est sous licence MIT. Voir le fichier [LICENSE](LICENSE) pour plus de détails.

## 👨‍💻 Auteurs

- OURAHOU KHADIJA otre Nom - Initial work
- CHARIF CHAIMA - Initial work
- HATTI ASMAA - Initial work
- ELFADIL HANANE - Initial work
- ROUIGUI SAMIA- Initial work

## 📞 Support

Pour toute question ou problème :
- Ouvrir une **Issue** sur GitHub
- Consulter la documentation existante
- Contacter l'équipe de développement

## 🗺️ Roadmap

- [ ] Système de notifications par email
- [ ] Intégration paiement (Stripe, PayPal)
- [ ] Avis et notes des utilisateurs
- [ ] Chat entre propriétaire et locataire
- [ ] Application mobile (React Native)
- [ ] Tableau de bord admin avancé
- [ ] Analytics et rapports

---

**Dernière mise à jour:** Juin 2026  
**Statut:** En développement actif ✅
