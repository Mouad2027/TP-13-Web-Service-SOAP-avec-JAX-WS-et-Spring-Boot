# TP_13 - Service SOAP Spring Boot

Service Web SOAP avec Spring Boot et Apache CXF pour gestion des comptes bancaires.

**Auteur:** Goaichi Mouad  
**GitHub:** [https://github.com/Mouad202](https://github.com/Mouad202)

## Description

Ce projet démontre l'implémentation d'un service web SOAP en utilisant Spring Boot et Apache CXF. Il permet de gérer des comptes bancaires avec des opérations CRUD complètes.

## Démarrage
```bash
mvn spring-boot:run
```

Service disponible sur `http://localhost:8082/services/ws?wsdl`

## Endpoints SOAP
- `getComptes()` - Liste tous les comptes
- `getCompteById(Long id)` - Compte par ID
- `createCompte(double solde, TypeCompte type)` - Créer compte
- `deleteCompte(Long id)` - Supprimer compte

## Test
Utiliser SOAP UI ou client Java pour tester les opérations.
