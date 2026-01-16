package Projekat;

public class Sto {

    private int brojMesta;
    private boolean rezervisan;

    public Sto(int brojMesta) {
        this.brojMesta = brojMesta;
        this.rezervisan = false;
    }

    public int getBrojMesta() {
        return brojMesta;
    }

    public boolean isRezervisan() {
        return rezervisan;
    }
    public void setRezervisan(boolean rezervisan) {
        this.rezervisan = rezervisan;
    }
/*
    @Override
    public String toString() {
        return "Sto{" +
                "brojMesta=" + brojMesta +
                ", rezervisan=" + rezervisan +
                '}';
    }*/
}
