package Projekat;

public class Sastojak {
    private boolean alergen;
    private int gramaza;
    private String naziv;
    private int cena;

    public Sastojak(boolean alergen, int gramaza, String naziv, int cena) throws NegativnaGramaza, NegativnaCena {
        if(gramaza <= 0) {
            throw new NegativnaGramaza("Gramaza ne moze biti negativna.");
        }
        if(cena < 0) {
            throw new NegativnaCena("Cena ne moze biti negativna.");
        }
        this.alergen = alergen;
        this.gramaza = gramaza;
        this.naziv = naziv;
        this.cena = cena;
    }

    /*
    public int getGramaza() {
        return gramaza;
    }
     */

    public String getNaziv() {
        return naziv;
    }

    public boolean isAlergen() {
        return alergen;
    }

    public int getCena() {
        return cena;
    }

    @Override
    public String toString() {
        return naziv + (alergen ? " [Alergen]" : "");
    }
}
