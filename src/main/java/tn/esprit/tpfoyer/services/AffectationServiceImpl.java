package tn.esprit.tpfoyer.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.tpfoyer.entities.Agence;
import tn.esprit.tpfoyer.entities.Employe;
import tn.esprit.tpfoyer.entities.Equipement;
import tn.esprit.tpfoyer.entities.Vehicule;
import tn.esprit.tpfoyer.repository.*;

@Service
@RequiredArgsConstructor
@Transactional
public class AffectationServiceImpl implements IAffectationService {

    private final IEmployeRepository employeRepository;
    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;

    @Override
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye).orElseThrow();
        employe.setAgence(null);
        return employeRepository.save(employe);
    }

    @Override
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye).orElseThrow();
        Agence agence = agenceRepository.findById(idAgence).orElseThrow();
        employe.setAgence(agence);
        return employeRepository.save(employe);
    }

    @Override
    public Vehicule affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElseThrow();
        Agence agence = agenceRepository.findById(idAgence).orElseThrow();
        vehicule.setAgence(agence);
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElseThrow();
        Equipement equipement = equipementRepository.findById(idEquipement).orElseThrow();
        if (!vehicule.getEquipements().contains(equipement)) {
            vehicule.getEquipements().add(equipement);
        }
        return vehiculeRepository.save(vehicule);
    }

    @Override
    public Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule).orElseThrow();
        Equipement equipement = equipementRepository.findById(idEquipement).orElseThrow();
        vehicule.getEquipements().remove(equipement);
        return vehiculeRepository.save(vehicule);
    }
}