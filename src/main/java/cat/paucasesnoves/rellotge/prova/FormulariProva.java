package cat.paucasesnoves.rellotge.prova;

import java.time.LocalTime;
import javax.swing.JOptionPane;

public class FormulariProva extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FormulariProva.class.getName());

    public FormulariProva() {
        initComponents();
        jCheckBoxFormat24.setSelected(rellotgeDigital1.isFormat24h());
        LocalTime properMinut = LocalTime.now().plusMinutes(1);
        jSpinnerHora.setValue(properMinut.getHour());
        jSpinnerMinut.setValue(properMinut.getMinute());
        jButtonProgramarActionPerformed(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        rellotgeDigital1 = new cat.paucasesnoves.rellotge.RellotgeDigital();
        jCheckBoxFormat24 = new javax.swing.JCheckBox();
        jLabelHora = new javax.swing.JLabel();
        jSpinnerHora = new javax.swing.JSpinner();
        jLabelMinut = new javax.swing.JLabel();
        jSpinnerMinut = new javax.swing.JSpinner();
        jLabelMissatge = new javax.swing.JLabel();
        jTextFieldMissatge = new javax.swing.JTextField();
        jButtonProgramar = new javax.swing.JButton();
        jButtonDesactivar = new javax.swing.JButton();
        jLabelInfo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Prova del rellotge digital");

        rellotgeDigital1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        rellotgeDigital1.setFont(new java.awt.Font("Segoe UI", 1, 36));
        rellotgeDigital1.setFormat24h(false);
        rellotgeDigital1.setMissatgeAlarma("L'alarma ha sonat!");
        rellotgeDigital1.addAlarmaListener(new cat.paucasesnoves.rellotge.AlarmaListener() {
            public void alarmaActivada(cat.paucasesnoves.rellotge.AlarmaEvent evt) {
                rellotgeDigital1AlarmaActivada(evt);
            }
        });

        jCheckBoxFormat24.setText("Format de 24 hores");
        jCheckBoxFormat24.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jCheckBoxFormat24ActionPerformed(evt);
            }
        });

        jLabelHora.setText("Hora:");

        jSpinnerHora.setModel(new javax.swing.SpinnerNumberModel(0, 0, 23, 1));

        jLabelMinut.setText("Minut:");

        jSpinnerMinut.setModel(new javax.swing.SpinnerNumberModel(0, 0, 59, 1));

        jLabelMissatge.setText("Missatge:");

        jTextFieldMissatge.setText("L'alarma ha sonat!");

        jButtonProgramar.setText("Programar alarma");
        jButtonProgramar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonProgramarActionPerformed(evt);
            }
        });

        jButtonDesactivar.setText("Desactivar alarma");
        jButtonDesactivar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonDesactivarActionPerformed(evt);
            }
        });

        jLabelInfo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelInfo.setText("Cap alarma programada");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rellotgeDigital1, javax.swing.GroupLayout.DEFAULT_SIZE, 376, Short.MAX_VALUE)
                    .addComponent(jLabelInfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jCheckBoxFormat24)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelHora)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinnerHora, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabelMinut)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jSpinnerMinut, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabelMissatge)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jTextFieldMissatge))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButtonProgramar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jButtonDesactivar)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(rellotgeDigital1, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jCheckBoxFormat24)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelHora)
                    .addComponent(jSpinnerHora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelMinut)
                    .addComponent(jSpinnerMinut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabelMissatge)
                    .addComponent(jTextFieldMissatge, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButtonProgramar)
                    .addComponent(jButtonDesactivar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabelInfo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void rellotgeDigital1AlarmaActivada(cat.paucasesnoves.rellotge.AlarmaEvent evt) {//GEN-FIRST:event_rellotgeDigital1AlarmaActivada
        JOptionPane.showMessageDialog(this, evt.getMissatge(), "Alarma",
                JOptionPane.INFORMATION_MESSAGE);
        rellotgeDigital1.setAlarmaActiva(false);
        jLabelInfo.setText("Cap alarma programada");
    }//GEN-LAST:event_rellotgeDigital1AlarmaActivada

    private void jCheckBoxFormat24ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jCheckBoxFormat24ActionPerformed
        rellotgeDigital1.setFormat24h(jCheckBoxFormat24.isSelected());
    }//GEN-LAST:event_jCheckBoxFormat24ActionPerformed

    private void jButtonProgramarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonProgramarActionPerformed
        int hora = (Integer) jSpinnerHora.getValue();
        int minut = (Integer) jSpinnerMinut.getValue();
        String missatge = jTextFieldMissatge.getText().trim();
        if (missatge.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escriu un missatge per a l'alarma.",
                    "Falta el missatge", JOptionPane.WARNING_MESSAGE);
            return;
        }
        rellotgeDigital1.setHoraAlarma(hora);
        rellotgeDigital1.setMinutAlarma(minut);
        rellotgeDigital1.setMissatgeAlarma(missatge);
        rellotgeDigital1.setAlarmaActiva(true);
        jLabelInfo.setText(String.format("Alarma programada a les %02d:%02d", hora, minut));
    }//GEN-LAST:event_jButtonProgramarActionPerformed

    private void jButtonDesactivarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonDesactivarActionPerformed
        rellotgeDigital1.setAlarmaActiva(false);
        jLabelInfo.setText("Cap alarma programada");
    }//GEN-LAST:event_jButtonDesactivarActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new FormulariProva().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonDesactivar;
    private javax.swing.JButton jButtonProgramar;
    private javax.swing.JCheckBox jCheckBoxFormat24;
    private javax.swing.JLabel jLabelHora;
    private javax.swing.JLabel jLabelInfo;
    private javax.swing.JLabel jLabelMinut;
    private javax.swing.JLabel jLabelMissatge;
    private javax.swing.JSpinner jSpinnerHora;
    private javax.swing.JSpinner jSpinnerMinut;
    private javax.swing.JTextField jTextFieldMissatge;
    private cat.paucasesnoves.rellotge.RellotgeDigital rellotgeDigital1;
    // End of variables declaration//GEN-END:variables
}
