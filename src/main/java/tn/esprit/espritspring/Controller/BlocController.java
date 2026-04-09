package tn.esprit.espritspring.Controller;


import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tn.esprit.espritspring.Entities.Bloc;
import tn.esprit.espritspring.Entities.Chambre;
import tn.esprit.espritspring.Services.BlocService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/bloc")
public class BlocController {

    @Autowired
    BlocService blocService;

    @PostMapping("/ajouterBloc")
    public Bloc ajouterBloc(@RequestBody Bloc bloc) { return blocService.addBloc(bloc); }

    @PutMapping("/modifierBloc")
    public Bloc updateBloc(@RequestBody Bloc bloc) {
        return blocService.updateBloc(bloc);
    }

    @DeleteMapping("/supprimerBloc/{idBloc}")
    public void deleteBloc(@PathVariable Long idBloc) {
        blocService.deleteBloc(idBloc);
    }


    @GetMapping("/allblocs")
    public List<Bloc> getAllBloc() {
        return blocService.findBloc();
    }
}
