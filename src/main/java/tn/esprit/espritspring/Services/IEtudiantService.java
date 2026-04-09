package tn.esprit.espritspring.Services;


import tn.esprit.espritspring.Entities.Etudiant;

import java.util.List;

public interface IEtudiantService {

    Etudiant addEtudiant (Etudiant etudiant);

    Etudiant updateEtudiant (Etudiant etudiant);

    void deleteEtudiant (Long idEtudiant);

    List<Etudiant> findEtudiant ();
}
