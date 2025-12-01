package MiniProjekatAleksandraJahic;

public class Sto {
    private int brojMesta;
    private boolean rezervisan;

    public Sto(int brojMesta, boolean rezervisan) throws NegativnaMesta {
        if (brojMesta<=0) {
            throw new NegativnaMesta("Broj mesta mora biti veci od nule");
        }
        this.brojMesta = brojMesta;
        this.rezervisan = false;
    }

    public int getBrojMesta() {
        return brojMesta;
    }

    //Ovo se ne koristi ali sam koristila THROW ovde, tako ga da nisam obrisala
    public void setBrojMesta(int brojMesta) throws NegativnaMesta {
        if(brojMesta<=0) {
            throw new NegativnaMesta("Broj mesta mora biti veci od nule");
        } else {
            this.brojMesta = brojMesta;
        }
    }

    public boolean isRezervisan() {
        return rezervisan;
    }

    public void setRezervisan(boolean rezervisan) {
        this.rezervisan = rezervisan;
    }

    @Override
    public String toString() {
        return "Sto{" +
                "brojMesta=" + brojMesta +
                ", rezervisan=" + rezervisan +
                '}';
    }
}
