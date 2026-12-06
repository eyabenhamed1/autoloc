package tn.esprit.tpfoyer.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.tpfoyer.entities.*;
import tn.esprit.tpfoyer.enums.*;
import tn.esprit.tpfoyer.repository.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class RechercheServiceImpl implements IRechercheService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IReservationRepository reservationRepository;
    private final IMaintenanceRepository maintenanceRepository;

    public List<Vehicule> vehiculesParMarque(String marque) { return vehiculeRepository.findByMarque(marque); }
    public List<Vehicule> vehiculesParCategorie(CategorieVehicule c) { return vehiculeRepository.findByCategorie(c); }
    public List<Vehicule> vehiculesParStatut(StatutVehicule s) { return vehiculeRepository.findByStatut(s); }
    public List<Agence> agencesParVille(String ville) { return agenceRepository.findByVille(ville); }
    public List<Vehicule> vehiculesMarqueContient(String t) { return vehiculeRepository.findByMarqueContainingIgnoreCase(t); }
    public List<Vehicule> vehiculesModeleCommencePar(String d) { return vehiculeRepository.findByModeleStartingWithIgnoreCase(d); }
    public List<Agence> agencesNomSeTerminePar(String f) { return agenceRepository.findByNomEndingWithIgnoreCase(f); }
    public List<Vehicule> vehiculesTarifSuperieur(BigDecimal t) { return vehiculeRepository.findByTarifJournalierGreaterThan(t); }
    public List<Vehicule> vehiculesTarifInferieur(BigDecimal t) { return vehiculeRepository.findByTarifJournalierLessThan(t); }
    public List<Vehicule> vehiculesTarifSuperieurOuEgal(BigDecimal t) { return vehiculeRepository.findByTarifJournalierGreaterThanEqual(t); }
    public List<Vehicule> vehiculesMarqueEtStatut(String m, StatutVehicule s) { return vehiculeRepository.findByMarqueAndStatut(m, s); }
    public List<Vehicule> vehiculesSuvOuBerline() { return vehiculeRepository.findByCategorieOrCategorie(CategorieVehicule.SUV, CategorieVehicule.BERLINE); }
    public List<Vehicule> vehiculesMarqueEtTarifInferieur(String m, BigDecimal t) { return vehiculeRepository.findByMarqueAndTarifJournalierLessThan(m, t); }
    public List<Reservation> reservationsDebutApres(LocalDate d) { return reservationRepository.findByDateDebutAfter(d); }
    public List<Reservation> reservationsFinAvant(LocalDate d) { return reservationRepository.findByDateFinBefore(d); }
    public List<Maintenance> maintenancesFinEntre(LocalDate d, LocalDate f) { return maintenanceRepository.findByDateFinBetween(d, f); }
    public List<Vehicule> disponiblesTarifCroissant() { return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE); }
    public List<Vehicule> vehiculesTarifDecroissant() { return vehiculeRepository.findAllByOrderByTarifJournalierDesc(); }
}