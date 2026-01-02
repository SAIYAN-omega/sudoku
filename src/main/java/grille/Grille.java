package grille;

import bloc.Bloc;

public class Grille
{
    private Bloc[][] grille = new Bloc[3][3];

    public Grille(Bloc[][] grille) {
        this.grille = grille;
    }

    public Bloc[][] getGrille() {
        return grille;
    }

    public void setGrille(Bloc[][] grille) {
        this.grille = grille;
    }
}
