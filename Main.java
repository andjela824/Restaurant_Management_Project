package Projekat;

import java.util.ArrayList;

public class Main {

    static void main(String[] args) {

        ArrayList<Sto> listaStolova = new ArrayList<>();
        Sto sto1 = new Sto(5);
        Sto sto2 = new Sto(3);
        listaStolova.add(sto1);
        listaStolova.add(sto2);

        ArrayList<Sastojak> sastojciKolac = new ArrayList<>();
        try {
            sastojciKolac.add(new Sastojak(false, 100, "Brasno", 80));
            sastojciKolac.add(new Sastojak(true, 50, "Jaja", 20));
            sastojciKolac.add(new Sastojak(true, 25, "Orasi", 70));
        } catch (NegativnaGramaza | NegativnaCena e) {
            e.printStackTrace();
        }

        Jelo kolac = new Jelo("Kolac sa orasima", 500, sastojciKolac);

        ArrayList<Sastojak> sastojciPica = new ArrayList<>();
        try {
            sastojciPica.add(new Sastojak(false, 300, "Brasno", 80));
            sastojciPica.add(new Sastojak(false, 100, "Sir", 60));
            sastojciPica.add(new Sastojak(false, 50, "Sos", 100));
        } catch (NegativnaGramaza | NegativnaCena e) {
            e.printStackTrace();
        }

        Jelo pica = new Jelo("Pica", 1000, sastojciPica);

        ArrayList<Musterija> listaMusterija = new ArrayList<>();
        Musterija m1 = new Musterija("Andjela", 1, kolac, 25);
        Musterija m2 = new Musterija("Jovan", 1, pica, 27);
        listaMusterija.add(m1);
        listaMusterija.add(m2);

        Portofino restoran = new Portofino(listaStolova, listaMusterija);

        System.out.println("Najskuplje jelo: " + restoran.najskupljeJelo());
        System.out.println("Najprofitabilnije jelo: " + restoran.najprofitabilnijeJelo());
        System.out.println("Jela sa alergenima: " + restoran.alergeni());
        System.out.println("Ukupna zarada: " + restoran.ukupnaZarada());

        restoran.izbaciMusteriju(m2);
        System.out.println("Lista musterija: " + restoran.getListaMusterija());

        restoran.rezervisi(2);

    }
}
