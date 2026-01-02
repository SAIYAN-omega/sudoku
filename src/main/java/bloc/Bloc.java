package bloc;

import cases.Cases;

public class Bloc
{
    private int[] regions = {};
    private Cases[][] enssemble = new Cases[3][3];

    public Bloc(int[] regions, Cases[][] enssemble) {
        this.regions = regions;
        this.enssemble = enssemble;
    }

    public int[] getRegions() {
        return regions;
    }

    public void setRegions(int[] regions) {
        this.regions = regions;
    }

    public Cases[][] getEnssemble() {
        return enssemble;
    }

    public void setEnssemble(Cases[][] enssemble) {
        this.enssemble = enssemble;
    }
}
