package person;

import Local.Location;
import exp.Expedition;
import geo.RockSimple;
import trans.Interest;

public class Narrator extends Person {
    private Interest interest;

    public Narrator() {
        this.name = "рассказчика";
    }

    public void examine(RockSimple simple) {

    }

    public void allow(Expedition exp) {

    }

    public void planeRout(Location location) {
        System.out.println(name + " планирует путь на " + location.name());
    }
}
