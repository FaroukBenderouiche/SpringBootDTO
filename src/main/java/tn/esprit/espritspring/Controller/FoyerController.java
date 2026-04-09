package tn.esprit.espritspring.Controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.espritspring.Entities.Foyer;
import tn.esprit.espritspring.Services.FoyerService;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/Foyer")
public class FoyerController {

    @Autowired
    FoyerService foyerService;

    @PostMapping("/ajouterFoyer")
    public Foyer ajouterFoyer(@RequestBody Foyer foyer) {

        return foyerService.addFoyer(foyer); }

    @PutMapping("/modifierFoyer")
    public Foyer updateFoyer(@RequestBody Foyer foyer) {
        return foyerService.updateFoyer(foyer);
    }

    @DeleteMapping("/supprimerFoyer/{idFoyer}")
    public void deleteFoyer(@PathVariable Long idFoyer) {
        foyerService.deleteFoyer(idFoyer);
    }


    @GetMapping("/allFoyer")
    public List<Foyer> getAllFoyer() {
        return foyerService.findFoyer();
    }
}
