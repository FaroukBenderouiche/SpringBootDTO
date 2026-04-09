package tn.esprit.espritspring.Services;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.espritspring.Entities.Bloc;
import tn.esprit.espritspring.Repositories.BlocRepository;

import java.util.List;

@Service
public class BlocService implements IBlocService{

    @Autowired
    BlocRepository blocRepository;


    @Override
    public Bloc addBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public Bloc updateBloc(Bloc bloc) {
        return blocRepository.save(bloc);
    }

    @Override
    public void deleteBloc(Long idBloc) {
        blocRepository.deleteById(idBloc);

    }

    @Override
    public List<Bloc> findBloc() {
        return blocRepository.findAll();
    }
}

