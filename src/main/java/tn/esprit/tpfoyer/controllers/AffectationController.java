package tn.esprit.tpfoyer.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.entities.Employe;
import tn.esprit.tpfoyer.entities.Vehicule;
import tn.esprit.tpfoyer.services.IAffectationService;

@RestController
@RequestMapping("/affectations")
@RequiredArgsConstructor
public class AffectationController {

    private final IAffectationService affectationService;

    @PutMapping("/employes/{idEmploye}/desaffecter")
    public Employe desaffecterEmploye(@PathVariable("idEmploye") Long idEmploye) {
        return affectationService.desaffecterEmploye(idEmploye);
    }

    @PutMapping("/employes/{idEmploye}/agence/{idAgence}")
    public Employe affecterEmploye(@PathVariable("idEmploye") Long idEmploye,
                                   @PathVariable("idAgence") Long idAgence) {
        return affectationService.affecterEmploye(idEmploye, idAgence);
    }

    @PutMapping("/vehicules/{idVehicule}/agence/{idAgence}")
    public Vehicule affecterVehicule(@PathVariable("idVehicule") Long idVehicule,
                                     @PathVariable("idAgence") Long idAgence) {
        return affectationService.affecterVehicule(idVehicule, idAgence);
    }

    @PutMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    public Vehicule affecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                       @PathVariable("idEquipement") Long idEquipement) {
        return affectationService.affecterEquipement(idVehicule, idEquipement);
    }

    @DeleteMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    public Vehicule desaffecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                          @PathVariable("idEquipement") Long idEquipement) {
        return affectationService.desaffecterEquipement(idVehicule, idEquipement);
    }
}