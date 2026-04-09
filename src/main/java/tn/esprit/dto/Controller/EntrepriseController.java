package tn.esprit.dto.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.dto.DTOs.EntrepriseDTO;
import tn.esprit.dto.Services.EntrepriseService;
import java.util.List;

@RestController
@RequestMapping("/api/entreprises")
@RequiredArgsConstructor
public class EntrepriseController {

    private final EntrepriseService entrepriseService;

    @GetMapping
    public List<EntrepriseDTO> getAll() { return entrepriseService.getAllEntreprises(); }

    @GetMapping("/{id}")
    public EntrepriseDTO getById(@PathVariable Long id) { return entrepriseService.getEntrepriseById(id); }

    @PostMapping
    public EntrepriseDTO create(@RequestBody EntrepriseDTO dto) { return entrepriseService.createEntreprise(dto); }
}