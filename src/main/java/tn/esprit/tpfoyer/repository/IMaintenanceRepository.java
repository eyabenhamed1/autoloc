package tn.esprit.tpfoyer.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.tpfoyer.entities.Maintenance;

import java.time.LocalDate;
import java.util.List;

public interface IMaintenanceRepository extends JpaRepository<Maintenance, Long> {

    List<Maintenance> findByDateFinBetween(LocalDate debut, LocalDate fin);   // 16
}