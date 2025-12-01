package MiniProjekatAleksandraJahic;

import java.util.ArrayList;

public class Restoran {
    private ArrayList<Sto> listaStolova;
    private ArrayList<Musterija> listaMusterija;

    public Restoran(ArrayList<Sto> listaStolova, ArrayList<Musterija> listaMusterija) {
        this.listaStolova = listaStolova;
        this.listaMusterija = listaMusterija;
    }

    public ArrayList<Sto> getListaStolova() {
        return listaStolova;

    }

    public ArrayList<Musterija> getListaMusterija() {
        return listaMusterija;
    }

    public void setListaMusterija(ArrayList<Musterija> listaMusterija) {
        this.listaMusterija = listaMusterija;
    }

    public ArrayList<String> zaStolom(int brStola) { //Ako je samo ime onda string, ako je objekat onda Musterija, ja sam zelela ovde da vrati samo imena posto nije definisano
        ArrayList<String> lista = new ArrayList<>();
        for(Musterija m:getListaMusterija()) {
            if(m.getBrojStola()==brStola) {
                lista.add(m.getIme());
            }
        } return lista;
    }
    public int ukupnaZarada() {
        int zarada=0;
        for (Musterija m:listaMusterija) {
            zarada+=m.getJelo().getCena();
        } return zarada;
    }
    public Jelo najskupljeJelo() {
        if (listaMusterija.isEmpty()) {
            System.out.println("Nema poručenih jela.");
            return null;
        }
        Jelo skupo = listaMusterija.get(0).getJelo();
            for (Musterija m : listaMusterija) {
                if (m.getJelo().getCena() > skupo.getCena()) {
                    skupo = m.getJelo();
                }
            }
         return skupo;
    }

    public Jelo najprofitabilnijeJelo() {
        if (listaMusterija.isEmpty()) {
            System.out.println("Nema najprofitabilnijeg jela jer nista nije poruceno");
            return null;
        }
        int najveciProfit = listaMusterija.get(0).getJelo().izracunajProfit();
        Jelo najprofitabilnije = listaMusterija.get(0).getJelo();

            for (int i=1; i<listaMusterija.size(); i++) {
                if (listaMusterija.get(i).getJelo().izracunajProfit() > najveciProfit) {
                    najveciProfit =listaMusterija.get(i).getJelo().izracunajProfit();
                    najprofitabilnije = listaMusterija.get(i).getJelo();
                }
            }
            System.out.println("***Najprofitabilnije jelo je "+najprofitabilnije+", donosi profit od "+ najveciProfit+"din***");
        return najprofitabilnije;
    }

   public ArrayList<Jelo> alergeni() {
        ArrayList<Jelo> jelasaAlergenima = new ArrayList<>();
        for (Musterija m:listaMusterija) {
            Jelo jelo = m.getJelo();
            for (Sastojak s:jelo.getSastojci()) {
                if (s.isAlergen()) {
                    if(!jelasaAlergenima.contains(jelo)) {
                        jelasaAlergenima.add(jelo);
                    }
                    break;
                }
            }
        } if (jelasaAlergenima.isEmpty()) {
           System.out.println("Nema jela sa alergenima");
       } else {
           System.out.println("Jela sa alergenima: "+ jelasaAlergenima);
       }
        return jelasaAlergenima;
   }
   public void izbaciMusteriju(Musterija m) {
        ArrayList<Musterija> lista = getListaMusterija();
        for (int i=lista.size()-1; i>=0; i--) {
            if (m.equals(lista.get(i))) {
                getListaMusterija().remove(i);
                setListaMusterija(lista);
            }
        }
       System.out.println(m.getIme()+ " je izbacen/a");
    }
    @Override
    public String toString() {
        return listaMusterija+", " +listaStolova;
    }

}
