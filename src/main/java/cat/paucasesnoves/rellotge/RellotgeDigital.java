package cat.paucasesnoves.rellotge;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JLabel;
import javax.swing.Timer;

public class RellotgeDigital extends JLabel implements Serializable, ActionListener {
    private final SimpleDateFormat format24 = new SimpleDateFormat("HH:mm:ss");

    private final Timer timer;

    public RellotgeDigital() {
        actualitzarHora();

        timer = new Timer(1000, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        actualitzarHora();
    }

    private void actualitzarHora() {
        Date ara = new Date();
        setText(format24.format(ara));
    }
}
