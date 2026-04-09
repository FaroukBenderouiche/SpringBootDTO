package tn.esprit.dto.dtomapper;

import org.mapstruct.*;
import tn.esprit.dto.DTOs.EquipeDTO;
import tn.esprit.dto.entities.Equipe;
import java.util.List;

@Mapper(componentModel = "spring")
public interface EquipeMapper {

    //@Mapping(target = "id", ignore = true)
    Equipe toEntity(EquipeDTO dto);

    EquipeDTO toDto(Equipe equipe);

    List<EquipeDTO> toDtoList(List<Equipe> equipes);
}
