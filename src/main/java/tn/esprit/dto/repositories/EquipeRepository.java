package tn.esprit.dto.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.dto.entities.Equipe;

public interface EquipeRepository extends JpaRepository<Equipe, Long> {}