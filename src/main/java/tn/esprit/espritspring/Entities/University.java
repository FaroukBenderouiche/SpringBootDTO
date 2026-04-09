package tn.esprit.espritspring.Entities;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor


public class University {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idUniversity;
    String nomUniversite  ;
    String adresss ;

    @OneToOne
    public Foyer foyer;

}
