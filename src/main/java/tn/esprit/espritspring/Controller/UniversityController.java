package tn.esprit.espritspring.Controller;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.espritspring.Entities.University;
import tn.esprit.espritspring.Services.UniversiteService;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/University")
public class UniversityController {

    @Autowired
    UniversiteService universiteService;

    @PostMapping("/ajouterUniversity")
    public University ajouterUniversity(@RequestBody University university) {
        return universiteService.addUniversite(university);
    }

    @PutMapping("/modifierUniversity")
    public University updateUniversity(@RequestBody University university) {
        return universiteService.updateUniversite(university);
    }

    @DeleteMapping("/supprimerUniversity/{idUniversity}")
    public void deleteUniversity(@PathVariable Long idUniversity) {
        universiteService.deleteUniversite(idUniversity);
    }


    @GetMapping("/allUniversity")
    public List<University> getAllUniversity() {
        return universiteService.findUniversite() ;
    }
}
