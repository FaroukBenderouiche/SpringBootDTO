package tn.esprit.espritspring.Controller;


import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.espritspring.Entities.Chambre;
import tn.esprit.espritspring.Services.IChambreService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/chambres")
public class ChambreController {
    @Autowired
    IChambreService chambreService ;


    @PostMapping("/ajouterChambre")
    public Chambre addChambre(@RequestBody Chambre chambre) {
        return chambreService.addChambre(chambre);
    }

    @PutMapping("/modifierChambre")
    public Chambre updateChambre(@RequestBody Chambre chambre) {
        return chambreService.updateChambre(chambre);
    }

    @DeleteMapping("/supprimerChambre/{idChambre}")
    public void deleteChambre(@PathVariable Long idChambre) {
        chambreService.deleteChambre(idChambre);
    }


    @GetMapping("/allChambres")
    public List<Chambre> getAllChambres() {
        return chambreService.findChambre();
    }


    @GetMapping("/search-by-bloc/{name}")
    public ResponseEntity<List<Chambre>> findByBloc(@PathVariable String name) {
        List<Chambre> chambres = chambreService.getChambresByBlocName(name);
        return ResponseEntity.ok(chambres);
    }
}
