package tn.esprit.espritspring.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.espritspring.Entities.Etudiant;

public interface EtudiantRepository extends JpaRepository<Etudiant,Long> {
}
