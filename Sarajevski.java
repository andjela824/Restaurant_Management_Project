package Projekat;

import java.util.ArrayList;

public class Sarajevski extends Restoran {

    public Sarajevski(ArrayList<Sto> listaStolova, ArrayList<Musterija> listaMusterija) {
        super(listaStolova, listaMusterija);
    }

    @Override
    public void izbaciMusteriju(Musterija m) {
        for(int i = getListaMusterija().size() - 1; i >= 0; i--) {
            if(getListaMusterija().get(i).getGodine() < 18) {
                getListaMusterija().remove(i);
            }
        }
    }


}
