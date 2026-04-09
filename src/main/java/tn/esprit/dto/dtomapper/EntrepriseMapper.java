package tn.esprit.dto.dtomapper;

import org.mapstruct.*;
import tn.esprit.dto.DTOs.EntrepriseDTO;
import tn.esprit.dto.entities.Entreprise;
import java.util.List;

@Mapper(componentModel = "spring")
public interface EntrepriseMapper {

    //@Mapping(target = "id", ignore = true)
    Entreprise toEntity(EntrepriseDTO dto);

    EntrepriseDTO toDto(Entreprise entreprise);

    List<EntrepriseDTO> toDtoList(List<Entreprise> entreprises);
}
