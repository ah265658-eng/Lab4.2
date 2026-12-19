package inform;

import inform.Receiver;

public interface Transmitter {
    void send(Message message, Receiver receiver);
}
