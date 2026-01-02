package grille;

import bloc.Bloc;
import bloc.BlocService;
import regions.Regions;

import java.util.List;

public class GrilleService
{
    public static Grille CréerGrille(List<String> fichier)
    {
        int count = 0;
        Bloc[][] grille = new Bloc[3][3];
        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                grille[i][j] = BlocService.remplirBloc(Regions.REGIONS[count], fichier);
                count++;
            }
        }
        count = 0;
        Grille grilleSudoku = new Grille(grille);
        return grilleSudoku;
    }
}



