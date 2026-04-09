package tn.esprit.dto.Controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.dto.DTOs.EquipeDTO;
import tn.esprit.dto.Services.EquipeService;
import java.util.List;

@RestController
@RequestMapping("/api/equipes")
@RequiredArgsConstructor
public class EquipeController {

    private final EquipeService equipeService;

    @GetMapping
    public List<EquipeDTO> getAll() { return equipeService.getAllEquipes(); }

    @GetMapping("/{id}")
    public EquipeDTO getById(@PathVariable Long id) { return equipeService.getEquipeById(id); }

    @PostMapping
    public EquipeDTO create(@RequestBody EquipeDTO dto) { return equipeService.createEquipe(dto); }
}