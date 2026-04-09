package tn.esprit.espritspring.Services;

import tn.esprit.espritspring.Entities.University;

import java.util.List;

public interface IUniversiteService {

    University addUniversite (University universite);

    University updateUniversite (University universite);

    void deleteUniversite (Long idUniversite);

    List<University> findUniversite ();
}
