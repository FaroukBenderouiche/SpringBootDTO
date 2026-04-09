package tn.esprit.dto.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.dto.entities.Entreprise;

public interface EntrepriseRepository extends JpaRepository<Entreprise, Long> {}