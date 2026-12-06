package tn.esprit.tpfoyer.services;

import tn.esprit.tpfoyer.entities.Employe;
import tn.esprit.tpfoyer.entities.Vehicule;

public interface IAffectationService {
    // ManyToOne : Employe -> Agence
    Employe desaffecterEmploye(Long idEmploye);
    Employe affecterEmploye(Long idEmploye, Long idAgence);

    // ManyToOne : Vehicule -> Agence
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    // ManyToMany : Vehicule <-> Equipement
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}