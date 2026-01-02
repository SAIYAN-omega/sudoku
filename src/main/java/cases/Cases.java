package cases;

public class Cases
{
    byte X;
    byte Y;
    byte valeur;

    public Cases(byte x, byte y, byte valeur) {
        X = x;
        Y = y;
        this.valeur = valeur;
    }

    public byte getY() {
        return Y;
    }

    public void setY(byte y) {
        Y = y;
    }

    public byte getX() {
        return X;
    }

    public void setX(byte x) {
        X = x;
    }

    public byte getValeur() {
        return valeur;
    }

    public void setValeur(byte valeur) {
        this.valeur = valeur;
    }
}
