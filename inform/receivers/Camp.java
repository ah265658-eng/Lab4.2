package inform.receivers;

import inform.Message;
import inform.Receiver;

public class Camp implements Receiver {
    public void receive(Message message) {
        System.out.println("лагерь принял сообщение: " + message.text());
    }
}
