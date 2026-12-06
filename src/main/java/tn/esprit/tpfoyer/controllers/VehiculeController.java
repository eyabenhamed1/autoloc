package tn.esprit.tpfoyer.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.VehiculeDTO;
import tn.esprit.tpfoyer.mapper.AutoLocMapper;
import tn.esprit.tpfoyer.services.IVehiculeService;

import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
public class VehiculeController {

    private final IVehiculeService vehiculeService;
    private final AutoLocMapper mapper;

    @PostMapping
    public VehiculeDTO ajouter(@RequestBody VehiculeDTO dto) {
        return mapper.toDto(vehiculeService.ajouter(mapper.toEntity(dto)));
    }

    @GetMapping
    public List<VehiculeDTO> lister() {
        return vehiculeService.listerTous().stream().map(mapper::toDto).toList();
    }

    @GetMapping("/{id}")
    public VehiculeDTO trouver(@PathVariable("id") Long id) {
        return mapper.toDto(vehiculeService.trouverParId(id));
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable("id") Long id) {
        vehiculeService.supprimer(id);
    }
}