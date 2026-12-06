package tn.esprit.tpfoyer.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.CompteDTO;
import tn.esprit.tpfoyer.dto.ReservationDTO;
import tn.esprit.tpfoyer.dto.VehiculeDTO;
import tn.esprit.tpfoyer.mapper.AutoLocMapper;
import tn.esprit.tpfoyer.services.IStatistiqueService;

import java.util.List;

@RestController
@RequestMapping("/statistiques")
@RequiredArgsConstructor
public class StatistiqueController {

    private final IStatistiqueService service;
    private final AutoLocMapper mapper;

    @GetMapping("/vehicules/agence/{idAgence}")
    public List<VehiculeDTO> vehiculesParAgence(@PathVariable("idAgence") Long idAgence) {
        return service.getVehiculesByAgence(idAgence).stream().map(mapper::toDto).toList();
    }

    @GetMapping("/reservations/client/{idClient}")
    public List<ReservationDTO> reservationsParClient(@PathVariable("idClient") Long idClient) {
        return service.getReservationsByClient(idClient).stream().map(mapper::toDto).toList();
    }

    @GetMapping("/vehicules-par-agence")
    public List<CompteDTO> compterVehicules() {
        return service.countVehiculesByAgence().stream()
                .map(l -> new CompteDTO((String) l[0], (Long) l[1])).toList();
    }

    @GetMapping("/reservations-par-client")
    public List<CompteDTO> compterReservations() {
        return service.countReservationsByClient().stream()
                .map(l -> new CompteDTO((String) l[0], (Long) l[1])).toList();
    }
}