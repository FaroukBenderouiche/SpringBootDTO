package tn.esprit.espritspring.Services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.espritspring.Entities.Reservation;
import tn.esprit.espritspring.Repositories.ReservationRepository;

import java.util.List;

@Service
public class ReservationService implements IReservationService{

    @Autowired
    ReservationRepository reservationRepository;

    @Override
    public Reservation addReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public Reservation updateReservation(Reservation reservation) {
        return reservationRepository.save(reservation);
    }

    @Override
    public void deleteReservation(String idReservation) {

        reservationRepository.deleteById(idReservation);

    }

    @Override
    public List<Reservation> findReservation() {
        return reservationRepository.findAll();
    }




}
