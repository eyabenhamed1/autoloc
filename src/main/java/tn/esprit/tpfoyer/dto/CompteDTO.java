package tn.esprit.tpfoyer.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CompteDTO {
    private String libelle;   // nom de l'agence ou du client
    private Long nombre;
}