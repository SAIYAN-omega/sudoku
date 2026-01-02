package bloc;

import cases.Cases;
import cases.CasesService;
import traitementFichier.TraitementFichier;

import java.util.List;

public class BlocService
{

    public static Bloc remplirBloc(int[] regions, List<String> fichier)
    {
        Cases[][] essemble = new Cases[3][3];
        String[] ligne = {};
        for (int i = 0; i < 3; i++)
        {
            ligne = TraitementFichier.lireLigneBloc(fichier,regions,regions[0] + i);
            for (byte j = 0; j < 3; j++)
            {
                if(!ligne[j].isEmpty())
                {
                    essemble[i][j] = CasesService.remplirCases((byte)j,(byte)i,Byte.parseByte(ligne[j]));
                }
                else
                {
                    essemble[i][j] = CasesService.remplirCases((byte)j,(byte)i, (byte) 0);;
                }
            }
        }
        Bloc bloc = new Bloc(regions,essemble);
        return bloc;
    }
}
