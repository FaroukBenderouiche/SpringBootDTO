package tn.esprit.dto.Services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tn.esprit.dto.DTOs.EntrepriseDTO;
import tn.esprit.dto.dtomapper.EntrepriseMapper;
import tn.esprit.dto.entities.Entreprise;
import tn.esprit.dto.repositories.EntrepriseRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EntrepriseService {

    private final EntrepriseRepository entrepriseRepository;
    private final EntrepriseMapper entrepriseMapper;

    public List<EntrepriseDTO> getAllEntreprises() {
        return entrepriseMapper.toDtoList(entrepriseRepository.findAll());
    }

    public EntrepriseDTO getEntrepriseById(Long id) {
        Entreprise e = entrepriseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Entreprise introuvable : " + id));
        return entrepriseMapper.toDto(e);
    }

    public EntrepriseDTO createEntreprise(EntrepriseDTO dto) {
        Entreprise saved = entrepriseRepository.save(entrepriseMapper.toEntity(dto));
        return entrepriseMapper.toDto(saved);
    }
}