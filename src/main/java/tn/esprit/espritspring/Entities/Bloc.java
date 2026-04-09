package tn.esprit.espritspring.Entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tn.esprit.espritspring.Entities.Foyer ;

import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Bloc {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    long  idBloc ;
    String nomBloc ;
    long capacitybloc ;

    @ManyToOne
    public Foyer foyer ;

    @OneToMany(cascade = CascadeType.ALL ,mappedBy = "bloc")
    private Set<Chambre> chambres = new HashSet<>();   ;

}
