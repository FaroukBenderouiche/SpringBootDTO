package tn.esprit.espritspring.Services;

import tn.esprit.espritspring.Entities.Foyer;

import java.util.List;

public interface IFoyerService {

    Foyer addFoyer (Foyer foyer);

    Foyer updateFoyer (Foyer foyer);

    void deleteFoyer (Long idFoyer);

    List<Foyer> findFoyer ();
}
