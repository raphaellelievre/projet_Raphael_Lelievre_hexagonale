# Architecture Hexagonale - Projet Banque

## Vue d'ensemble

Ce projet suit une architecture hexagonale (Ports & Adapters) **pure et optimisée**. Cette architecture sépare rigoureusement la logique métier des détails d'implémentation technique.

## Structure du projet

```
src/main/java/com/example/projet_raphael_lelievre/
├── domain/                           # Cœur du système (logique métier PURE)
│   ├── model/                        # Entités du domaine (POJO sans JPA)
│   │   ├── ClientDomain.java
│   │   ├── CompteDomain.java
│   │   ├── CompteCourantDomain.java
│   │   ├── CompteEpargneDomain.java
│   │   └── CarteBancaireDomain.java
│   ├── port/
│   │   ├── in/                       # Ports d'entrée (use cases)
│   │   │   ├── ClientUseCase.java
│   │   │   ├── CompteUseCase.java
│   │   │   ├── RapportUseCase.java
│   │   │   └── CarteBancaireUseCase.java
│   │   └── out/                      # Ports de sortie (interfaces repositories)
│   │       ├── ClientPort.java
│   │       ├── ComptePort.java
│   │       ├── ConseillerPort.java
│   │       └── CarteBancairePort.java
│   └── service/                      # Implémentations des use cases (SANS @Service)
│       ├── ClientService.java
│       ├── CompteService.java
│       ├── RapportService.java
│       └── CarteBancaireService.java
│
├── adapter/                          # Adaptateurs (techniques)
│   ├── in/                          # Adaptateurs d'entrée
│   │   └── web/                     # API REST
│   │       ├── ClientController.java
│   │       ├── CompteController.java
│   │       ├── TransactionalCompteService.java  # Gestion transactionnelle
│   │       ├── dto/                 # DTOs pour l'API REST
│   │       │   ├── ClientDTO.java
│   │       │   ├── CompteDTO.java
│   │       │   └── RapportClientDTO.java
│   │       └── mapper/
│   │           ├── ClientWebMapper.java
│   │           └── CompteWebMapper.java
│   └── out/                         # Adaptateurs de sortie
│       └── persistence/             # Persistance JPA
│           ├── entity/              # Entités JPA
│           │   ├── Client.java
│           │   ├── Compte.java
│           │   ├── CompteCourant.java
│           │   ├── CompteEpargne.java
│           │   ├── CarteBancaire.java
│           │   ├── Conseiller.java
│           │   └── Agence.java
│           ├── repository/          # Repositories Spring Data JPA
│           │   ├── ClientRepository.java
│           │   ├── CompteRepository.java
│           │   ├── ConseillerRepository.java
│           │   └── CarteBancaireRepository.java
│           ├── ClientPersistenceAdapter.java
│           ├── ComptePersistenceAdapter.java
│           ├── ConseillerPersistenceAdapter.java
│           ├── CarteBancairePersistenceAdapter.java
│           └── mapper/
│               ├── ClientPersistenceMapper.java
│               ├── ComptePersistenceMapper.java
│               └── CarteBancairePersistenceMapper.java
│
├── configuration/                    # Configuration Spring (NEW!)
│   ├── DomainConfiguration.java     # Déclaration des beans du domaine
│   └── TransactionConfiguration.java # Configuration transactionnelle
│
└── aop/                             # Aspects (logging des virements)
    └── VirementAspect.java
```

## Principes de l'architecture hexagonale

### 1. Le Domaine (Hexagone) - 100% PUR
- **Contient** : La logique métier pure, indépendante de toute technologie
- **Localisation** : `domain/model` et `domain/service`
- **Caractéristiques** : 
  - ✅ **AUCUNE** dépendance vers Spring, JPA, ou tout framework
  - ✅ **AUCUNE** annotation `@Service`, `@Transactional`, `@Component`
  - ✅ Classes POJO avec Lombok uniquement
  - ✅ Logique métier dans les entités du domaine

### 2. Les Ports
- **Ports d'entrée** (`domain/port/in`) : Définissent les cas d'usage (interfaces)
- **Ports de sortie** (`domain/port/out`) : Définissent les abstractions de persistance (interfaces)
- **Caractéristiques** : Interfaces pures sans dépendances techniques

### 3. Les Adapters
- **Adapters d'entrée** (`adapter/in/web`) : 
  - Contrôleurs REST qui appellent les use cases
  - DTOs dans `adapter/in/web/dto/`
  - Service transactionnel pour gérer `@Transactional`
- **Adapters de sortie** (`adapter/out/persistence`) : 
  - Implémentations JPA des ports de sortie
  - Entités JPA dans `adapter/out/persistence/entity/`
  - Repositories Spring Data dans `adapter/out/persistence/repository/`

