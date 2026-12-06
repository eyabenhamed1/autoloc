package tn.esprit.tpfoyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.tpfoyer.entities.Agence;

import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    // Atelier Keywords
    List<Agence> findByVille(String ville);
    List<Agence> findByNomEndingWithIgnoreCase(String fin);

    // Atelier JPQL
    @Query("SELECT a.nom, COUNT(v) FROM Agence a LEFT JOIN Vehicule v ON v.agence = a " +
            "GROUP BY a.idAgence, a.nom")
    List<Object[]> countVehiculesByAgence();
}