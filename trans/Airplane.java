package trans;

import Local.Location;
import inform.Message;

import inform.Receiver;
import inform.Transmitter;

public class Airplane implements Movable, Transmitter {
    private boolean flying = false;

    public void moveTo(Location destination) {
        flying = true;
        System.out.println("самолёт взлетел и оптравился на " + destination.name());
    }

    public void send(Message message, Receiver receiver) {
        System.out.println("самолёт передает сообщение");
        receiver.receive(message);
    }

    public String getName() {
        return "самолёт";
    }
}
