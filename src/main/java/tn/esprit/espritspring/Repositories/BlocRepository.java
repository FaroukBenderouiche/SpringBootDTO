package tn.esprit.espritspring.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.Repository;
import tn.esprit.espritspring.Entities.Bloc;

public interface BlocRepository extends JpaRepository<Bloc,Long> {
}
