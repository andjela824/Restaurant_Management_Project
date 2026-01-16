package Projekat;

import java.util.ArrayList;

public class Restoran {

    ArrayList<Sto> listaStolova;
    ArrayList<Musterija> listaMusterija;

    public Restoran(ArrayList<Sto> listaStolova, ArrayList<Musterija> listaMusterija) {
        this.listaStolova = listaStolova;
        this.listaMusterija = listaMusterija;
    }

    public ArrayList<Musterija> zaStolom(int brStola) {
        ArrayList<Musterija> rezultat = new ArrayList<>();
        for(Musterija m : getListaMusterija()) {
            if(m.getBrojStola()==brStola) {
                rezultat.add(m);
            }
        }
        return rezultat;
    }

    public int ukupnaZarada() {
        int zbir = 0;
        for(Musterija m : getListaMusterija()) {
            zbir+=m.getJelo().profit();
        }
        return zbir;
    }

    public Jelo najskupljeJelo() {
        if(getListaMusterija().isEmpty()) {
            return null;
        }
        Jelo najskuplje = getListaMusterija().get(0).getJelo();
        for(Musterija m : getListaMusterija()) {
            Jelo jelo = m.getJelo();
            if(jelo.getCena() > najskuplje.getCena()) {
                najskuplje=jelo;
            }
        }
        return najskuplje;
    }

    public Jelo najprofitabilnijeJelo() {
        if(getListaMusterija().isEmpty()) {
            return null;
        }
        Jelo najprofitabilnije = getListaMusterija().get(0).getJelo();
        for(Musterija m : getListaMusterija()) {
            Jelo jelo = m.getJelo();
            if(jelo.profit() > najprofitabilnije.profit()) {
                najprofitabilnije=jelo;
            }
        }
        return najprofitabilnije;
    }

    public ArrayList<Jelo> alergeni() {
        ArrayList<Jelo> rezultat = new ArrayList<>();
        for(Musterija m : getListaMusterija()) {
            for(Sastojak s : m.getJelo().getListaSastojaka()) {
                if(s.isAlergen()) {
                    rezultat.add(m.getJelo());
                    break;
                }
            }
        }
        return rezultat;
    }

    public void izbaciMusteriju(Musterija m) {
        for(int i = getListaMusterija().size()-1; i >= 0; i--) {
            if(getListaMusterija().get(i).equals(m)) {
                getListaMusterija().remove(i);
                break;
            }
        }
    }

    public ArrayList<Sto> getListaStolova() {
        return listaStolova;
    }

    public ArrayList<Musterija> getListaMusterija() {
        return listaMusterija;
    }
/*
    @Override
    public String toString() {
        return "Restoran{" +
                "listaStolova=" + listaStolova +
                ", listaMusterija=" + listaMusterija +
                '}';
    }
 */
}
