package inform.receivers;

import inform.Message;
import inform.Receiver;

public class World implements Receiver {
    public void receive(Message message) {
        System.out.println("об этом узнал мир: " + message.text());
    }
}
