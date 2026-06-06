
package Vista;

import Modelo.Examen;
import Modelo.ExamenDao;
import Modelo.HallazgosDao;
import Modelo.Hallazgos_resultados;
import java.awt.Color;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;


public class Hallazgo extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Hallazgo.class.getName());
    
    Hallazgos_resultados hallz = new Hallazgos_resultados();
    HallazgosDao hallzDao = new HallazgosDao();
        Examen ex = new Examen();
    ExamenDao exDao = new ExamenDao();
    int ID_hallz = 0;
    private MenuPrincipal menu;

public Hallazgo(String examen, int id_exam, boolean actualizar, MenuPrincipal menu) {
    initComponents();
    this.menu = menu; // guardas la referencia
    
    jScrollPane1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    jScrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    cobCatHalz.addItem("SELECCIONE CATEGORIA");
    cobCatHalz.setSelectedIndex(0);
    LlenarCobCategoria();
    AgregarMenuCopiar(txtResultados);
        lblExamen.setText(examen);
        txtID_EX.setText(String.valueOf(id_exam)); // ojo, antes estabas poniendo txtID_EX en sí mismo
        //Esto permite eliminar el boton de Cerrar la ventana en la parte derecha de arriba
setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        //Esto permite mandar un mensaje cuando el usuario de click en cerrar la ventana
addWindowListener(new WindowAdapter() {
    @Override
    public void windowClosing(WindowEvent e) {
        // Aquí decides qué hacer cuando intenten cerrar
        JOptionPane.showMessageDialog(null, "Boton X está deshabilitado. Hacer click en el boton REGRESAR","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
    }
});

    if(actualizar) {
        ListadoActualizar(id_exam);
        //btnAgregarInf.setEnabled(false);
        btnAgregar.setEnabled(false);
        btnBorrarTod.setEnabled(false);
        btnEliminarInf.setEnabled(false);
        
    }
    
            
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel63 = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        jLabel66 = new javax.swing.JLabel();
        lblExamen = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnAgregarInf = new javax.swing.JButton();
        btnLimpiarInf = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtID_EX = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtID_hallz = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        cobCatHalz = new javax.swing.JComboBox<>();
        cobHallzPR = new javax.swing.JComboBox<>();
        cobRangoRP = new javax.swing.JComboBox<>();
        txtResultados = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        cobExamHalz = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaPResultados = new javax.swing.JTable();
        btnEliminarInf = new javax.swing.JButton();
        btnActualizarInf = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        btnBorrarTod = new javax.swing.JButton();
        btnAgregar = new javax.swing.JButton();
        btnRegresar = new javax.swing.JButton();
        btnLimpiarDatos = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(225, 248, 254));

        jLabel63.setFont(new java.awt.Font("Britannic Bold", 0, 18)); // NOI18N
        jLabel63.setText("Portal Resultado");

        jLabel62.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/portallab.png"))); // NOI18N

        jLabel66.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel66.setText("PORTAL PARA AGREGAR LOS RESULTADOS A PACIENTES");

        lblExamen.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblExamen.setText("jLabel1");

        jLabel2.setText("HALLAZGO");

        jLabel4.setText("RANGO");

        btnAgregarInf.setBackground(new java.awt.Color(51, 255, 255));
        btnAgregarInf.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/enviar1.png"))); // NOI18N
        btnAgregarInf.setText("AGREGAR INFORME");
        btnAgregarInf.addActionListener(this::btnAgregarInfActionPerformed);

        btnLimpiarInf.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/cancelar.png"))); // NOI18N
        btnLimpiarInf.setText("LIMPIAR INFORME");
        btnLimpiarInf.addActionListener(this::btnLimpiarInfActionPerformed);

        jLabel6.setText("ID_EXAM");
        jLabel6.setFocusable(false);

        txtID_EX.setEditable(false);
        txtID_EX.setFocusable(false);

        jLabel7.setText("ID_HALLZ");
        jLabel7.setFocusable(false);

        txtID_hallz.setFocusable(false);

        jLabel8.setText("CATEGORIA");

        cobCatHalz.addActionListener(this::cobCatHalzActionPerformed);

        cobHallzPR.addActionListener(this::cobHallzPRActionPerformed);

        cobRangoRP.addActionListener(this::cobRangoRPActionPerformed);

        txtResultados.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtResultadosKeyReleased(evt);
            }
        });

        jLabel3.setText("RESULTADO");

        jLabel9.setText("EXAMEN");

        cobExamHalz.addActionListener(this::cobExamHalzActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8)
                            .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                                .addComponent(cobCatHalz, javax.swing.GroupLayout.PREFERRED_SIZE, 223, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cobExamHalz, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 63, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cobHallzPR, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(cobRangoRP, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 365, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtID_hallz, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtID_EX, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(336, 336, 336)
                        .addComponent(btnAgregarInf)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiarInf)))
                .addGap(0, 61, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel8)
                    .addComponent(cobCatHalz, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cobHallzPR, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9)
                    .addComponent(cobExamHalz, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel4)
                        .addComponent(cobRangoRP, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel7)
                        .addComponent(txtID_hallz, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtResultados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel3))
                    .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel6)
                        .addComponent(txtID_EX, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAgregarInf, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiarInf, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel1.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 255));
        jLabel1.setText("AGREGAR INFORME DE RESULTADOS");

        TablaPResultados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CATEGORIA", "ID_EXAM", "ID_HALLAZGO", "HALLAZGO", "RESULTADO", "RANGO"
            }
        ));
        TablaPResultados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablaPResultadosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TablaPResultados);
        if (TablaPResultados.getColumnModel().getColumnCount() > 0) {
            TablaPResultados.getColumnModel().getColumn(1).setPreferredWidth(0);
            TablaPResultados.getColumnModel().getColumn(2).setPreferredWidth(0);
        }

        btnEliminarInf.setBackground(new java.awt.Color(255, 153, 153));
        btnEliminarInf.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnEliminarInf.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/eliminar.png"))); // NOI18N
        btnEliminarInf.setText("ELIMINAR INFORME");
        btnEliminarInf.addActionListener(this::btnEliminarInfActionPerformed);

        btnActualizarInf.setBackground(new java.awt.Color(51, 204, 255));
        btnActualizarInf.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnActualizarInf.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Actualizar.png"))); // NOI18N
        btnActualizarInf.setText("ACTUALIZAR INFORME");
        btnActualizarInf.addActionListener(this::btnActualizarInfActionPerformed);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setText("TABLA DE INFORME");

        btnBorrarTod.setBackground(new java.awt.Color(255, 0, 51));
        btnBorrarTod.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnBorrarTod.setText("ELIMINAR TODOS LOS INFORMES");
        btnBorrarTod.addActionListener(this::btnBorrarTodActionPerformed);

        btnAgregar.setBackground(new java.awt.Color(204, 255, 204));
        btnAgregar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAgregar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Agregar.png"))); // NOI18N
        btnAgregar.setText("AGREGAR INFORMES");
        btnAgregar.addActionListener(this::btnAgregarActionPerformed);

        btnRegresar.setBackground(new java.awt.Color(172, 172, 226));
        btnRegresar.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnRegresar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/back.png"))); // NOI18N
        btnRegresar.setText("REGRESAR");
        btnRegresar.addActionListener(this::btnRegresarActionPerformed);

        btnLimpiarDatos.setBackground(new java.awt.Color(0, 255, 51));
        btnLimpiarDatos.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnLimpiarDatos.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiarDatos.setText("LIMPIAR TODOS LOS DATOS");
        btnLimpiarDatos.addActionListener(this::btnLimpiarDatosActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel5)
                .addGap(513, 513, 513))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel62)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel66))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGap(98, 98, 98)
                                        .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(350, 350, 350)
                                .addComponent(lblExamen)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(443, 443, 443))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnEliminarInf, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnBorrarTod, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnLimpiarDatos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 774, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(btnActualizarInf, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnAgregar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnRegresar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel62)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblExamen)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addComponent(jLabel63)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel66)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(btnActualizarInf, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnRegresar, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(200, 200, 200))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addComponent(btnLimpiarDatos)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnEliminarInf, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnBorrarTod)
                                .addGap(198, 198, 198))))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 343, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 63, Short.MAX_VALUE))))
        );

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void ListadoActualizar(int id_Ex)
    {
        List<Hallazgos_resultados> listhallz = hallzDao.ListaHallazgo(id_Ex);
        DefaultTableModel modelo = (DefaultTableModel)TablaPResultados.getModel();
        Object[] fila = new Object[6];
        
        for(Hallazgos_resultados h : listhallz)
        {
            fila[0] = h.getCategoria();
            fila[1] = h.getId_exam();
            fila[2] = h.getId_hallazgo();
            fila[3] = h.getHallazgo();
            fila[4] = h.getResultado();
            fila[5] = h.getRango();
            modelo.addRow(fila);
        }
    }
    private void LlenarCobCategoria()
    {
        List<Hallazgos_resultados> listHalz = hallzDao.TodasCategoria();
        if(listHalz.isEmpty())
        {
            System.out.println("No hay hallazgos en la tabla hallazgos, ir a portal hallazgo para agregar");
        }
        else
        {
            cobCatHalz.removeAllItems();
            cobCatHalz.addItem("SELECCIONE CATEGORIA");
            cobCatHalz.setSelectedIndex(0);
            for(Hallazgos_resultados h: listHalz)
            {
               cobCatHalz.addItem(h.getCategoria());
            }
        }
    }
    private void txtResultadosKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtResultadosKeyReleased
        // TODO add your handling code here:
                        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtResultados.getCaretPosition(); // guardar posición
        String texto = txtResultados.getText().toUpperCase();
        txtResultados.setText(texto);
        // Restaurar posición sin salirse del rango
        txtResultados.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtResultadosKeyReleased

    private void btnAgregarInfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarInfActionPerformed
        // TODO add your handling code here:
           DefaultTableModel modelo = (DefaultTableModel) TablaPResultados.getModel();
    Object[] filas = new Object[6];

    // ✅ Verificar null primero, ANTES de llamar toString()
    if (cobCatHalz.getSelectedItem() == null || cobHallzPR.getSelectedItem() == null) {
        JOptionPane.showMessageDialog(null, "Seleccione una categoría y un hallazgo", "Verificar Datos", JOptionPane.WARNING_MESSAGE);
        return;
    }

    String categoria = cobCatHalz.getSelectedItem().toString();
    String hallazgo = cobHallzPR.getSelectedItem().toString().trim();
    String rango = cobRangoRP.getSelectedItem().toString();
    String resultado = txtResultados.getText().trim();

    if (categoria.equals("SELECCIONAR CATEGORIA") || hallazgo.equals("SELECCIONAR HALLAZGO")
            || rango.isEmpty() || resultado.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Aun le faltan datos a llenar", "Verificar Datos", JOptionPane.WARNING_MESSAGE);
        return;
    }

    int id_ex = Integer.parseInt(txtID_EX.getText());

    for (int i = 0; i < modelo.getRowCount(); i++) {
        if (hallazgo.equals(modelo.getValueAt(i, 3).toString())) {
            JOptionPane.showMessageDialog(null, "Hallazgo " + hallazgo + " ya esta registrado");
            return;
        }
    }
