import Local.Location;
import geo.Dril;
import inform.Message;
import inform.receivers.Camp;
import inform.receivers.Ship;
import trans.*;
import exp.*;
import person.*;


public class Main {
    public static void main(String[] args) {
        Lake lake = new Lake();
        Narrator narrator = new Narrator();
        Dril d = new Dril();
        Location base = new Location("базу", 0);
        Camp camp = new Camp();
        Ship ship = new Ship();

        // первая вылазка
        Location firtsWalkPlace = new Location("северо запад", 23);

        Expedition walk1 = new Expedition();
        Scientist pebody = new Scientist("Пебоди");
        Sladge walk1S = new Sladge();

        walk1.setName("по поиску образцов");
        walk1.addMember(lake);
        walk1.addMember(pebody);

        walk1.start();
        lake.moveTo(firtsWalkPlace);
        pebody.moveTo(firtsWalkPlace);

        d.bore(new Location("северо запад", 23));
        lake.dril(d);
        lake.moveTo(base);
        pebody.moveTo(base);
        walk1S.crash("Сани столкнулись с камнями");

        walk1.finished();

        // ------

        lake.persuede(narrator, "необходимости провести еще одну экспедицию по поиску образцов");

        // вторая экспедиция
        Location secondWalkPlace = new Location("дальний северо запад", 46);
        Airplane a1 = new Airplane(), a2 = new Airplane(), a3 = new Airplane(), a4 = new Airplane();
        Expedition walk2 = new Expedition();
        walk2.addTransport(a1, a2, a3, a4);
        Location east = new Location("восток", 50);
        narrator.planeRout(east);

        walk2.setName("по поиску образцов дальше на северо запад");
        walk2.addMember(lake);

        //   экспедиция

        walk2.start();
        a1.moveTo(secondWalkPlace);
        a2.moveTo(secondWalkPlace);
        a3.moveTo(secondWalkPlace);
        a4.moveTo(secondWalkPlace);
        lake.moveTo(secondWalkPlace);

        lake.report(a1, new Message("приземлились в трехстах милях от базы и тотчас приступают к бурению", "6  утра 22 января"), camp, ship);
        lake.dril(d);
    }
}