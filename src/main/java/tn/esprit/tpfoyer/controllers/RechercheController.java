package tn.esprit.tpfoyer.controllers;

import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import tn.esprit.tpfoyer.dto.*;
import tn.esprit.tpfoyer.enums.*;
import tn.esprit.tpfoyer.mapper.AutoLocMapper;
import tn.esprit.tpfoyer.services.IRechercheService;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/recherche")
@RequiredArgsConstructor
public class RechercheController {

    private final IRechercheService service;
    private final AutoLocMapper mapper;

    private List<VehiculeDTO> v(List<tn.esprit.tpfoyer.entities.Vehicule> l) {
        return l.stream().map(mapper::toDto).toList();
    }
    private List<AgenceDTO> a(List<tn.esprit.tpfoyer.entities.Agence> l) {
        return l.stream().map(mapper::toDto).toList();
    }

    // Partie I
    @GetMapping("/vehicules/marque")
    public List<VehiculeDTO> parMarque(@RequestParam("marque") String marque) { return v(service.vehiculesParMarque(marque)); }

    @GetMapping("/vehicules/categorie")
    public List<VehiculeDTO> parCategorie(@RequestParam("categorie") CategorieVehicule categorie) { return v(service.vehiculesParCategorie(categorie)); }

    @GetMapping("/vehicules/statut")
    public List<VehiculeDTO> parStatut(@RequestParam("statut") StatutVehicule statut) { return v(service.vehiculesParStatut(statut)); }

    @GetMapping("/agences/ville")
    public List<AgenceDTO> agencesParVille(@RequestParam("ville") String ville) { return a(service.agencesParVille(ville)); }

    // Partie II
    @GetMapping("/vehicules/marque-contient")
    public List<VehiculeDTO> marqueContient(@RequestParam("texte") String texte) { return v(service.vehiculesMarqueContient(texte)); }

    @GetMapping("/vehicules/modele-commence")
    public List<VehiculeDTO> modeleCommence(@RequestParam("debut") String debut) { return v(service.vehiculesModeleCommencePar(debut)); }

    @GetMapping("/agences/nom-termine")
    public List<AgenceDTO> nomTermine(@RequestParam("fin") String fin) { return a(service.agencesNomSeTerminePar(fin)); }

    // Partie III
    @GetMapping("/vehicules/tarif-superieur")
    public List<VehiculeDTO> tarifSuperieur(@RequestParam("tarif") BigDecimal tarif) { return v(service.vehiculesTarifSuperieur(tarif)); }

    @GetMapping("/vehicules/tarif-inferieur")
    public List<VehiculeDTO> tarifInferieur(@RequestParam("tarif") BigDecimal tarif) { return v(service.vehiculesTarifInferieur(tarif)); }

    @GetMapping("/vehicules/tarif-superieur-egal")
    public List<VehiculeDTO> tarifSuperieurEgal(@RequestParam("tarif") BigDecimal tarif) { return v(service.vehiculesTarifSuperieurOuEgal(tarif)); }

    // Partie IV
    @GetMapping("/vehicules/marque-statut")
    public List<VehiculeDTO> marqueEtStatut(@RequestParam("marque") String marque,
                                            @RequestParam("statut") StatutVehicule statut) { return v(service.vehiculesMarqueEtStatut(marque, statut)); }

    @GetMapping("/vehicules/suv-ou-berline")
    public List<VehiculeDTO> suvOuBerline() { return v(service.vehiculesSuvOuBerline()); }

    @GetMapping("/vehicules/marque-tarif-inferieur")
    public List<VehiculeDTO> marqueTarifInferieur(@RequestParam("marque") String marque,
                                                  @RequestParam("tarif") BigDecimal tarif) { return v(service.vehiculesMarqueEtTarifInferieur(marque, tarif)); }

    // Partie V
    @GetMapping("/reservations/debut-apres")
    public List<ReservationDTO> debutApres(@RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.reservationsDebutApres(date).stream().map(mapper::toDto).toList();
    }

    @GetMapping("/reservations/fin-avant")
    public List<ReservationDTO> finAvant(@RequestParam("date") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return service.reservationsFinAvant(date).stream().map(mapper::toDto).toList();
    }

    @GetMapping("/maintenances/fin-entre")
    public List<MaintenanceDTO> finEntre(@RequestParam("debut") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate debut,
                                         @RequestParam("fin") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fin) {
        return service.maintenancesFinEntre(debut, fin).stream().map(mapper::toDto).toList();
    }

    // Partie VI
    @GetMapping("/vehicules/disponibles-tarif-croissant")
    public List<VehiculeDTO> disponiblesCroissant() { return v(service.disponiblesTarifCroissant()); }

    @GetMapping("/vehicules/tarif-decroissant")
    public List<VehiculeDTO> tarifDecroissant() { return v(service.vehiculesTarifDecroissant()); }
}