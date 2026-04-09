package tn.esprit.espritspring.Services;

import org.hibernate.sql.exec.spi.CacheableJdbcOperation;
import tn.esprit.espritspring.Entities.Chambre;

import java.util.List;

public interface IChambreService {


    Chambre addChambre(Chambre chambre);
    Chambre updateChambre(Chambre chambre);
    void deleteChambre(Long idChambre);
    List<Chambre> findChambre();
    List<Chambre>getChambresByBlocName (String blocName);
}
