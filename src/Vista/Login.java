
package Vista;

import Modelo.Usuarios;
import Modelo.UsuariosDao;
import java.awt.Desktop;
import java.awt.Dimension;
import java.net.URI;
import java.awt.Toolkit;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

/**
 *
 * @author andia
 */
public class Login extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Login.class.getName());

Usuarios user = new Usuarios();
    UsuariosDao userDao = new UsuariosDao();
    public Login() {
        initComponents();
this.setLocationRelativeTo(null);
Dimension pantalla = Toolkit.getDefaultToolkit().getScreenSize();
this.setSize(pantalla);              // Ajusta al tamaño exacto de la pantalla
this.setExtendedState(JFrame.MAXIMIZED_BOTH); // Además la abre maximizada
AgregarMenuCopiar(txtNombreUsuario);
AgregarMenuCopiar(txtPassword);

    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel6 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jTextField6 = new javax.swing.JTextField();
        jTextField7 = new javax.swing.JTextField();
        jTextField8 = new javax.swing.JTextField();
        jTextField9 = new javax.swing.JTextField();
        jTextField5 = new javax.swing.JTextField();
        txtNombreUsuario = new javax.swing.JTextField();
        jTextField10 = new javax.swing.JTextField();
        txtPassword = new javax.swing.JPasswordField();
        jTextField11 = new javax.swing.JTextField();
        btnAcceptar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnRecuperarUsuario = new javax.swing.JButton();
        chkMostrar2 = new javax.swing.JCheckBox();
        btnRecuperarContr = new javax.swing.JButton();
        lblCambiarCont = new javax.swing.JLabel();
        lblEliminarCuenta = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel6.setBackground(new java.awt.Color(167, 253, 253));

        jPanel1.setBackground(new java.awt.Color(167, 253, 253));

        jLabel2.setFont(new java.awt.Font("Harrington", 1, 24)); // NOI18N
        jLabel2.setText("Laboratorio Fernandez");

        jLabel3.setFont(new java.awt.Font("Harrington", 1, 18)); // NOI18N
        jLabel3.setText("De ");

        jLabel4.setFont(new java.awt.Font("Harrington", 1, 24)); // NOI18N
        jLabel4.setText("San Antonio de Guerra");

        jTextField1.setEditable(false);
        jTextField1.setFont(new java.awt.Font("Segoe UI Black", 0, 14)); // NOI18N
        jTextField1.setText("Ofrecemos todo tipo de servicios hospitalarios: ");
        jTextField1.setFocusable(false);
        jTextField1.addActionListener(this::jTextField1ActionPerformed);

        jTextField2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField2.setText("Delivery");
        jTextField2.setFocusable(false);
        jTextField2.addActionListener(this::jTextField2ActionPerformed);

        jTextField3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField3.setText("Pruebas de Embarazo");
        jTextField3.setFocusable(false);

        jTextField4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField4.setText("Pruebas de ADN");
        jTextField4.setFocusable(false);

        jTextField6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField6.setText("Inmunoserología ");
        jTextField6.setFocusable(false);

        jTextField7.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField7.setText("Microbiología ");
        jTextField7.setFocusable(false);

        jTextField8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField8.setText("Hematología ");
        jTextField8.setFocusable(false);

        jTextField9.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField9.setText("Pruebas VIH");
        jTextField9.setFocusable(false);

        jTextField5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jTextField5.setText("Pruebas de Sangre");
        jTextField5.setFocusable(false);
        jTextField5.addActionListener(this::jTextField5ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(41, 41, 41)
                                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGap(6, 6, 6)
                                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addComponent(jTextField3))
                            .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(104, 104, 104)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(3, 3, 3)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, 98, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                    .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(jLabel2))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(170, 170, 170)
                        .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(56, 56, 56)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jTextField9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jTextField5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        jTextField10.setEditable(false);
        jTextField10.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jTextField10.setText("Nombre Usuario");
        jTextField10.setFocusable(false);
        jTextField10.setRequestFocusEnabled(false);
        jTextField10.setVerifyInputWhenFocusTarget(false);

        jTextField11.setEditable(false);
        jTextField11.setFont(new java.awt.Font("Segoe UI", 3, 12)); // NOI18N
        jTextField11.setText("Contraseña");
        jTextField11.setFocusable(false);
        jTextField11.setRequestFocusEnabled(false);
        jTextField11.setVerifyInputWhenFocusTarget(false);
        jTextField11.addActionListener(this::jTextField11ActionPerformed);

        btnAcceptar.setBackground(new java.awt.Color(204, 204, 255));
        btnAcceptar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAcceptar.setText("ACEPTAR");
        btnAcceptar.addActionListener(this::btnAcceptarActionPerformed);

        btnCancelar.setBackground(new java.awt.Color(255, 51, 51));
        btnCancelar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cancelar.png"))); // NOI18N
        btnCancelar.setText("CANCELAR");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        jLabel6.setFont(new java.awt.Font("Segoe UI Light", 1, 24)); // NOI18N
        jLabel6.setText("Log in");

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/login.png"))); // NOI18N

        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/lab (2).png"))); // NOI18N

        btnRecuperarUsuario.setBackground(new java.awt.Color(204, 255, 204));
        btnRecuperarUsuario.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnRecuperarUsuario.setForeground(new java.awt.Color(102, 102, 102));
        btnRecuperarUsuario.setText("Recuperar Nombre Usuario");
        btnRecuperarUsuario.addActionListener(this::btnRecuperarUsuarioActionPerformed);

        chkMostrar2.setText("MOSTRAR CONTRASEÑA");
        chkMostrar2.setFocusable(false);
        chkMostrar2.addActionListener(this::chkMostrar2ActionPerformed);

        btnRecuperarContr.setBackground(new java.awt.Color(255, 255, 204));
        btnRecuperarContr.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnRecuperarContr.setForeground(new java.awt.Color(102, 102, 102));
        btnRecuperarContr.setText("Recuperar Contraseña");
        btnRecuperarContr.addActionListener(this::btnRecuperarContrActionPerformed);

        lblCambiarCont.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        lblCambiarCont.setForeground(new java.awt.Color(102, 102, 255));
        lblCambiarCont.setText("Cambiar Contraseña");
        lblCambiarCont.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblCambiarCont.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblCambiarContMouseClicked(evt);
            }
        });

        lblEliminarCuenta.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        lblEliminarCuenta.setForeground(new java.awt.Color(255, 102, 102));
        lblEliminarCuenta.setText("Eliminar cuenta");
        lblEliminarCuenta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblEliminarCuenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblEliminarCuentaMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(296, 296, 296)
                        .addComponent(jLabel5))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(156, 156, 156)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(351, 351, 351)
                        .addComponent(jLabel6)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(286, 286, 286)
                                .addComponent(jLabel1))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(269, 269, 269)
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                            .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGap(37, 37, 37)
                                            .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel6Layout.createSequentialGroup()
                                            .addComponent(jTextField10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                            .addComponent(txtNombreUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addGap(118, 118, 118)
                                        .addComponent(chkMostrar2))
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addComponent(btnAcceptar)
                                        .addGap(50, 50, 50)
                                        .addComponent(btnCancelar)))))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGap(517, 836, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addComponent(btnRecuperarUsuario)
                        .addGap(541, 541, 541))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addComponent(lblCambiarCont)
                        .addGap(576, 576, 576))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addComponent(lblEliminarCuenta)
                        .addGap(589, 589, 589))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                        .addComponent(btnRecuperarContr)
                        .addGap(549, 549, 549))))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(108, 108, 108)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 204, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(34, 34, 34)
                        .addComponent(jLabel6)
                        .addGap(29, 29, 29)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtNombreUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtPassword, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jTextField11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(chkMostrar2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 18, Short.MAX_VALUE)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAcceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(97, 97, 97)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnRecuperarUsuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnRecuperarContr)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblCambiarCont)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblEliminarCuenta)
                .addContainerGap(183, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1570, 830));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jTextField5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField5ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField5ActionPerformed

    private void jTextField11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField11ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField11ActionPerformed

    private void btnAcceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAcceptarActionPerformed
        // TODO add your handling code here:

        String username = txtNombreUsuario.getText().trim();
        char[] pass = txtPassword.getPassword();
        String password = new String(pass);

        if(!username.isEmpty()&&!password.isEmpty())
        {
            if(userDao.VerificadorUsuario(username, password))
            {
                JOptionPane.showMessageDialog(null, "<html><b>ACCESSO CONCEDIDO</b></html>");
                MenuPrincipal main = new MenuPrincipal();
                main.setVisible(true);
                this.dispose();
            }
            else
            {
                int confirmacion = JOptionPane.showConfirmDialog(
                    null,
                    "<html><b>Nombre usuario o Contresaña incorrecto</b><br>"+
                    "Desea registrar nueva cuenta?</html>",
                    "ADVERTENCIA",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE
                );
                if(confirmacion == JOptionPane.YES_OPTION)
                {
                    RegistroMain registro =  new RegistroMain();
                    registro.setVisible(true);
                    this.dispose();
                }
            }

        }
        else
        {
            JOptionPane.showMessageDialog(null, "<html><b>HAY CAMPOS VACIOS</html></b>","ALERTA",JOptionPane.WARNING_MESSAGE);
            return;
        }
    }//GEN-LAST:event_btnAcceptarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        int confirmacion = JOptionPane.showConfirmDialog(null,"<html><b>Deseas cancelar<b><html>","CANCELAR",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
        if(confirmacion==JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void chkMostrar2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkMostrar2ActionPerformed
        // TODO add your handling code here:
        if (chkMostrar2.isSelected()) {
            txtPassword.setEchoChar((char)0); // Mostrar
        } else {
            txtPassword.setEchoChar('*');     // Ocultar
        }
    }//GEN-LAST:event_chkMostrar2ActionPerformed
