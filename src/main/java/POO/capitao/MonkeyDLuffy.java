package POO.capitao;

import POO.Ataque;
import POO.Pirata;

public class MonkeyDLuffy extends Capitao implements Ataque {
    @Override
    public void atacar() {
        System.out.println(("Gomo Gomo no"));
    }
}
