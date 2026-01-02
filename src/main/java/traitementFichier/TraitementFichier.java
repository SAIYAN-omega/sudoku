package traitementFichier;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class TraitementFichier
{
    private static Path fichier;

    public TraitementFichier(Path fichier) {
        this.fichier = fichier;
    }

    public Path getFichier() {
        return fichier;
    }

    public void setFichier(Path fichier) {
        this.fichier = fichier;
    }

    public static List<String> lireFichier() throws IOException
    {
        List<String> contenuFichier = Files.readAllLines(fichier);
        return contenuFichier;
    }

    public static String[] lireLigneGrille(List<String> contenuFichier,int index)
    {
        String[] lireLigne = {};
        lireLigne = contenuFichier.get(index).split(";",-1);
        return lireLigne;
    }

    public static String[] lireLigneBloc(List<String> contenuFichier, int[] regions, int index)
    {
        int count = 0;
        String[] lireliligne = {};
        String[] ligneBloc = new String[3];
        lireliligne = contenuFichier.get(index).split(";",-1);
        for (int i = regions[2]; i < regions[3]; i++)
        {
            ligneBloc[count] = lireliligne[i];
            count++;
        }
        return ligneBloc;
    }

}
