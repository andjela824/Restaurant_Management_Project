package Projekat;

import java.util.ArrayList;

public class Jelo {

    private String naziv;
    private int cena;
    private ArrayList<Sastojak> listaSastojaka;

    public Jelo(String naziv, int cena, ArrayList<Sastojak> listaSastojaka) {
        this.naziv = naziv;
        this.cena = cena;
        this.listaSastojaka=listaSastojaka;
    }

    public int profit() {
        int zbir=0;
        for(Sastojak s : getListaSastojaka()) {
            zbir+=s.getCena();
        }
        return getCena()- zbir;
    }

    public String getNaziv() {
        return naziv;
    }

    public int getCena() {
        return cena;
    }

    public ArrayList<Sastojak> getListaSastojaka() {
        return listaSastojaka;
    }

    @Override
    public String toString() {
        return naziv + " - cena: " + cena + " RSD";
    }
}
