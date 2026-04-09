package tn.esprit.dto.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.dto.DTOs.EquipeDTO;
import tn.esprit.dto.dtomapper.EquipeMapper;
import tn.esprit.dto.entities.Equipe;
import tn.esprit.dto.repositories.EquipeRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EquipeService {

    private final EquipeRepository equipeRepository;
    private final EquipeMapper equipeMapper;

    public List<EquipeDTO> getAllEquipes() {
        return equipeMapper.toDtoList(equipeRepository.findAll());
    }

    public EquipeDTO getEquipeById(Long id) {
        Equipe equipe = equipeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Équipe introuvable : " + id));
        return equipeMapper.toDto(equipe);
    }

    public EquipeDTO createEquipe(EquipeDTO dto) {
        Equipe saved = equipeRepository.save(equipeMapper.toEntity(dto));
        return equipeMapper.toDto(saved);
    }
}