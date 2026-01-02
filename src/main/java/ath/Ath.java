package ath;

import cases.Cases;
import grille.Grille;

public class Ath
{
    public static void afficherGrille(Grille grille)
    {
        System.out.println("+---+---+---+---+---+---+---+---+---+");
        for (int i = 0; i < 3; i++)
        {
            afficherligne(grille,i);
            System.out.println("+---+---+---+---+---+---+---+---+---+");
        }
    }

    public static void afficherligne(Grille grille,int index)
    {
        int count = 0;
        for (int i = 0; i < 3; i++)
        {
            for (int k = 0; k < 3; k++)
            {
                for (int j = 0; j < 3; j++)
                {
                    System.out.print("| " + grille.getGrille()[index][k].getEnssemble()[i][j].getValeur() + " ");
                }
            }
            System.out.println();
            count = 0;
        }
    }
}