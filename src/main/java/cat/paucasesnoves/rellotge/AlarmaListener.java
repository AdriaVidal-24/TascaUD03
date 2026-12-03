package cat.paucasesnoves.rellotge;

import java.util.EventListener;

public interface AlarmaListener extends EventListener {
    void alarmaActivada(AlarmaEvent e);
}
