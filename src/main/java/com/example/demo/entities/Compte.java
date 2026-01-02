package com.example.demo.entities;

import jakarta.persistence.*;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * Entité JPA représentant un compte bancaire.
 * Cette classe est mappée à la base de données via JPA et utilise
 * les annotations JAXB pour permettre la sérialisation/désérialisation XML
 * requise par les services SOAP. Elle contient toutes les informations
 * relatives à un compte bancaire : identifiant, solde, date de création et type.
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class Compte {

    /**
     * Identifiant unique du compte.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Solde actuel du compte.
     */
    private double solde;

    /**
     * Date de création du compte.
     */
    @Temporal(TemporalType.DATE)
    private Date dateCreation;

    /**
     * Type du compte (COURANT ou EPARGNE).
     */
    @Enumerated(EnumType.STRING)
    private TypeCompte type;
}
