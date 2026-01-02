package main;

import ath.Ath;
import bloc.BlocService;
import cases.CasesService;
import grille.Grille;
import grille.GrilleService;
import traitementFichier.TraitementFichier;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class Main
{
    public static void main(String[] args) throws IOException
    {
        Path cheminsFichier = Paths.get("D:/FichierSudoku.csv");
        TraitementFichier fichier = new TraitementFichier(cheminsFichier);
        List<String> contenuFichier = TraitementFichier.lireFichier();

        Grille grilleSudoku = GrilleService.CréerGrille(contenuFichier);
        Ath.afficherGrille(grilleSudoku);
    }
}
