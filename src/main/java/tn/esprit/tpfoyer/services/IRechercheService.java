package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.entities.*;
import tn.esprit.tpfoyer.enums.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IRechercheService {
    List<Vehicule> vehiculesParMarque(String marque);
    List<Vehicule> vehiculesParCategorie(CategorieVehicule categorie);
    List<Vehicule> vehiculesParStatut(StatutVehicule statut);
    List<Agence> agencesParVille(String ville);
    List<Vehicule> vehiculesMarqueContient(String texte);
    List<Vehicule> vehiculesModeleCommencePar(String debut);
    List<Agence> agencesNomSeTerminePar(String fin);
    List<Vehicule> vehiculesTarifSuperieur(BigDecimal tarif);
    List<Vehicule> vehiculesTarifInferieur(BigDecimal tarif);
    List<Vehicule> vehiculesTarifSuperieurOuEgal(BigDecimal tarif);
    List<Vehicule> vehiculesMarqueEtStatut(String marque, StatutVehicule statut);
    List<Vehicule> vehiculesSuvOuBerline();
    List<Vehicule> vehiculesMarqueEtTarifInferieur(String marque, BigDecimal tarif);
    List<Reservation> reservationsDebutApres(LocalDate date);
    List<Reservation> reservationsFinAvant(LocalDate date);
    List<Maintenance> maintenancesFinEntre(LocalDate debut, LocalDate fin);
    List<Vehicule> disponiblesTarifCroissant();
    List<Vehicule> vehiculesTarifDecroissant();
}