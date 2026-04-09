package tn.esprit.espritspring.Services;



import tn.esprit.espritspring.Entities.Bloc;
import java.util.List;

public interface IBlocService {


    Bloc addBloc (Bloc bloc);

    Bloc updateBloc (Bloc bloc);

    void deleteBloc (Long idBloc);

    List<Bloc> findBloc ();
}
