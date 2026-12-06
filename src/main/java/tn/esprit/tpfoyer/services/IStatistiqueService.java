package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.entities.Reservation;
import tn.esprit.tpfoyer.entities.Vehicule;

import java.util.List;

public interface IStatistiqueService {
    List<Vehicule> getVehiculesByAgence(Long idAgence);
    List<Reservation> getReservationsByClient(Long idClient);
    List<Object[]> countVehiculesByAgence();
    List<Object[]> countReservationsByClient();
}