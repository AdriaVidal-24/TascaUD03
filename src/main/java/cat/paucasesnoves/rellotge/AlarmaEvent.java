package cat.paucasesnoves.rellotge;

import java.util.EventObject;

public class AlarmaEvent extends EventObject {
    private final String missatge;

    public AlarmaEvent(Object source, String missatge) {
        super(source);
        this.missatge = missatge;
    }

    public String getMissatge() {
        return missatge;
    }
}
