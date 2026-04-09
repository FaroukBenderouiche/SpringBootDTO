package tn.esprit.dto.DTOs;

import lombok.*;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public class EquipeDTO {
        // id absent = masqué automatiquement
        private String nom;
        private String specialite;
}
