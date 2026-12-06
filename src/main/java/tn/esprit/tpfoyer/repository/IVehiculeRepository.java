package tn.esprit.tpfoyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpfoyer.entities.Vehicule;
import tn.esprit.tpfoyer.enums.CategorieVehicule;
import tn.esprit.tpfoyer.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    List<Vehicule> findByMarque(String marque);                                             // 1
    List<Vehicule> findByCategorie(CategorieVehicule categorie);                            // 2
    List<Vehicule> findByStatut(StatutVehicule statut);                                     // 3
    List<Vehicule> findByMarqueContainingIgnoreCase(String texte);                          // 5
    List<Vehicule> findByModeleStartingWithIgnoreCase(String debut);                        // 6
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);                      // 8
    List<Vehicule> findByTarifJournalierLessThan(BigDecimal tarif);                         // 9
    List<Vehicule> findByTarifJournalierGreaterThanEqual(BigDecimal tarif);                 // 10
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);             // 11
    List<Vehicule> findByCategorieOrCategorie(CategorieVehicule c1, CategorieVehicule c2);  // 12
    List<Vehicule> findByMarqueAndTarifJournalierLessThan(String marque, BigDecimal tarif); // 13
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);            // 17
    List<Vehicule> findAllByOrderByTarifJournalierDesc();                                   // 18
}