package trans;
import Local.Location;
import trans.Movable;

public class Sladge implements Movable {
    private Dog dog1 = new Dog(), dog2 = new Dog();

    public void moveTo(Location destination) {

    }

    public void crash(String reason) {
        System.out.println(reason);
        dog1.die();
        dog2.die();
    }

    public String getName() {
        return "сани";
    }
}
