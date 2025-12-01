package MiniProjekatAleksandraJahic;

import java.util.ArrayList;

public class Jelo {
    private String naziv;
    private int cena;
    private ArrayList<Sastojak> sastojci;

    public Jelo(String naziv, int cena, ArrayList<Sastojak> sastojci) {
        this.naziv = naziv;
        this.cena = cena;
        if (sastojci == null) {
            this.sastojci = new ArrayList<>();
        } else {
            this.sastojci = sastojci;
        }
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String noviNaziv) {
        this.naziv = noviNaziv;
    }

    public int getCena() {
        return cena;
    }

    public void setCena(int novaCena) {
        this.cena = novaCena;
    }

    public ArrayList<Sastojak> getSastojci() {
        return sastojci;
    }

    public int izracunajProfit() {
        int sum =0;
        for (Sastojak s:sastojci) {
            sum+=s.getCena();
        }
        return getCena()-sum;
    }
    public void profit() {
        int profit = izracunajProfit();
        if (profit>=0) {
            System.out.println("Prodavac je zaradio "+profit+"din. od jela "+getNaziv());
        } else {
            System.out.println("Prodavac je u gubitku");
        }

    }

    @Override
    public String toString() {
        return naziv+", "+cena+" din."+ ". Sastojci: "+sastojci;
    }
}
