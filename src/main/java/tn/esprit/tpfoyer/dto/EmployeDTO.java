package tn.esprit.tpfoyer.dto;

import lombok.*;
import tn.esprit.tpfoyer.enums.RoleEmploye;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class EmployeDTO {
    private Long idEmploye;
    private String nom;
    private String prenom;
    private RoleEmploye role;
    private String nomAgence;   // vient de l'entité Agence
}