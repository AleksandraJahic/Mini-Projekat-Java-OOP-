package MiniProjekatAleksandraJahic;

import java.util.ArrayList;

public class Main {
    public static void main (String[] args) throws LosaRezervacija, NegativnaMesta {

        //SASTOJCI

        Sastojak sas1 = new Sastojak(false, 400, "Pilece meso", 300 );
        Sastojak sas2 = new Sastojak(true, 100, "Sok od ananasa", 100 );
        Sastojak sas3 = new Sastojak(true, 80, "Kikiriki", 50 );
        Sastojak sas4 = new Sastojak(false, 400, "Testenina", 100 );
        Sastojak sas5 = new Sastojak(true, 80, "Gorgonzola", 150 );
        Sastojak sas6 = new Sastojak(false, 50, "Parmezan ", 50 );
        Sastojak sas7 = new Sastojak(false, 100, "Mocarela ", 100 );
        Sastojak sas8 = new Sastojak(false, 120, "Kackavalj ", 120 );

        ArrayList<Sastojak> listaSastojaka1 = new ArrayList<>();
        listaSastojaka1.add(sas1);
        listaSastojaka1.add(sas2);

        ArrayList<Sastojak> listaSastojaka2 = new ArrayList<>();
        listaSastojaka2.add(sas1);
        listaSastojaka2.add(sas3);

        ArrayList<Sastojak> listaSastojaka3 = new ArrayList<>();
        listaSastojaka3.add(sas4);
        listaSastojaka3.add(sas5);
        listaSastojaka3.add(sas6);
        listaSastojaka3.add(sas7);
        listaSastojaka3.add(sas8);

        //JELO

        Jelo jelo1 = new Jelo ("Pasta Quattro Formaggi", 700, listaSastojaka3);
        Jelo jelo2 = new Jelo ("Piletina u slatko-kiselom sosu", 800, listaSastojaka1);
        Jelo jelo3 = new Jelo ("Piletina sa kikirikijem", 600, listaSastojaka2);

        jelo2.profit();
        System.out.println(jelo1);
        //MUSTERIJA
        Musterija m1 = new Musterija("Jovan", 1, jelo3, 30);
        Musterija m2 = new Musterija ("Alex", 1, jelo2, 35);
        Musterija m3 = new Musterija ("Ana", 2, jelo1, 17);
        Musterija m4 = new Musterija ("Petar", 2, jelo1, 18);

        ArrayList<Musterija> listaMusterija = new ArrayList<>();
        listaMusterija.add(m1);
        listaMusterija.add(m2);
        listaMusterija.add(m3);
        listaMusterija.add(m4);

        System.out.println(listaMusterija); //Spisak svih musterija pre metoda

        //STOLOVI
        Sto s1 = new Sto(4,true);
        Sto s2 = new Sto(2,true);
        Sto s3 = new Sto(4,false);
        Sto s4 = new Sto(6,false);

        //PRVI TRY-CATCH: proverava Exception NegativnaMesta
       try {
            Sto s5 = new Sto(0,false);
        } catch (Exception e){
            e.printStackTrace();
        }

        ArrayList<Sto> listaStolova = new ArrayList<>();
        listaStolova.add(s1);
        listaStolova.add(s2);
        listaStolova.add(s3);
        listaStolova.add(s4);

       // RESTORAN
        Restoran r = new Restoran(listaStolova, listaMusterija);

        System.out.println("Musterije za ovim stolom: "+ r.zaStolom(1));
        System.out.println(r.ukupnaZarada());
        System.out.println(r.najskupljeJelo());
        r.izbaciMusteriju(m4);
        System.out.println(r.getListaMusterija());
        r.najprofitabilnijeJelo();
        Sarajevski sarajevski = new Sarajevski(listaStolova, listaMusterija);
        System.out.println(listaMusterija);
        sarajevski.izbaciMaloletne();
        Portofino portofino = new Portofino(listaStolova, listaMusterija);
        System.out.println(listaStolova);
        portofino.rezervisi(2);
        portofino.rezervisi(4);
        portofino.rezervisi(6);
        try {
            portofino.rezervisi(-7);
        } catch (Exception e) {
           e.printStackTrace();
        }
        portofino.rezervisi(8);
        System.out.println(r.alergeni());



    }
}
