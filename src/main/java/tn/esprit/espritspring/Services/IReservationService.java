package tn.esprit.espritspring.Services;

import tn.esprit.espritspring.Entities.Reservation;

import java.util.List;

public interface IReservationService {

    Reservation addReservation (Reservation reservation);

    Reservation updateReservation (Reservation reservation);

    void deleteReservation (String idReservation);

    List<Reservation> findReservation ();
}