int id_hallz = Integer.parseInt(txtID_hallz.getText().trim());
    // ✅ Pasar los VALORES, no los objetos JTextField
    filas[0] = categoria;
    filas[1] = id_ex;           // ← antes ponías txtID_EX (el objeto)
    filas[2] = id_hallz;        // ← antes ponías txtID_hallz (el objeto)
    filas[3] = hallazgo;
    filas[4] = resultado;
    filas[5] = rango;
    modelo.addRow(filas);

    JOptionPane.showMessageDialog(null, "<html><b>Informe agregado perfectamente</b></html>");
    LimpiarDatos();
    }//GEN-LAST:event_btnAgregarInfActionPerformed
    private void LimpiarDatos()
    {
        cobCatHalz.setSelectedIndex(0);
        cobExamHalz.setSelectedIndex(0);
        cobHallzPR.setSelectedIndex(0);
         cobRangoRP.setSelectedIndex(0);
         txtResultados.setText("");
         txtID_hallz.setText("");
    }
    private void btnLimpiarInfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarInfActionPerformed
        LimpiarDatos();
    }//GEN-LAST:event_btnLimpiarInfActionPerformed

    private void TablaPResultadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablaPResultadosMouseClicked
        // TODO add your handling code here:
        int fila = TablaPResultados.getSelectedRow();
       cobCatHalz.setSelectedItem(TablaPResultados.getValueAt(fila, 0).toString());
       txtID_EX.setText(TablaPResultados.getValueAt(fila, 1).toString());
       txtID_hallz.setText(TablaPResultados.getValueAt(fila, 2).toString());
       cobHallzPR.setSelectedItem(TablaPResultados.getValueAt(fila, 3).toString());
       txtResultados.setText(TablaPResultados.getValueAt(fila, 4).toString());
       cobRangoRP.setSelectedItem(TablaPResultados.getValueAt(fila, 5).toString());
    }//GEN-LAST:event_TablaPResultadosMouseClicked

    private void btnActualizarInfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarInfActionPerformed
        // TODO add your handling code here:
      if (TablaPResultados.getSelectedRow() == -1) {
    JOptionPane.showMessageDialog(null,
        "Debe de Seleccionar un informe para actualizar",
        "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
    return;
}
       DefaultTableModel modelo = (DefaultTableModel) TablaPResultados.getModel();
int fila = TablaPResultados.getSelectedRow();
String categoria = cobCatHalz.getSelectedItem().toString();
String hallazgo = cobHallzPR.getSelectedItem().toString();
int id_ex = Integer.parseInt(txtID_EX.getText());
String rango = cobRangoRP.getSelectedItem().toString();
String resultado = txtResultados.getText();
int id_halz = Integer.parseInt(txtID_hallz.getText());

// Actualizar columnas específicas
modelo.setValueAt(categoria, fila, 0);   // columna 0
modelo.setValueAt(id_ex, fila, 1);      // columna 1
modelo.setValueAt(id_halz, fila, 2); // columna 2
modelo.setValueAt(hallazgo,fila, 3);
modelo.setValueAt(resultado, fila, 4);
modelo.setValueAt(rango, fila, 5);
if(!hallzDao.ActualizarHallz(id_ex, categoria, hallazgo, rango))
{
    return;
}
JOptionPane.showMessageDialog(null, "INFORME ACTUALIZADO PERFECTAMENTA","ACTUALIZADO",JOptionPane.INFORMATION_MESSAGE);
menu.actualizarPendiente(Integer.parseInt(txtID_EX.getText()));
//Limpiar campo
LimpiarDatos();
           
    }//GEN-LAST:event_btnActualizarInfActionPerformed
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
    private void btnEliminarInfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarInfActionPerformed
        // TODO add your handling code here:
        if(TablaPResultados.getSelectedRow()==-1)
        {
            JOptionPane.showMessageDialog(null, "ESCOGER UN REGISTRO A ELIMINAR","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            return;
        }
DefaultTableModel modelo = (DefaultTableModel) TablaPResultados.getModel();
int fila = TablaPResultados.getSelectedRow();
modelo.removeRow(fila);
JOptionPane.showMessageDialog(null, "INFORME ELIMINADO PERFECTAMENTE","ELIMINADO",JOptionPane.INFORMATION_MESSAGE);
LimpiarDatos();

    }//GEN-LAST:event_btnEliminarInfActionPerformed

    private void btnBorrarTodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBorrarTodActionPerformed
        // TODO add your handling code here:
        if(TablaPResultados.getRowCount()<= 0)
        {
           JOptionPane.showMessageDialog(null, "NO HAY INFORME A ELIMINAR","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
           return;
        }
        int confirmation = JOptionPane.showConfirmDialog(null,"Desea eliminar todos los informes?","ELIMINAR INFORMES",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
        if (confirmation == JOptionPane.YES_OPTION) {
            DefaultTableModel modelo = (DefaultTableModel)TablaPResultados.getModel();
            modelo.setRowCount(0);
            
}
    }//GEN-LAST:event_btnBorrarTodActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        // TODO add your handling code here:
        if(TablaPResultados.getRowCount()==0)
        {
            JOptionPane.showMessageDialog(null, "NO EXISTEN REPORTES O INFORMENES QUE AGREGAR","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        for(int i = 0; i < TablaPResultados.getRowCount(); i++)
        {
            hallz.setCategoria(TablaPResultados.getValueAt(i,0).toString());
            hallz.setId_exam(Integer.parseInt(TablaPResultados.getValueAt(i,1).toString()));
            hallz.setId_hallazgo(Integer.parseInt(TablaPResultados.getValueAt(i,2).toString()));
            hallz.setHallazgo(TablaPResultados.getValueAt(i,3).toString());
            hallz.setResultado(TablaPResultados.getValueAt(i, 4).toString());
            hallz.setRango(TablaPResultados.getValueAt(i, 5).toString());
           if(hallzDao.Registrarhallazgo(hallz))
           {
               JOptionPane.showMessageDialog(null, "<html><b>INFORME AGREGADO PERFECTAMENTE</b></html>");
           }
        }
     menu.actualizarPendiente(Integer.parseInt(txtID_EX.getText()));
this.dispose(); // cerrar ventana Hallazgo


        
        
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnRegresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegresarActionPerformed
        // TODO add your handling code here:
        this.dispose();
    }//GEN-LAST:event_btnRegresarActionPerformed

    private void btnLimpiarDatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarDatosActionPerformed
        // TODO add your handling code here:
          LimpiarDatos();
          DefaultTableModel modelo = (DefaultTableModel)TablaPResultados.getModel();
          modelo.setRowCount(0);
    }//GEN-LAST:event_btnLimpiarDatosActionPerformed

    private void cobCatHalzActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cobCatHalzActionPerformed
        // TODO add your handling code here:
        if(cobCatHalz.getSelectedIndex()<=0)
        {
            System.out.println("Seleccione una opcion valida");
        }
        else
        {
            String cat = cobCatHalz.getSelectedItem().toString().trim();
            cobExamHalz.removeAllItems();
            cobExamHalz.addItem("SELECCIONE UN EXAMEN");
            cobExamHalz.setSelectedIndex(0);
             List<Hallazgos_resultados> listH = hallzDao.BuscarHallaz(cat);
             
             if(!listH.isEmpty()){
                  for(Hallazgos_resultados h: listH)
             {
                 cobExamHalz.addItem(h.getExamen());
             }
             }
             else
             {
                 System.out.println("NO HAY EXAMEN EN ESTA CATEGORIA, AGREGAR LOS EN PORTAL HALLAZGOS");
             }
        }
    }//GEN-LAST:event_cobCatHalzActionPerformed

    private void cobExamHalzActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cobExamHalzActionPerformed
        // TODO add your handling code here:
        if(cobExamHalz.getSelectedIndex()<=0)
        {
            System.out.println("OPCION NO VALIDA");
        }
        else
        {
            String exam = cobExamHalz.getSelectedItem().toString().trim();
            cobHallzPR.removeAllItems();
            cobHallzPR.addItem("SELECCIONE EL HALLAZGO");
            cobHallzPR.setSelectedIndex(0);
            List<Hallazgos_resultados> listHal = hallzDao.BuscarHallazxEx(exam);
            
            if(listHal.isEmpty())
            {
                System.out.println("NO HAY HALLAZGO ENCONTRADOS SEGUN EL EXAMEN SELECCIONADO. ASEGURESE DE AGREGAR EL HALLAZGO EN EL PORTAL HALLAZGO");
            }
            else
            {
                cobHallzPR.removeAllItems();
                cobHallzPR.addItem("SELECCIONE EL HALLAZGO");
                cobHallzPR.setSelectedIndex(0);
                for(Hallazgos_resultados h : listHal)
                {
                    cobHallzPR.addItem(h.getHallazgo());
                }
            }
        }
    }//GEN-LAST:event_cobExamHalzActionPerformed

    private void cobHallzPRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cobHallzPRActionPerformed
        // TODO add your handling code here:
        // Verificar null Y índice válido antes de proceder
    if (cobCatHalz.getSelectedItem() == null || cobCatHalz.getSelectedIndex() <= 0 ||
        cobExamHalz.getSelectedItem() == null || cobExamHalz.getSelectedIndex() <= 0 ||
        cobHallzPR.getSelectedItem() == null || cobHallzPR.getSelectedIndex() <= 0) {
        return; // Salir silenciosamente, no hay datos válidos aún
    }

    String cat     = cobCatHalz.getSelectedItem().toString().trim();
    String exam    = cobExamHalz.getSelectedItem().toString().trim();
    String hallazgo = cobHallzPR.getSelectedItem().toString().trim();

    List<Hallazgos_resultados> listH = hallzDao.BuscarRangoxHalz(cat, exam, hallazgo);
    cobRangoRP.removeAllItems();
    cobRangoRP.addItem("SELECCIONE RANGO");
    if (!listH.isEmpty()) {
        for (Hallazgos_resultados h : listH) {
            cobRangoRP.addItem(h.getRango());
        }
    } else {
        System.out.println("NO HAY RANGO ENCONTRADOS...");
    }
    }//GEN-LAST:event_cobHallzPRActionPerformed

    private void cobRangoRPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cobRangoRPActionPerformed
        // TODO add your handling code here:
        if(cobCatHalz.getSelectedItem()==null || cobCatHalz.getSelectedIndex()<= 0
           || cobExamHalz.getSelectedItem() == null || cobExamHalz.getSelectedIndex()<= 0
           ||cobHallzPR.getSelectedItem()==null || cobHallzPR.getSelectedIndex()<=0
           ||cobRangoRP.getSelectedItem()== null || cobRangoRP.getSelectedIndex()<=0)
        {
            return;
        }
    String cat     = cobCatHalz.getSelectedItem().toString().trim();
    String exam    = cobExamHalz.getSelectedItem().toString().trim();
    String hallazgo = cobHallzPR.getSelectedItem().toString().trim();
    String rango = cobRangoRP.getSelectedItem().toString().trim();
    
     List<Hallazgos_resultados> listH = hallzDao.BuscarIDHalz(cat, exam,hallazgo, rango);
      if(!listH.isEmpty())
      {
          for(Hallazgos_resultados h : listH)
          {
              txtID_hallz.setText(String.valueOf(h.getId_hallazgo()));
          }
      }
      else
      {
          System.out.println("NO HAY ID_HALLAZGO ENCONTRADO");
      }
    }//GEN-LAST:event_cobRangoRPActionPerformed
  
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
 private static MenuPrincipal menu1;
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(() -> new Hallazgo("",0,false,menu1).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TablaPResultados;
    private javax.swing.JButton btnActualizarInf;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnAgregarInf;
    private javax.swing.JButton btnBorrarTod;
    private javax.swing.JButton btnEliminarInf;
    private javax.swing.JButton btnLimpiarDatos;
    private javax.swing.JButton btnLimpiarInf;
    private javax.swing.JButton btnRegresar;
    private javax.swing.JComboBox<String> cobCatHalz;
    private javax.swing.JComboBox<String> cobExamHalz;
    private javax.swing.JComboBox<String> cobHallzPR;
    private javax.swing.JComboBox<String> cobRangoRP;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblExamen;
    private javax.swing.JTextField txtID_EX;
    private javax.swing.JTextField txtID_hallz;
    private javax.swing.JTextField txtResultados;
    // End of variables declaration//GEN-END:variables
}
