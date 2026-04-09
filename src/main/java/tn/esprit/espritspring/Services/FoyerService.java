package tn.esprit.espritspring.Services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.espritspring.Entities.Foyer;
import tn.esprit.espritspring.Repositories.FoyerRepository;

import java.util.List;

@Service
public class FoyerService implements IFoyerService{

    @Autowired
    FoyerRepository foyerRepository;

    @Override
    public Foyer addFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public Foyer updateFoyer(Foyer foyer) {
        return foyerRepository.save(foyer);
    }

    @Override
    public void deleteFoyer(Long idFoyer) {
        foyerRepository.deleteById(idFoyer);

    }

    @Override
    public List<Foyer> findFoyer() {
        return foyerRepository.findAll();
    }
}
