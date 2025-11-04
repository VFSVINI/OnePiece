package POO.navios;

import POO.Pirata;
import POO.arqueologos.Robin;
import POO.capitao.MonkeyDLuffy;
import POO.espadachins.RoronoaZoro;
import POO.medicos.Chopper;
import POO.navegadores.Nami;

import java.util.ArrayList;

public class GoingMerry extends Navio {
    private ArrayList<Pirata> piratas;

    public GoingMerry(){
        piratas = new ArrayList<>();
    }

    public void adicionar(Pirata p){
        piratas.add(p);

    }
}