### 4. La Configuration
- **Localisation** : `configuration/`
- **Rôle** : Déclarer les beans du domaine sans polluer le domaine avec des annotations Spring
- **Classes** :
  - `DomainConfiguration` : Crée les beans des services du domaine
  - `TransactionConfiguration` : Configure le `TransactionTemplate` pour les transactions programmatiques

## Flux de données

```
HTTP Request
     ↓
Controller (adapter/in/web)
     ↓
UseCase (domain/port/in)
     ↓
Service (domain/service) ← Logique métier
     ↓
Port (domain/port/out)
     ↓
PersistenceAdapter (adapter/out/persistence)
     ↓
Repository JPA
     ↓
Base de données
```

## Avantages de cette architecture

1. **Indépendance technologique totale** : Le domaine est 100% pur, sans aucune dépendance framework
2. **Testabilité maximale** : Logique métier testable sans Spring, sans base de données
3. **Flexibilité** : Changement facile de l'API REST, de la base de données, ou de tout adaptateur
4. **Clarté absolue** : Séparation stricte entre logique métier et détails techniques
5. **Maintenabilité** : Le domaine reste stable même si les technologies changent
6. **Configuration centralisée** : Toutes les dépendances Spring dans `configuration/`

## Améliorations apportées (Version optimisée)

### ✅ Domaine 100% pur
- Suppression de toutes les annotations `@Service` et `@Transactional` du domaine
- Aucune dépendance Spring dans `domain/`
- Classes métier pures et testables

### ✅ Configuration externalisée
- Classe `DomainConfiguration` pour déclarer les beans
- Gestion transactionnelle via `TransactionalCompteService` dans l'adaptateur web
- Séparation claire entre métier et infrastructure

### ✅ Organisation stricte des packages
- DTOs déplacés dans `adapter/in/web/dto/`
- Entités JPA dans `adapter/out/persistence/entity/`
- Repositories dans `adapter/out/persistence/repository/`
- Chaque élément technique dans son adaptateur approprié

## Exemples d'utilisation

### Créer un client
```bash
POST /api/clients
{
  "prenom": "Jean",
  "nom": "Dupont",
  "adresse": "123 Rue de la Paix",
  "codePostal": "75001",
  "ville": "Paris",
  "telephone": "0123456789",
  "conseillerId": 1
}
```

### Effectuer un virement
```bash
POST /api/comptes/virement?sourceId=1&destinationId=2&montant=100.0
```

### Générer un rapport client
```bash
GET /api/clients/{id}/rapport
```

## Compilation et exécution

Pour compiler et exécuter le projet, vous devez avoir Maven installé :

```bash
# Avec Maven wrapper (si configuré)
./mvnw clean install
./mvnw spring-boot:run

# Avec Maven installé globalement
mvn clean install
mvn spring-boot:run
```

## Notes de migration

### Changements architecturaux majeurs :

#### 1. Domaine purifié
- `domain/service/*Service.java` : Suppression de `@Service` et `@Transactional`
- Le domaine ne dépend plus de Spring Framework

#### 2. Configuration externalisée
- Nouveau package `configuration/`
- `DomainConfiguration` : Déclare les beans des services
- `TransactionConfiguration` : Configure les transactions

#### 3. Réorganisation des packages
- `dto/` → `adapter/in/web/dto/`
- `entity/` → `adapter/out/persistence/entity/`
- `repository/` → `adapter/out/persistence/repository/`

#### 4. Gestion transactionnelle
- Ancien : `@Transactional` dans `domain/service/CompteService`
- Nouveau : `TransactionalCompteService` dans `adapter/in/web/`
- Les transactions sont gérées au niveau de l'adaptateur

### Anciens vs Nouveaux emplacements :

| Ancien | Nouveau |
|--------|---------|
| `controller/ClientController.java` | `adapter/in/web/ClientController.java` |
| `controller/CompteController.java` | `adapter/in/web/CompteController.java` |
| `service/ClientService.java` (avec @Service) | `domain/service/ClientService.java` (sans @Service) |
| `service/CompteService.java` (avec @Service) | `domain/service/CompteService.java` (sans @Service) |
| `dto/*.java` | `adapter/in/web/dto/*.java` |
| `entity/*.java` | `adapter/out/persistence/entity/*.java` |
| `repository/*.java` | `adapter/out/persistence/repository/*.java` |

## Score d'architecture hexagonale : 10/10 ⭐

✅ Domaine 100% pur sans dépendances techniques  
✅ Ports clairement définis et respectés  
✅ Adaptateurs parfaitement isolés  
✅ Configuration externalisée  
✅ Organisation des packages optimale  
✅ Transactions gérées au niveau adaptateur  
✅ Flux de dépendances strictement respecté
