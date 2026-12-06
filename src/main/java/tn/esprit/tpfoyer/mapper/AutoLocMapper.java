package tn.esprit.tpfoyer.mapper;

import org.springframework.stereotype.Component;
import tn.esprit.tpfoyer.dto.EmployeDTO;
import tn.esprit.tpfoyer.dto.VehiculeDTO;
import tn.esprit.tpfoyer.entities.Employe;
import tn.esprit.tpfoyer.entities.Vehicule;

@Component
public class AutoLocMapper {

    public VehiculeDTO toDto(Vehicule v) {
        VehiculeDTO dto = new VehiculeDTO();
        dto.setIdVehicule(v.getIdVehicule());
        dto.setImmatriculation(v.getImmatriculation());
        dto.setMarque(v.getMarque());
        dto.setModele(v.getModele());
        dto.setCategorie(v.getCategorie());
        dto.setTarifJournalier(v.getTarifJournalier());
        dto.setStatut(v.getStatut());
        dto.setNomAgence(v.getAgence() != null ? v.getAgence().getNom() : null);
        return dto;
    }

    // L'agence et les équipements ne se créent pas ici : ils passent par les affectations
    public Vehicule toEntity(VehiculeDTO dto) {
        Vehicule v = new Vehicule();
        v.setImmatriculation(dto.getImmatriculation());
        v.setMarque(dto.getMarque());
        v.setModele(dto.getModele());
        v.setCategorie(dto.getCategorie());
        v.setTarifJournalier(dto.getTarifJournalier());
        v.setStatut(dto.getStatut());
        return v;
    }

    public EmployeDTO toDto(Employe e) {
        EmployeDTO dto = new EmployeDTO();
        dto.setIdEmploye(e.getIdEmploye());
        dto.setNom(e.getNom());
        dto.setPrenom(e.getPrenom());
        dto.setRole(e.getRole());
        dto.setNomAgence(e.getAgence() != null ? e.getAgence().getNom() : null);
        return dto;
    }
}