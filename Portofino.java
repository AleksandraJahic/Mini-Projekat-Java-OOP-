package MiniProjekatAleksandraJahic;

import java.util.ArrayList;

public class Portofino extends Restoran implements Rezervacija{
    public Portofino(ArrayList<Sto> listaStolova, ArrayList<Musterija> listaMusterija) {
        super(listaStolova, listaMusterija);
    }

    @Override
    public void rezervisi(int brojLjudi) throws LosaRezervacija {
        boolean rezervisano = false;
        if (brojLjudi<=0) {
            throw new LosaRezervacija("Najmanje jedna osoba mora da rezervise sto");
        } else {
            for (Sto s: getListaStolova()) {
                if (s.getBrojMesta()==brojLjudi && !s.isRezervisan()) { // Zadatak kaze da broj mesta mora da odgovara broju ljudi koji prave rezervaciju, zato sam stavila ==, ukoliko je dozvoljeno da recimo dvoje ljudi rezervisu sto za cetvoro onda bih stavila >=, ali iz zadatka mi deluje kao da je striktno
                    s.setRezervisan(true);
                    rezervisano=true;
                    System.out.println("Rezervisali ste sto za "+ brojLjudi);
                    break;
                }
            }
            if (!rezervisano) {
                System.out.println("Nema slobodnog stola za " + brojLjudi + " ljudi.");
            }
        }
    }
}
