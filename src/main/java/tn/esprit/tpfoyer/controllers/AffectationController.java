package tn.esprit.tpfoyer.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.EmployeDTO;
import tn.esprit.tpfoyer.dto.VehiculeDTO;
import tn.esprit.tpfoyer.mapper.AutoLocMapper;
import tn.esprit.tpfoyer.services.IAffectationService;

@RestController
@RequestMapping("/affectations")
@RequiredArgsConstructor
public class AffectationController {

    private final IAffectationService affectationService;
    private final AutoLocMapper mapper;

    @PutMapping("/employes/{idEmploye}/desaffecter")
    public EmployeDTO desaffecterEmploye(@PathVariable("idEmploye") Long idEmploye) {
        return mapper.toDto(affectationService.desaffecterEmploye(idEmploye));
    }

    @PutMapping("/employes/{idEmploye}/agence/{idAgence}")
    public EmployeDTO affecterEmploye(@PathVariable("idEmploye") Long idEmploye,
                                      @PathVariable("idAgence") Long idAgence) {
        return mapper.toDto(affectationService.affecterEmploye(idEmploye, idAgence));
    }

    @PutMapping("/vehicules/{idVehicule}/agence/{idAgence}")
    public VehiculeDTO affecterVehicule(@PathVariable("idVehicule") Long idVehicule,
                                        @PathVariable("idAgence") Long idAgence) {
        return mapper.toDto(affectationService.affecterVehicule(idVehicule, idAgence));
    }

    @PutMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    public VehiculeDTO affecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                          @PathVariable("idEquipement") Long idEquipement) {
        return mapper.toDto(affectationService.affecterEquipement(idVehicule, idEquipement));
    }

    @DeleteMapping("/vehicules/{idVehicule}/equipements/{idEquipement}")
    public VehiculeDTO desaffecterEquipement(@PathVariable("idVehicule") Long idVehicule,
                                             @PathVariable("idEquipement") Long idEquipement) {
        return mapper.toDto(affectationService.desaffecterEquipement(idVehicule, idEquipement));
    }
}