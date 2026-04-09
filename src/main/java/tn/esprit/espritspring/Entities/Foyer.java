package tn.esprit.espritspring.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Foyer {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long idFoyer  ;

    @Column(name = "nom_foyer")
    String NomFoyer  ;

    @Column(name = "capacity_foyer")
    long capacityFoyer ;

    @OneToMany(cascade = CascadeType.ALL,mappedBy = "foyer")
    public  List<Bloc> bloc ;

    @OneToOne(mappedBy = "foyer")
    public University university ;

}
