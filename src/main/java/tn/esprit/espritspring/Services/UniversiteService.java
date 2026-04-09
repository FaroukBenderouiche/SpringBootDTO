package tn.esprit.espritspring.Services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.espritspring.Entities.University;
import tn.esprit.espritspring.Repositories.UniversityRepository;

import java.util.List;

@Service
public class UniversiteService implements IUniversiteService{

    @Autowired
    UniversityRepository universityRepository;

    @Override
    public University addUniversite(University universite) {
        return universityRepository.save(universite);
    }

    @Override
    public University updateUniversite(University universite) {
        return universityRepository.save(universite);
    }

    @Override
    public void deleteUniversite(Long idUniversite) {
        universityRepository.deleteById(idUniversite);

    }

    @Override
    public List<University> findUniversite() {
        return universityRepository.findAll();
    }
}
