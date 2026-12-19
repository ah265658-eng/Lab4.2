package person;

import Local.Location;
import trans.Movable;

abstract public class Person implements Movable {
    protected String name = "участник";
    private Location location;

    Person() {}

    Person(String name) { this.name= name; }

    public void moveTo(Location location) {
        System.out.println(name + " отправился на " + location.name());
    }

    public String getName() {
        return name;
    }
}
