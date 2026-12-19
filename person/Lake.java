package person;

import geo.Dril;
import geo.RockType;
import inform.Message;
import inform.Receiver;
import inform.Transmitter;

public class Lake extends Scientist {
    private  boolean exited;

    public Lake() {
        name = "Лейк";
    }

    public void persuede(Person person, String text) {
        System.out.println("Лейк убедил " + person.name + " в " + text);
    }

    public void dril(Dril drill) {
        if (drill.blast().type == RockType.ARCHEAN_STATE) {
            System.out.println("Лейк нашел архейские сланцы");
        }
    }

    public void report(Transmitter trans, Message message, Receiver ...receivers) {
        System.out.println("Лейк передает сообщения");

        for (Receiver i : receivers) {
            trans.send(message, i);
        }
    }
}
