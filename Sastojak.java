package MiniProjekatAleksandraJahic;

public class Sastojak {
    private boolean alergen;
    private int gramaza;
    private String naziv;
    private int cena;

    public Sastojak(boolean alergen, int gramaza, String naziv, int cena) {
        this.alergen = alergen;
        this.gramaza = gramaza;
        this.naziv = naziv;
        this.cena = cena;
    }

    public boolean isAlergen() {
        return alergen;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public int getCena() {
        return cena;
    }

    public void setCena(int cena) {
        this.cena = cena;
    }
    @Override
    public String toString () {
        return naziv + "; cena: "+ cena+"din, "+gramaza+"g. Alergen:"+alergen;
    }
}
