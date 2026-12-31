package MansioZombi;

import javax.swing.JOptionPane;

public class Portada extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Portada.class.getName());
    public Portada() {
        initComponents();
        setTitle("Mansión Zombie v2 - Inicio");
        setLocationRelativeTo(null);
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new PanelFondo("/Imagenes/fondo.png");
        btnJugar = new javax.swing.JButton();
        btnCargarPartida = new javax.swing.JButton();
        btnVerHistorico = new javax.swing.JButton();
        cbxDificultadPartida = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnJugar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnJugar.setText("Jugar");
        btnJugar.addActionListener(this::btnJugarActionPerformed);
        jPanel1.add(btnJugar, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 60, 170, 30));

        btnCargarPartida.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCargarPartida.setText("Cargar Partida");
        btnCargarPartida.addActionListener(this::btnCargarPartidaActionPerformed);
        jPanel1.add(btnCargarPartida, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 130, 170, 30));

        btnVerHistorico.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnVerHistorico.setText("Ver histórico");
        btnVerHistorico.addActionListener(this::btnVerHistoricoActionPerformed);
        jPanel1.add(btnVerHistorico, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 200, 170, 30));

        cbxDificultadPartida.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        cbxDificultadPartida.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "FÁCIL", "MEDIO", "DIFÍCIL" }));
        jPanel1.add(cbxDificultadPartida, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 60, 130, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 600, 400));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCargarPartidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCargarPartidaActionPerformed
            
        java.io.File archivo = new java.io.File("partida.dat");

        if (archivo.exists()) {
            AccionesJugar ventana = new AccionesJugar(5);
            ventana.cargarPartida();
            ventana.setVisible(true);
        } else {
            JOptionPane.showMessageDialog(
                this,
                "No existe ningún archivo de guardado.",
                "Mansión Zombie v2 - Aviso carga",
                JOptionPane.INFORMATION_MESSAGE);
        }
    }//GEN-LAST:event_btnCargarPartidaActionPerformed

    private void btnVerHistoricoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerHistoricoActionPerformed
        new VentanaVerHistorico(this, true).setVisible(true);
    }//GEN-LAST:event_btnVerHistoricoActionPerformed

    private void btnJugarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnJugarActionPerformed
        int[] habitaciones = {5, 7, 10}; //Coge el nivel puesto por el usuario (el primero del array se asigna al primero del desplegable) y se lo pasa a AccionesJugar
        new AccionesJugar(habitaciones[cbxDificultadPartida.getSelectedIndex()]).setVisible(true); 
    }//GEN-LAST:event_btnJugarActionPerformed

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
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
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Portada().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCargarPartida;
    private javax.swing.JButton btnJugar;
    private javax.swing.JButton btnVerHistorico;
    private javax.swing.JComboBox<String> cbxDificultadPartida;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
