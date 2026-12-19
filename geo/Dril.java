package geo;

import Local.Location;

public class Dril {
    private Location location;

    public void bore(Location location) {
        this.location = location;
    }

    public RockSimple blast() {
        if (location.name() == "северо запад") {
            return new RockSimple(RockType.ARCHEAN_STATE);
        }

        return new RockSimple();
    }
}
