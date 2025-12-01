package MiniProjekatAleksandraJahic;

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

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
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

    public void setGodine(int godine) {
        this.godine = godine;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Musterija musterija = (Musterija) o;
        return brojStola == musterija.brojStola && Objects.equals(ime, musterija.ime) && Objects.equals(jelo, musterija.jelo) &&  godine == musterija.godine;
    }

    @Override
    public int hashCode() {
        return Objects.hash(ime, brojStola, jelo, godine);
    }

    public String toString() {
        return "Musterija "+ime+"("+ godine+ "god), za stolom broj "+brojStola+" je porucio/la "+jelo.getNaziv();
    }
}
