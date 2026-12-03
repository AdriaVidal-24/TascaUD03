package cat.paucasesnoves.rellotge;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import javax.swing.JLabel;
import javax.swing.Timer;

public class RellotgeDigital extends JLabel implements Serializable, ActionListener {
    private final SimpleDateFormat format24 = new SimpleDateFormat("HH:mm:ss");
    private final SimpleDateFormat format12 = new SimpleDateFormat("hh:mm:ss a");

    private boolean format24h;
    private boolean alarmaActiva;
    private int horaAlarma;
    private int minutAlarma;
    private String missatgeAlarma;

    private final Timer timer;
    private final ArrayList<AlarmaListener> listeners = new ArrayList<>();
    private boolean alarmaJaDisparada;

    public RellotgeDigital() {
        format24h = true;
        alarmaActiva = false;
        horaAlarma = 0;
        minutAlarma = 0;
        missatgeAlarma = "Alarma!";

        actualitzarHora();

        timer = new Timer(1000, this);
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        actualitzarHora();
        comprovarAlarma();
    }

    private void actualitzarHora() {
        Date ara = new Date();
        if (format24h) {
            setText(format24.format(ara));
        } else {
            setText(format12.format(ara));
        }
    }

    private void comprovarAlarma() {
        LocalTime ara = LocalTime.now();
        boolean esHora = alarmaActiva
                && ara.getHour() == horaAlarma
                && ara.getMinute() == minutAlarma;

        if (esHora && !alarmaJaDisparada) {
            alarmaJaDisparada = true;
            dispararAlarma();
        } else if (!esHora) {
            alarmaJaDisparada = false;
        }
    }

    private void dispararAlarma() {
        AlarmaEvent event = new AlarmaEvent(this, missatgeAlarma);
        for (AlarmaListener l : new ArrayList<>(listeners)) {
            l.alarmaActivada(event);
        }
    }

    public void addAlarmaListener(AlarmaListener l) {
        listeners.add(l);
    }

    public void removeAlarmaListener(AlarmaListener l) {
        listeners.remove(l);
    }

    public boolean isFormat24h() {
        return format24h;
    }

    public void setFormat24h(boolean format24h) {
        this.format24h = format24h;
        actualitzarHora();
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        this.alarmaActiva = alarmaActiva;
        alarmaJaDisparada = false;
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma >= 0 && horaAlarma <= 23) {
            this.horaAlarma = horaAlarma;
            alarmaJaDisparada = false;
        }
    }

    public int getMinutAlarma() {
        return minutAlarma;
    }

    public void setMinutAlarma(int minutAlarma) {
        if (minutAlarma >= 0 && minutAlarma <= 59) {
            this.minutAlarma = minutAlarma;
            alarmaJaDisparada = false;
        }
    }

    public String getMissatgeAlarma() {
        return missatgeAlarma;
    }

    public void setMissatgeAlarma(String missatgeAlarma) {
        this.missatgeAlarma = missatgeAlarma;
    }
}
