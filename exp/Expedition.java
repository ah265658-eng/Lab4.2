package exp;

import person.Person;
import trans.Movable;

public class Expedition {
    String name = "";
    private  ExpeditionStatus status;

    public void addMember(Person person) {
        System.out.println(person.getName() + " примет участие в  экспедиции " + name);

    }

    public void addTransport(Movable ... movable) {
        for (Movable i : movable) {
            System.out.println(i.getName() + " необходим в экспедиции " + name);
        }

    }

    public void setName(String name) {
        this.name = name;
    }

    public void start() {
        System.out.println(" --------------------- Экспедиция " + name + " началась");
        status = ExpeditionStatus.STARTED;
    }

    public void finished() {
        System.out.println(" --------------------- Экспедиция " + name + " закончилась");
        status = ExpeditionStatus.LANDED;
    }
}
