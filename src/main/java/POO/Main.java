package POO;

import POO.arqueologos.Robin;
import POO.capitao.MonkeyDLuffy;
import POO.espadachins.RoronoaZoro;
import POO.medicos.Chopper;
import POO.navegadores.Nami;
import POO.navios.GoingMerry;

public class Main {
    public static void main(String[] args) {

        MonkeyDLuffy monkey = new MonkeyDLuffy();
        RoronoaZoro zoro = new RoronoaZoro();
        Chopper chopper = new Chopper();
        Nami nami = new Nami();
        Robin robin = new Robin();
        GoingMerry goingMerry = new GoingMerry();
        goingMerry.adicionar(monkey);
        goingMerry.adicionar(nami);
        goingMerry.adicionar(zoro);
        goingMerry.adicionar(chopper);

        }
    }
