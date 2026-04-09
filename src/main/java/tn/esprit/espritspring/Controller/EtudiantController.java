package tn.esprit.espritspring.Controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.espritspring.Entities.Bloc;
import tn.esprit.espritspring.Entities.Etudiant;
import tn.esprit.espritspring.Services.BlocService;
import tn.esprit.espritspring.Services.EtudiantService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/Etudiant")
public class EtudiantController {

    @Autowired
    EtudiantService etudiantService;

    @PostMapping("/ajouterEtudiant")
    public Etudiant ajouterEtudiant(@RequestBody Etudiant etudiant) { return etudiantService.addEtudiant(etudiant); }

    @PutMapping("/modifierEtudiant")
    public Etudiant updateEtudiant(@RequestBody Etudiant etudiant) {
        return etudiantService.updateEtudiant(etudiant);
    }

    @DeleteMapping("/supprimerEtudiant/{idEtudiant}")
    public void deleteEtudiant(@PathVariable Long idEtudiant) {
        etudiantService.deleteEtudiant(idEtudiant);
    }


    @GetMapping("/allEtudiant")
    public List<Etudiant> getAllEtudiant() {
        return etudiantService.findEtudiant();
    }
}
