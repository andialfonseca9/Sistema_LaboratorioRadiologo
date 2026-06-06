
package Vista;

import Modelo.Usuarios;
import Modelo.UsuariosDao;
import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyEvent;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class RegistroMain extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(RegistroMain.class.getName());
    Usuarios user = new Usuarios();
    UsuariosDao userDao = new UsuariosDao();
    public RegistroMain() {
        initComponents();
        // Hace que la ventana se abra maximizada
this.setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);
jPanel1.setSize(this.getSize());
AgregarMenuCopiar(txtNombreUsuario);
AgregarMenuCopiar(txtApellidoUsuario);
AgregarMenuCopiar(txtuser);
AgregarMenuCopiar(txtPass);
AgregarMenuCopiar(txtCelularRegistro);
AddHint(txtCelularRegistro,"Guiones no permitidos");
AddHint(txtuser,"Ingresar mas de 6 caracteres");
AddHintPass(txtPass,"Ingresar mas de 8 caracteres");
        
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtuser = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        btnregistrarEmp = new javax.swing.JButton();
        btnCancelarEmp = new javax.swing.JButton();
        txtPass = new javax.swing.JPasswordField();
        chkMostrar = new javax.swing.JCheckBox();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        txtNombreUsuario = new javax.swing.JTextField();
        txtApellidoUsuario = new javax.swing.JTextField();
        txtCelularRegistro = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        lblLogin = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(102, 255, 204));

        jPanel1.setBackground(new java.awt.Color(153, 255, 204));

        jLabel2.setFont(new java.awt.Font("Harrington", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 255));
        jLabel2.setText("Laboratorio Clinico");

        jLabel3.setFont(new java.awt.Font("Harrington", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 255));
        jLabel3.setText("FERNANDEZ ROQUE");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("REGISTRO EMPLEADO");

        jLabel6.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel6.setText("USERNAME");

        jLabel7.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel7.setText("PASSWORD");

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/users_theuser_6177.png"))); // NOI18N

        btnregistrarEmp.setBackground(java.awt.Color.cyan);
        btnregistrarEmp.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnregistrarEmp.setText("REGISTRAR");
        btnregistrarEmp.addActionListener(this::btnregistrarEmpActionPerformed);

        btnCancelarEmp.setBackground(new java.awt.Color(255, 51, 51));
        btnCancelarEmp.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnCancelarEmp.setText("CANCELAR");
        btnCancelarEmp.addActionListener(this::btnCancelarEmpActionPerformed);

        txtPass.addActionListener(this::txtPassActionPerformed);

        chkMostrar.setText("MOSTRAR CONTRASEÑA");
        chkMostrar.setFocusable(false);
        chkMostrar.addActionListener(this::chkMostrarActionPerformed);

        jLabel8.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel8.setText("NOMBRE");

        jLabel9.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel9.setText("APELLIDO");

        jLabel10.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel10.setText("CELULAR");

        txtNombreUsuario.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNombreUsuarioKeyReleased(evt);
            }
        });

        txtApellidoUsuario.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtApellidoUsuarioKeyReleased(evt);
            }
        });

        txtCelularRegistro.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCelularRegistroKeyTyped(evt);
            }
        });

        jLabel11.setText("Sin guiones");

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(51, 51, 255));
        jLabel12.setText("Ya tienes una cuenta?");

        lblLogin.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        lblLogin.setForeground(new java.awt.Color(102, 102, 255));
        lblLogin.setText("INICIAL SECCION");
        lblLogin.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblLogin.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblLoginMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(513, 513, 513)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(btnregistrarEmp)
                        .addGap(36, 36, 36)
                        .addComponent(btnCancelarEmp))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(36, 36, 36)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(104, 104, 104)
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtPass)
                                    .addComponent(txtuser)
                                    .addComponent(txtNombreUsuario)
                                    .addComponent(txtApellidoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCelularRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(57, 57, 57)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel3))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(chkMostrar)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(733, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(601, 601, 601)
                        .addComponent(lblLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(558, 558, 558)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(127, 127, 127)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(43, 43, 43)
                .addComponent(jLabel1)
                .addGap(29, 29, 29)
                .addComponent(jLabel4)
                .addGap(28, 28, 28)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtNombreUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(9, 9, 9)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel9)
                    .addComponent(txtApellidoUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(txtuser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtPass, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chkMostrar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(txtCelularRegistro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11))
                .addGap(32, 32, 32)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnregistrarEmp)
                    .addComponent(btnCancelarEmp))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel12)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblLogin)
                .addContainerGap(477, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void chkMostrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkMostrarActionPerformed
        // TODO add your handling code here:
        if (chkMostrar.isSelected()) {
        txtPass.setEchoChar((char)0); // Mostrar
    } else {
        txtPass.setEchoChar('*');     // Ocultar
    }
    }//GEN-LAST:event_chkMostrarActionPerformed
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
    private void btnregistrarEmpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregistrarEmpActionPerformed
        // TODO add your handling code here:
        
    
                char[] pass = txtPass.getPassword();
        String password = new String(pass);
        if(!"".equals(txtuser.getText().trim())&&!password.isEmpty()&&!"".equals(txtNombreUsuario.getText())&&!"".equals(txtApellidoUsuario.getText())
                &&!"".equals(txtCelularRegistro.getText()))
        {
            String user = txtuser.getText().trim();
            if(user.length()<6)
            {
                JOptionPane.showMessageDialog(null, "<html><b>USERNAME DEBE CONTENTER AL MINIMO 6 CARACTERES</b></html>","ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if(password.length()<8)
            {
                JOptionPane.showMessageDialog(null, "<html><b>CONTRASEÑA DEBE CONTENTER AL MINIMO 8 CARACTERES</b></html>","ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
            return;
            }
        String username = txtuser.getText().trim();
        this.user.setNombre(txtNombreUsuario.getText().trim());
        this.user.setApellido(txtApellidoUsuario.getText().trim());
        this.user.setUser_name(username);
        this.user.setContrasena(password);
        this.user.setTelefono(Long.parseLong(txtCelularRegistro.getText().trim()));
        
        if(!userDao.VerificadorUsuario(username, password))
        {
            if(userDao.RegistrarUsuario(this.user))
        {
            int length = password.length();
            String passDigitos = "x".repeat(length);
            JOptionPane.showMessageDialog(null, "<html><b>DATOS DEL USUARIO</b><br><br>"+
                    "<b>Nombre: </b>"+txtNombreUsuario.getText().trim()+"<br>"+
                    "<b>Apellido: </b>"+txtApellidoUsuario.getText()+"<br>"
                    + "<b>Usuario: </b>"+username+"<br>"
                   +"<b>Contraseña: </b>"+passDigitos+"<br>"+
                           "<b>Celular: </b>"+txtCelularRegistro.getText()+"</b><br><br>"+
                            "<b>Nota: </b>Click en Iniciar Seccion para continuar</html>");
            LimpiarRegistro();
        }
        else
        {
            JOptionPane.showMessageDialog(null, "Error Registrando Usuario.\n"+"Intente mas tarde","ERROR INESPERADO",JOptionPane.ERROR_MESSAGE);
            return;
        }
            
        }
        else 
        {
            JOptionPane.showMessageDialog(null, "Ya este Usuario ya esta registrado\n"+
            "Click en iniciar seccion","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        }
        else{
        JOptionPane.showMessageDialog(null, "Aun faltan datos por llenar");
        }
        
    }//GEN-LAST:event_btnregistrarEmpActionPerformed

    
    
    public static void AddHint(JTextField campo, String hint) {
    campo.setText(hint);
    campo.setForeground(Color.GRAY);

    campo.addFocusListener(new FocusAdapter() {
        @Override
        public void focusGained(FocusEvent e) {
            if (campo.getText().equals(hint)) {
                campo.setText("");
                campo.setForeground(Color.BLACK);
            }
        }

        @Override
        public void focusLost(FocusEvent e) {
            if (campo.getText().isEmpty()) {
                campo.setForeground(Color.GRAY);
                campo.setText(hint);
            }
        }
    });
}
    public static void AddHintPass(JPasswordField campo, String hint) {
    campo.setText(hint);
    campo.setForeground(Color.GRAY);
    campo.setEchoChar((char)0); // mostrar texto plano

    campo.addFocusListener(new FocusAdapter() {
        @Override
        public void focusGained(FocusEvent e) {
            if (String.valueOf(campo.getPassword()).equals(hint)) {
                campo.setText("");
                campo.setForeground(Color.BLACK);
                campo.setEchoChar('*'); // ocultar caracteres
            }
        }

        @Override
        public void focusLost(FocusEvent e) {
            if (String.valueOf(campo.getPassword()).isEmpty()) {
                campo.setForeground(Color.GRAY);
                campo.setText(hint);
                campo.setEchoChar((char)0); // mostrar texto plano otra vez
            }
        }
    });
}

    private void LimpiarRegistro()
{
    txtuser.setText("");
    txtPass.setText("");
    txtNombreUsuario.setText("");
    txtApellidoUsuario.setText("");
    txtCelularRegistro.setText("");
    
}
    private void txtPassActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtPassActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtPassActionPerformed

    private void txtCelularRegistroKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCelularRegistroKeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();
        if(!Character.isDigit(c))
        {
            evt.consume();
        }
    }//GEN-LAST:event_txtCelularRegistroKeyTyped

    private void btnCancelarEmpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarEmpActionPerformed
        // TODO add your handling code here:
        int confirmacion = JOptionPane.showConfirmDialog(null,"<html><b>Deseas cancelar<b><html>","CANCELAR",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
        if(confirmacion==JOptionPane.YES_OPTION)
        {
            System.exit(0);
        }
    }//GEN-LAST:event_btnCancelarEmpActionPerformed

    private void lblLoginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblLoginMouseClicked
        // TODO add your handling code here:
        Login log = new Login();
        log.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_lblLoginMouseClicked

    private void txtNombreUsuarioKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreUsuarioKeyReleased
        // TODO add your handling code here:
        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtNombreUsuario.getCaretPosition(); // guardar posición
        String texto = txtNombreUsuario.getText().toUpperCase().trim();
        txtNombreUsuario.setText(texto);
        // Restaurar posición sin salirse del rango
        txtNombreUsuario.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtNombreUsuarioKeyReleased

    private void txtApellidoUsuarioKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtApellidoUsuarioKeyReleased
        // TODO add your handling code here:
        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtApellidoUsuario.getCaretPosition(); // guardar posición
        String texto = txtApellidoUsuario.getText().toUpperCase().trim();
        txtApellidoUsuario.setText(texto);
        // Restaurar posición sin salirse del rango
        txtApellidoUsuario.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtApellidoUsuarioKeyReleased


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
        java.awt.EventQueue.invokeLater(() -> new RegistroMain().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCancelarEmp;
    private javax.swing.JButton btnregistrarEmp;
    private javax.swing.JCheckBox chkMostrar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JTextField txtApellidoUsuario;
    private javax.swing.JTextField txtCelularRegistro;
    private javax.swing.JTextField txtNombreUsuario;
    private javax.swing.JPasswordField txtPass;
    private javax.swing.JTextField txtuser;
    // End of variables declaration//GEN-END:variables
}
