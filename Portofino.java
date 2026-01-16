package Projekat;

import java.util.ArrayList;

public class Portofino extends Restoran implements Rezervacija {

    public Portofino(ArrayList<Sto> listaStolova, ArrayList<Musterija> listaMusterija) {
        super(listaStolova, listaMusterija);
    }

    @Override
    public void rezervisi(int brojLjudi) {
        for(Sto s : getListaStolova()) {
            if(!s.isRezervisan() && s.getBrojMesta() >= brojLjudi) {
                s.setRezervisan(true);
                System.out.println("Sto je rezervisan.");
                return;
            }
        }
        System.out.println("Nema slobodnog stola.");
    }
}
