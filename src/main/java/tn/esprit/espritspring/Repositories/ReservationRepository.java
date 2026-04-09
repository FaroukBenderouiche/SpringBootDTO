package tn.esprit.espritspring.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.espritspring.Entities.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation,String> {
}
