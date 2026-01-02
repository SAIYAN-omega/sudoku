package cases;

public class CasesService
{
    public static Cases remplirCases(byte X,byte Y,byte valeur)
    {
        Cases cases = new Cases(X,Y,valeur);
        return cases;
    }
}
