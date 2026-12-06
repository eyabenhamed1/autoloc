package tn.esprit.tpfoyer.dto;

import lombok.*;
import tn.esprit.tpfoyer.enums.StatutReservation;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ReservationDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatutReservation statut;
}