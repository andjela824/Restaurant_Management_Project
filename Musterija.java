package Projekat;

import java.util.Objects;

public class Musterija {

    private String ime;
    private int brojStola;
    private Jelo jelo;
    private int godine;

    public Musterija(String ime, int brojStola, Jelo jelo, int godine) {
        this.ime = ime;
        this.brojStola = brojStola;
        this.jelo = jelo;
        this.godine = godine;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Musterija musterija = (Musterija) o;
        return brojStola == musterija.brojStola && godine == musterija.godine && Objects.equals(ime, musterija.ime) && Objects.equals(jelo, musterija.jelo);
    }

    public String getIme() {
        return ime;
    }

    public int getBrojStola() {
        return brojStola;
    }

    public Jelo getJelo() {
        return jelo;
    }

    public int getGodine() {
        return godine;
    }

    @Override
    public String toString() {
        return ime + " - sto broj: " + brojStola + ", jelo: " + jelo;
    }
}