private void AgregarMenuCopiar(javax.swing.JTextField campo) {
    javax.swing.JPopupMenu menu = new javax.swing.JPopupMenu();
    
    javax.swing.JMenuItem copiar = new javax.swing.JMenuItem("Copiar");
    javax.swing.JMenuItem cortar = new javax.swing.JMenuItem("Cortar");
    javax.swing.JMenuItem pegar = new javax.swing.JMenuItem("Pegar");
    
    copiar.addActionListener(e -> campo.copy());
    cortar.addActionListener(e -> campo.cut());
    pegar.addActionListener(e -> campo.paste());
    
    menu.add(copiar);
    menu.add(cortar);
    menu.add(pegar);
    
    campo.setComponentPopupMenu(menu);
}
    private void btnRecuperarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecuperarUsuarioActionPerformed
        // TODO add your handling code here:
        RecuperarCuenta recuperarVent = new RecuperarCuenta();
        recuperarVent.setVisible(true);
        
    }//GEN-LAST:event_btnRecuperarUsuarioActionPerformed

    private void btnRecuperarContrActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRecuperarContrActionPerformed
        // TODO add your handling code here:
         RecuperarCuenta recuperarVent = new RecuperarCuenta();
        recuperarVent.setVisible(true);
        
    }//GEN-LAST:event_btnRecuperarContrActionPerformed

    private void lblCambiarContMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblCambiarContMouseClicked
        // TODO add your handling code here:
        String nombreUsuario = JOptionPane.showInputDialog(null, "Escriba su nombre usuario","CAMBIAR CONTRASEÑA",JOptionPane.INFORMATION_MESSAGE);
        String pass = JOptionPane.showInputDialog(null,"Escriba su nueva contraseña","CAMBIAR CONTRASEÑA",JOptionPane.INFORMATION_MESSAGE);
        
        if(!nombreUsuario.isEmpty()&&!pass.isEmpty())
        {
           if(userDao.CambiarPass(nombreUsuario, pass))
           {
               JOptionPane.showMessageDialog(null, "Contraseña cambiada perfectamente");
           }
           else
           {
               JOptionPane.showMessageDialog(null, "Error cambiando contraseña. Contacte soporte tecnico");
           }
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Llenar los datos solicitados");
        }
    }//GEN-LAST:event_lblCambiarContMouseClicked

    private void lblEliminarCuentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblEliminarCuentaMouseClicked
        // TODO add your handling code here:
   // ── Pedir usuario hasta que escriba algo ──
    String nombreUser = null;
    while (nombreUser == null || nombreUser.trim().isEmpty()) {
        nombreUser = JOptionPane.showInputDialog(null,
            "Introduzca el nombre de usuario", "Eliminar cuenta", JOptionPane.INFORMATION_MESSAGE);

        // Si presiona Cancelar salir completamente
        if (nombreUser == null) {
            JOptionPane.showMessageDialog(null, "Operación cancelada");
            return;
        }

        if (nombreUser.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "El usuario no puede estar vacío");
        }
    }

    // ── Pedir contraseña hasta que escriba algo ──
    String pas = null;
    while (pas == null || pas.trim().isEmpty()) {
        pas = JOptionPane.showInputDialog(null,
            "Introduzca su contraseña", "Eliminar cuenta", JOptionPane.INFORMATION_MESSAGE);

        // Si presiona Cancelar salir completamente
        if (pas == null) {
            JOptionPane.showMessageDialog(null, "Operación cancelada");
            return;
        }

        if (pas.trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "La contraseña no puede estar vacía");
        }
    }

    // ── Confirmación antes de eliminar ──
    int confirmar = JOptionPane.showConfirmDialog(null,
        "¿Está seguro que desea eliminar la cuenta: " + nombreUser + "?",
        "Confirmar eliminación",
        JOptionPane.YES_NO_OPTION,
        JOptionPane.WARNING_MESSAGE);

    if (confirmar != JOptionPane.YES_OPTION) {
        return;
    }

    // ── Eliminar ──
    if (userDao.EliminarUser(nombreUser.trim(), pas.trim())) {
        JOptionPane.showMessageDialog(null, "Cuenta eliminada satisfactoriamente");
    } else {
        JOptionPane.showMessageDialog(null,
            "Nombre de usuario o contraseña incorrectos",
            "Error", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_lblEliminarCuentaMouseClicked

    /**
     * @param args the command line arguments
     */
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
        java.awt.EventQueue.invokeLater(() -> new Login().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAcceptar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnRecuperarContr;
    private javax.swing.JButton btnRecuperarUsuario;
    private javax.swing.JCheckBox chkMostrar2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField10;
    private javax.swing.JTextField jTextField11;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JTextField jTextField5;
    private javax.swing.JTextField jTextField6;
    private javax.swing.JTextField jTextField7;
    private javax.swing.JTextField jTextField8;
    private javax.swing.JTextField jTextField9;
    private javax.swing.JLabel lblCambiarCont;
    private javax.swing.JLabel lblEliminarCuenta;
    private javax.swing.JTextField txtNombreUsuario;
    private javax.swing.JPasswordField txtPassword;
    // End of variables declaration//GEN-END:variables
}
