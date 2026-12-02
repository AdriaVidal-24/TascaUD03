package cat.paucasesnoves.rellotge;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JLabel;

public class RellotgeDigital extends JLabel implements Serializable {
    private final SimpleDateFormat format24 = new SimpleDateFormat("HH:mm:ss");

    public RellotgeDigital() {
        actualitzarHora();
    }

    private void actualitzarHora() {
        Date ara = new Date();
        setText(format24.format(ara));
    }
}
