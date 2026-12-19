package inform.receivers;

import inform.Message;
import inform.Receiver;
import inform.Transmitter;

public class Ship implements Transmitter, Receiver {
    public void receive(Message message) {
        System.out.println("корабль принял сообщение: " + message.text());
        send(message, new World());
    }

    public void send(Message message, Receiver receiver) {
        System.out.println("корабль передал сообщение ");
        receiver.receive(message);
    }
}
