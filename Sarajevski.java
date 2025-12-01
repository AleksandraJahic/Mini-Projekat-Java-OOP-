package MiniProjekatAleksandraJahic;

import java.util.ArrayList;

public class Sarajevski extends Restoran{
    public Sarajevski(ArrayList<Sto> listaStolova, ArrayList<Musterija> listaMusterija) {
        super(listaStolova, listaMusterija);
    }
    public void izbaciMaloletne() {
        for(int i=getListaMusterija().size()-1; i>=0; i--) {
            if(getListaMusterija().get(i).getGodine()<18) {
                izbaciMusteriju(getListaMusterija().get(i));
            }
        }
    }

}
