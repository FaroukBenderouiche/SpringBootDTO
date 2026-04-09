package tn.esprit.espritspring.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import tn.esprit.espritspring.Entities.Chambre ;
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Reservation {

    @Id
    String idReservation;

    @Temporal(TemporalType.DATE)  // Add this if using java.util.Date
    Date anneUniversitaire ;
    boolean estValide;




    @ManyToMany(cascade = CascadeType.ALL)
    private List<Etudiant>  etudiants ;
}
 