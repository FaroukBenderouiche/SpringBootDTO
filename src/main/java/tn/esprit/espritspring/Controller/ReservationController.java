package tn.esprit.espritspring.Controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.espritspring.Entities.Foyer;
import tn.esprit.espritspring.Entities.Reservation;
import tn.esprit.espritspring.Services.FoyerService;
import tn.esprit.espritspring.Services.ReservationService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Reservation")
public class ReservationController {

    @Autowired
    ReservationService reservationService;

    @PostMapping("/ajouterReservation")
    public Reservation ajouterReservation(@RequestBody Reservation reservation) {
        return reservationService.addReservation(reservation);
    }

    @PutMapping("/modifierReservation")
    public Reservation updateReservation(@RequestBody Reservation reservation) {
        return reservationService.updateReservation(reservation);
    }

    @DeleteMapping("/supprimerReservation/{idReservation}")
    public void deleteReservation(@PathVariable String idReservation) {
        reservationService.deleteReservation(idReservation);
    }


    @GetMapping("/allReservation")
    public List<Reservation> getAllReservation() {
        return reservationService.findReservation();
    }
}
