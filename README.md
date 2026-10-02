# Secur'Ambu

Application Android de gestion et de suivi d'ambulances, développée en Kotlin.

## Fonctionnalités

- Authentification OAuth 2.0 avec gestion des rôles (Patient, Chauffeur)
- Transmission des demandes en temps réel entre appareils (Firebase Realtime Database)
- Notifications push (Firebase Cloud Messaging)
- Historique des interventions (Room, RecyclerView)

## Technologies

Kotlin, Android Studio, Room, Firebase (Realtime Database, Cloud Messaging), Google Maps, OkHttp (SSL Pinning), ProGuard, ContentProvider, GitHub Actions

## CI/CD

À chaque push, un workflow GitHub Actions exécute les tests unitaires, génère le bundle de release (AAB) et le publie comme artefact.

## Installation

1. Cloner le dépôt
2. Ajouter votre fichier `google-services.json` (Firebase) dans le dossier `app/`
3. Ouvrir le projet dans Android Studio et lancer l'application

## Auteur

Othmane Kharroub, étudiant en Développement Digital (option Applications Mobiles), ISTA Oued Zem
