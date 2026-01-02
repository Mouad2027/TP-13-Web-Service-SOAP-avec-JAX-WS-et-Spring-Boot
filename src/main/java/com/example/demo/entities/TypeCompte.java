package com.example.demo.entities;

/**
 * Énumération des types de comptes bancaires disponibles.
 * Définit les différentes catégories de comptes que le système peut gérer.
 * Chaque type de compte peut avoir des règles métier et des comportements spécifiques.
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
public enum TypeCompte {
    /**
     * Compte courant pour transactions quotidiennes.
     */
    COURANT,

    /**
     * Compte épargne pour l'épargne.
     */
    EPARGNE
}
