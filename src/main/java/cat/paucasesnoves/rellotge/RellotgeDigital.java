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
    private final SimpleDateFormat format12 = new SimpleDateFormat("hh:mm:ss a");

    private boolean format24h;

    private final Timer timer;

    public RellotgeDigital() {
        format24h = true;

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
        if (format24h) {
            setText(format24.format(ara));
        } else {
            setText(format12.format(ara));
        }
    }

    public boolean isFormat24h() {
        return format24h;
    }

    public void setFormat24h(boolean format24h) {
        this.format24h = format24h;
        actualitzarHora();
    }
}
