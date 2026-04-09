package tn.esprit.espritspring.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.espritspring.Entities.University;

public interface UniversityRepository extends JpaRepository<University,Long> {
}
