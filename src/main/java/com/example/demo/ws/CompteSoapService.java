package com.example.demo.ws;

import com.example.demo.entities.Compte;
import com.example.demo.entities.TypeCompte;
import com.example.demo.repositories.CompteRepository;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Date;
import java.util.List;

/**
 * Service SOAP pour la gestion des comptes bancaires.
 * Utilise JAX-WS avec Apache CXF intégré à Spring Boot pour exposer
 * les opérations CRUD sur les comptes via le protocole SOAP.
 * Ce service est publié automatiquement via la configuration CXF
 * et accessible via le WSDL généré dynamiquement.
 *
 * @author Goaichi Mouad
 * @version 1.0.0
 * @since 2026-01-02
 */
@Component
@WebService(serviceName = "BanqueWS")
public class CompteSoapService {

    @Autowired
    private CompteRepository compteRepository;

    /**
     * Récupère tous les comptes.
     *
     * @return Liste de tous les comptes en base
     */
    @WebMethod
    public List<Compte> getComptes() {
        return compteRepository.findAll();
    }

    /**
     * Récupère un compte par son ID.
     *
     * @param id Identifiant du compte
     * @return Le compte correspondant ou null si non trouvé
     */
    @WebMethod
    public Compte getCompteById(@WebParam(name = "id") Long id) {
        return compteRepository.findById(id).orElse(null);
    }

    /**
     * Crée un nouveau compte.
     *
     * @param solde Solde initial du compte
     * @param type Type de compte (COURANT ou EPARGNE)
     * @return Le compte créé avec ID généré
     */
    @WebMethod
    public Compte createCompte(@WebParam(name = "solde") double solde,
            @WebParam(name = "type") TypeCompte type) {
        Compte compte = new Compte(null, solde, new Date(), type);
        return compteRepository.save(compte);
    }

    /**
     * Supprime un compte par son ID.
     *
     * @param id Identifiant du compte à supprimer
     * @return true si suppression réussie, false si compte non trouvé
     */
    @WebMethod
    public boolean deleteCompte(@WebParam(name = "id") Long id) {
        if (compteRepository.existsById(id)) {
            compteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
