package tn.esprit.espritspring.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.espritspring.Entities.Chambre;
import tn.esprit.espritspring.Repositories.ChambreRepository;

import java.util.List;

@Service
public class ChambreService implements IChambreService {
    @Autowired
    ChambreRepository chambreRepository;

    @Override
    public Chambre addChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public Chambre updateChambre(Chambre chambre) {
        return chambreRepository.save(chambre);
    }

    @Override
    public void deleteChambre(Long idChambre) {
        chambreRepository.deleteById(idChambre);
    }

    @Override
    public List<Chambre> findChambre() {
        return  chambreRepository.findAll();
    }

    public List<Chambre>getChambresByBlocName(String nom){
        return chambreRepository.findByBlocNomBloc(nom);
    }


}
