
package Vista;


import Modelo.Citas;
import Modelo.CitasDao;
import Modelo.Examen;
import Modelo.ExamenDao;
import Modelo.HallazgosDao;
import Modelo.Hallazgos_resultados;
import Modelo.Pacientes;
import Modelo.PacientesDao;
import Modelo.Resultado;
import Modelo.ResultadoDao;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.io.FileOutputStream;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.UnsupportedLookAndFeelException;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import com.itextpdf.text.Document;
import java.io.File;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Element;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.Image;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.time.Day;
import org.jfree.data.time.TimeSeries;
import org.jfree.data.time.TimeSeriesCollection;





public class MenuPrincipal extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MenuPrincipal.class.getName());

    Pacientes pat = new Pacientes();
    PacientesDao patDao= new PacientesDao();
    Citas cit = new Citas();
    CitasDao citDao = new CitasDao();
    Examen ex = new Examen();
    ExamenDao exDao = new ExamenDao();
    double cifraTotal = 0;
    private boolean eventoActivo = true;
    Resultado result = new Resultado();
    ResultadoDao resultDao = new ResultadoDao();
    Hallazgos_resultados hallzRe = new Hallazgos_resultados() ;
    HallazgosDao hallzDao = new HallazgosDao();
    private MenuPrincipal menu;
    //String fecha = java.time.LocalDate.now().toString();
    
    
    public MenuPrincipal() {
        initComponents();
      this.setExtendedState(JFrame.MAXIMIZED_BOTH); // ← primero maximizar
    this.setResizable(true);
    revalidate();
    this.setLocationRelativeTo(null);
        cobCategoria.addItem("SELECCIONE CATEGORIA");
        cobCategoriaLab.addItem("SELECCIONE CATEGORIA");
        LlenarCobCategoria();
        patDao.ActualizarEdad();
        //Esto permite hacer el copy y paste en los JtextField
     AgregarMenuCopiar(txtNombreBus);
     AgregarMenuCopiar(txtCedulaBus);
     AgregarMenuCopiar(txtNombrePac);
     AgregarMenuCopiar(txtEdad);
     AgregarMenuCopiar(txtIdentificacionPac);
     AgregarMenuCopiar(txtSeguro);
     AgregarMenuCopiar(txtTelefono);
     AgregarMenuCopiar(txtDireccionPac);
     AgregarMenuCopiar(txtIdentificacionLab);
     AgregarMenuCopiar(txtEdadLab);
     AgregarMenuCopiar(txtNombreLab);
     AgregarMenuCopiar(txtSeguroLab);
        AgregarMenuCopiar(txtDoctorLab);
        AgregarMenuCopiar(txtOrigenLab);
        
        //Para agregar las barras de scroll en la ventana
      //  JScrollPane scrollGeneral = new JScrollPane(getContentPane());
//scrollGeneral.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
//scrollGeneral.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
//setContentPane(scrollGeneral);
        
         // ↓ AGREGAR ESTO para cada tabla 
         //Esto es para hacer el Scroll en cada tabla
    jScrollPane1.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    jScrollPane1.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

    jScrollPane2.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    jScrollPane2.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

    jScrollPane3.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    jScrollPane3.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

    jScrollPane4.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    jScrollPane4.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    
    jScrollPane5.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    jScrollPane5.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

     jScrollPane6.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
    jScrollPane6.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
    //PARA VERIFICAR QUE TABLAS TIENEN LOS SCROLLS
    // PRESIONAR CONTROL F Y PEGAR jScrollPane1.setViewportView
    
        
        cobCategoria.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        Object seleccionado = cobCategoria.getSelectedItem();
        if(seleccionado == null)
                {
                    cobCategoria.setSelectedItem("");
                }
        else
                {
                     String categoria = cobCategoria.getSelectedItem().toString();
        List<Examen> listEx = exDao.ListaExmXCateg(categoria);

        if (listEx.isEmpty()) {
            System.out.println("No se encontraron exámenes en esa categoría");
        } else {
            DefaultTableModel modelo = (DefaultTableModel) TablaExamen.getModel();
            modelo.setRowCount(0);
            Object[] fila = new Object[4];

            for (Examen ex : listEx) {
                fila[0] = ex.getId_examen();
                fila[1] = ex.getCategoria();
                fila[2] = ex.getNombre();
                fila[3] = ex.getCosto();
                modelo.addRow(fila);
            }
        }
    }
                }
       
});
        //Listener para cambiar el color del border txtCantidad despues de escribir
        txtCantidadLab.addFocusListener(new java.awt.event.FocusAdapter() {
    @Override
    public void focusLost(java.awt.event.FocusEvent evt) {
        // restaurar borde por defecto cuando pierde el foco
        txtCantidadLab.setBorder(javax.swing.UIManager.getLookAndFeel()
            .getDefaults().getBorder("TextField.border"));
    }
});
    
         txtCobertura.addFocusListener(new java.awt.event.FocusAdapter() {
    @Override
    public void focusLost(java.awt.event.FocusEvent evt) {
        // restaurar borde por defecto cuando pierde el foco
        txtCobertura.setBorder(javax.swing.UIManager.getLookAndFeel()
            .getDefaults().getBorder("TextField.border"));
    }
});
    //Este es un listener para verificar si el combo box esta focus     
    combIdentificacion.addFocusListener(new java.awt.event.FocusAdapter() {
    @Override
    public void focusLost(java.awt.event.FocusEvent evt) {
        // restaurar borde por defecto cuando pierde el foco
        combIdentificacion.setBorder(javax.swing.UIManager.getLookAndFeel()
            .getDefaults().getBorder("TextField.border"));
    }
});
 
lblCifraTotal.setText(String.valueOf(cifraTotal));

//Añadir Hint a los textbox
AddHint(txtNombrePac,"Escribe nombre completo");
AddHint(txtIdentificacionPac, "Escribe numero documento sin guiones");
AddHint(txtSeguro, "Escribe nombre seguro");
AddHint(txtTelefono, "Guiones no permitidos");
AddHint(txtDireccionPac, "#casa,calle,sector,ciudad");
AddHint(txtOrigenLab,"Nombre Hospital de Referencia");
AddHint(txtDoctorLab,"Nombre Completo Doctor");

  }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel53 = new javax.swing.JLabel();
        jLabel54 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        TablaPaciente = new javax.swing.JTable();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        txtNombreBus = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        txtCedulaBus = new javax.swing.JTextField();
        jButton8 = new javax.swing.JButton();
        jLabel22 = new javax.swing.JLabel();
        btnActualizarPac = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jPanel11 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txtNombrePac = new javax.swing.JTextField();
        txtEdad = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jLabel9 = new javax.swing.JLabel();
        cobSexo = new javax.swing.JComboBox<>();
        jLabel33 = new javax.swing.JLabel();
        txtIdentificacionPac = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        txtSeguro = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtDireccionPac = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        txtTelefono = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jLabel61 = new javax.swing.JLabel();
        combIdentificacionPac = new javax.swing.JComboBox<>();
        ck_seguro = new javax.swing.JCheckBox();
        jPanel4 = new javax.swing.JPanel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel24 = new javax.swing.JLabel();
        txtIdentificacionLab = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        txtNombreLab = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        txtEdadLab = new javax.swing.JTextField();
        jLabel51 = new javax.swing.JLabel();
        txtSeguroLab = new javax.swing.JTextField();
        jLabel60 = new javax.swing.JLabel();
        combIdentificacion = new javax.swing.JComboBox<>();
        cobSexoLab = new javax.swing.JComboBox<>();
        jLabel68 = new javax.swing.JLabel();
        txtCelLab = new javax.swing.JTextField();
        jLabel23 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        cobCategoriaLab = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        cobExamenLab = new javax.swing.JComboBox<>();
        jLabel29 = new javax.swing.JLabel();
        txtCosto = new javax.swing.JTextField();
        jLabel30 = new javax.swing.JLabel();
        txtCantidadLab = new javax.swing.JTextField();
        jLabel31 = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        btnAgregarLab = new javax.swing.JButton();
        jLabel42 = new javax.swing.JLabel();
        txtCobertura = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TablaLaboratorio = new javax.swing.JTable();
        jLabel19 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        lblCifraTotal = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        btnCheckOut = new javax.swing.JButton();
        jLabel69 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        jLabel70 = new javax.swing.JLabel();
        txtDoctorLab = new javax.swing.JTextField();
        jLabel71 = new javax.swing.JLabel();
        txtOrigenLab = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        TablaExamen = new javax.swing.JTable();
        jPanel9 = new javax.swing.JPanel();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        txtNombreAdm = new javax.swing.JTextField();
        jLabel39 = new javax.swing.JLabel();
        txtCostoAdm = new javax.swing.JTextField();
        btnAgregarAdm = new javax.swing.JButton();
        btnEliminarAdm = new javax.swing.JButton();
        btnActualizarAdm = new javax.swing.JButton();
        txtCategoriaAdm = new javax.swing.JTextField();
        jLabel43 = new javax.swing.JLabel();
        txtIDexamen = new javax.swing.JTextField();
        btnActCat = new javax.swing.JButton();
        jLabel35 = new javax.swing.JLabel();
        jPanel10 = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        cobCategoria = new javax.swing.JComboBox<>();
        jLabel36 = new javax.swing.JLabel();
        btnListaExamen = new javax.swing.JButton();
        btnEliminarTod = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        panelGrafico = new javax.swing.JPanel();
        JDateInicio = new com.toedter.calendar.JDateChooser();
        JDateFinal = new com.toedter.calendar.JDateChooser();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        lblBuscarCosto = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        JDateInicia1 = new com.toedter.calendar.JDateChooser();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        JDateFinal1 = new com.toedter.calendar.JDateChooser();
        lblBuscFact = new javax.swing.JLabel();
        jScrollPane4 = new javax.swing.JScrollPane();
        TablaFactura = new javax.swing.JTable();
        jPanel12 = new javax.swing.JPanel();
        jLabel55 = new javax.swing.JLabel();
        jLabel56 = new javax.swing.JLabel();
        jLabel57 = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        txtNombreHistorial = new javax.swing.JTextField();
        txtCedulaHistorial = new javax.swing.JTextField();
        jLabel59 = new javax.swing.JLabel();
        jScrollPane5 = new javax.swing.JScrollPane();
        TablaHistorial = new javax.swing.JTable();
        jPanel15 = new javax.swing.JPanel();
        jLabel72 = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        jLabel74 = new javax.swing.JLabel();
        jPanel16 = new javax.swing.JPanel();
        cobCat = new javax.swing.JComboBox<>();
        jLabel75 = new javax.swing.JLabel();
        jLabel76 = new javax.swing.JLabel();
        cobExam = new javax.swing.JComboBox<>();
        jLabel77 = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        jLabel79 = new javax.swing.JLabel();
        txtHallazg = new javax.swing.JTextField();
        jLabel80 = new javax.swing.JLabel();
        txtRang = new javax.swing.JTextField();
        btnAgrega = new javax.swing.JButton();
        btnCance = new javax.swing.JButton();
        jLabel78 = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        TablaHallz = new javax.swing.JTable();
        jLabel81 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        jLabel82 = new javax.swing.JLabel();
        cobCatBusc = new javax.swing.JComboBox<>();
        cobExamBusc = new javax.swing.JComboBox<>();
        jLabel83 = new javax.swing.JLabel();
        jLabel84 = new javax.swing.JLabel();
        btnActualizarHallz = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        lblBuscHallz = new javax.swing.JLabel();
        btnTodos = new javax.swing.JButton();
        jPanel13 = new javax.swing.JPanel();
        jLabel62 = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        txtNombResultados = new javax.swing.JTextField();
        jLabel64 = new javax.swing.JLabel();
        jLabel65 = new javax.swing.JLabel();
        txtCedulaHist = new javax.swing.JTextField();
        jLabel66 = new javax.swing.JLabel();
        jLabel67 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        TablaResultados = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 204, 255));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 147, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jPanel2.setBackground(new java.awt.Color(153, 204, 255));

        jLabel53.setFont(new java.awt.Font("High Tower Text", 0, 24)); // NOI18N
        jLabel53.setText("LABORATORIO FERNANDEZ ROQUE");

        jLabel54.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel54.setText("LABORATORIO CLINICO");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(358, 358, 358)
                        .addComponent(jLabel53, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(500, 500, 500)
                        .addComponent(jLabel54, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(469, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jLabel53)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel54)
                .addContainerGap(39, Short.MAX_VALUE))
        );

        jTabbedPane1.setBackground(new java.awt.Color(255, 255, 255));
        jTabbedPane1.addChangeListener(this::jTabbedPane1StateChanged);

        jPanel3.setBackground(new java.awt.Color(255, 255, 153));

        jLabel4.setFont(new java.awt.Font("Britannic Bold", 0, 18)); // NOI18N
        jLabel4.setText("PORTAL PACIENTE");

        jLabel5.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel5.setText("REGISTRO PACIENTES");

        TablaPaciente.setAutoCreateRowSorter(true);
        TablaPaciente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "DOCUMENTO", "# IDENTIFICACION", "NOMBRE", "SEXO", "NACIMIENTO", "EDAD", "SEGURO", "TELEFONO", "DIRECCION"
            }
        ));
        TablaPaciente.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        TablaPaciente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablaPacienteMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(TablaPaciente);
        if (TablaPaciente.getColumnModel().getColumnCount() > 0) {
            TablaPaciente.getColumnModel().getColumn(0).setPreferredWidth(50);
            TablaPaciente.getColumnModel().getColumn(1).setPreferredWidth(60);
            TablaPaciente.getColumnModel().getColumn(2).setPreferredWidth(160);
            TablaPaciente.getColumnModel().getColumn(3).setPreferredWidth(40);
            TablaPaciente.getColumnModel().getColumn(4).setPreferredWidth(45);
            TablaPaciente.getColumnModel().getColumn(5).setPreferredWidth(4);
            TablaPaciente.getColumnModel().getColumn(7).setPreferredWidth(50);
            TablaPaciente.getColumnModel().getColumn(8).setPreferredWidth(160);
        }

        jLabel12.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel12.setText("BUSCAR PACIENTES");

        jLabel13.setText("NOMBRE");

        txtNombreBus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNombreBusKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNombreBusKeyReleased(evt);
            }
        });

        jLabel14.setText("CEDULA");

        txtCedulaBus.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCedulaBusKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCedulaBusKeyTyped(evt);
            }
        });

        jButton8.setBackground(new java.awt.Color(153, 255, 204));
        jButton8.setFont(new java.awt.Font("Bookman Old Style", 1, 12)); // NOI18N
        jButton8.setText("LISTAR TODOS PACIENTES");
        jButton8.addActionListener(this::jButton8ActionPerformed);

        jLabel22.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/paciente.png"))); // NOI18N

        btnActualizarPac.setBackground(new java.awt.Color(204, 255, 255));
        btnActualizarPac.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        btnActualizarPac.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Actualizar.png"))); // NOI18N
        btnActualizarPac.setText("ACTUALIZAR");
        btnActualizarPac.addActionListener(this::btnActualizarPacActionPerformed);

        btnEliminar.setBackground(new java.awt.Color(255, 102, 102));
        btnEliminar.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        btnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/eliminar.png"))); // NOI18N
        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        jButton4.setBackground(new java.awt.Color(0, 255, 51));
        jButton4.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jButton4.setText("LIMPIAR TODOS LOS DATOS");
        jButton4.addActionListener(this::jButton4ActionPerformed);

        jLabel6.setText("NOMBRE COMPLETO");

        txtNombrePac.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNombrePacKeyReleased(evt);
            }
        });

        txtEdad.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtEdadKeyTyped(evt);
            }
        });

        jLabel7.setText("EDAD");

        jLabel41.setFont(new java.awt.Font("Segoe UI Black", 0, 10)); // NOI18N
        jLabel41.setText("AÑOS");

        jDateChooser1.addPropertyChangeListener(this::jDateChooser1PropertyChange);

        jLabel9.setText("FECHA NACIMIENTO");

        cobSexo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ESCOGER SEXO", "MASCULINO", "FEMENINA", " " }));

        jLabel33.setText("SEXO");

        txtIdentificacionPac.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtIdentificacionPacKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtIdentificacionPacKeyTyped(evt);
            }
        });

        jLabel11.setText("# DE IDENTIFICACION");

        jLabel52.setText("SEGURO");

        txtSeguro.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        txtSeguro.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSeguroKeyReleased(evt);
            }
        });

        jLabel10.setText("DIRECCION");

        txtDireccionPac.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtDireccionPacKeyReleased(evt);
            }
        });

        jLabel8.setText("TELEFONO");

        txtTelefono.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtTelefonoKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtTelefonoKeyTyped(evt);
            }
        });

        btnRegistrar.setBackground(new java.awt.Color(102, 255, 255));
        btnRegistrar.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        btnRegistrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/enviar1.png"))); // NOI18N
        btnRegistrar.setText("REGISTRAR");
        btnRegistrar.addActionListener(this::btnRegistrarActionPerformed);

        btnCancelar.setBackground(new java.awt.Color(255, 0, 51));
        btnCancelar.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/eliminar.png"))); // NOI18N
        btnCancelar.setText("LIMPIAR REGISTRO");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        jLabel61.setText("TIPO DE IDENTIFICACION");

        combIdentificacionPac.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione identificacion", "CEDULA", "PASAPORTE", "MENOR", " " }));
        combIdentificacionPac.addActionListener(this::combIdentificacionPacActionPerformed);

        ck_seguro.setText("NO TENGO SEGURO");
        ck_seguro.addActionListener(this::ck_seguroActionPerformed);

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(jLabel8)
                        .addGap(13, 13, 13)
                        .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(35, 35, 35)
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtDireccionPac))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel11Layout.createSequentialGroup()
                        .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel11Layout.createSequentialGroup()
                                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(2, 2, 2)
                                .addComponent(txtNombrePac, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel9)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, 188, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(0, 27, Short.MAX_VALUE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel11Layout.createSequentialGroup()
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel11Layout.createSequentialGroup()
                                        .addComponent(jLabel7)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel41))
                                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel11Layout.createSequentialGroup()
                                        .addComponent(jLabel33)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cobSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 132, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(16, 16, 16))
                                    .addGroup(jPanel11Layout.createSequentialGroup()
                                        .addComponent(txtIdentificacionPac)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel11Layout.createSequentialGroup()
                                        .addComponent(jLabel61, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(2, 2, 2)
                                        .addComponent(combIdentificacionPac, javax.swing.GroupLayout.PREFERRED_SIZE, 176, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel11Layout.createSequentialGroup()
                                        .addComponent(jLabel52)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtSeguro)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(ck_seguro)))))
                        .addGap(13, 13, 13)))
                .addContainerGap())
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(194, 194, 194)
                .addComponent(btnRegistrar)
                .addGap(67, 67, 67)
                .addComponent(btnCancelar)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtNombrePac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel9))
                    .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel7)
                        .addComponent(jLabel41))
                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel61)
                        .addComponent(combIdentificacionPac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cobSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel33)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel11)
                        .addComponent(txtIdentificacionPac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtSeguro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel52))
                    .addComponent(ck_seguro))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel8)
                    .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtDireccionPac, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jLabel10)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(103, 103, 103)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel3Layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel4)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCedulaBus, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNombreBus, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 85, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jButton8, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel3Layout.createSequentialGroup()
                            .addGap(261, 261, 261)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(85, 85, 85))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(250, 250, 250)
                        .addComponent(btnActualizarPac, javax.swing.GroupLayout.PREFERRED_SIZE, 144, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(107, 107, 107)
                        .addComponent(jButton4)
                        .addGap(100, 100, 100)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1174, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(jLabel22)
                        .addGap(2, 2, 2)
                        .addComponent(jLabel4)
                        .addGap(37, 37, 37)
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel14)
                            .addComponent(txtNombreBus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel13)
                            .addComponent(txtCedulaBus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton8)))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizarPac, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton4)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14))
        );

        jTabbedPane1.addTab("PORTAR PACIENTE", jPanel3);

        jPanel4.setBackground(new java.awt.Color(255, 255, 153));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/portallab.png"))); // NOI18N
        jLabel15.setText("jLabel15");

        jLabel16.setBackground(new java.awt.Color(204, 255, 204));
        jLabel16.setFont(new java.awt.Font("Britannic Bold", 0, 18)); // NOI18N
        jLabel16.setText("PORTAL LABORATORIO");

        jPanel7.setBackground(new java.awt.Color(224, 215, 215));
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel24.setText("# IDENTIFICACION");
        jPanel7.add(jLabel24, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 20, 110, 20));

        txtIdentificacionLab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtIdentificacionLabKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtIdentificacionLabKeyReleased(evt);
            }
        });
        jPanel7.add(txtIdentificacionLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 20, 120, -1));

        jLabel25.setText("NOMBRE");
        jPanel7.add(jLabel25, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 50, 60, 20));

        txtNombreLab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNombreLabKeyReleased(evt);
            }
        });
        jPanel7.add(txtNombreLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 50, 230, -1));

        jLabel26.setText("EDAD");
        jPanel7.add(jLabel26, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 40, -1));

        jLabel27.setText("SEXO");
        jPanel7.add(jLabel27, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 50, 40, 20));
        jPanel7.add(txtEdadLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 74, -1));

        jLabel51.setText("SEGURO");
        jPanel7.add(jLabel51, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 50, 20));

        txtSeguroLab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtSeguroLabKeyReleased(evt);
            }
        });
        jPanel7.add(txtSeguroLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 90, 160, -1));

        jLabel60.setText("TIPO DE IDENTIFICACION");
        jPanel7.add(jLabel60, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 140, 20));

        combIdentificacion.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Seleccione identificacion", "CEDULA", "PASAPORTE", "MENOR", " " }));
        combIdentificacion.addActionListener(this::combIdentificacionActionPerformed);
        jPanel7.add(combIdentificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 20, 180, -1));

        cobSexoLab.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Escoger Sexo", "FEMENINA", "MASCULINO" }));
        jPanel7.add(cobSexoLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 50, 130, -1));

        jLabel68.setText("TELEFONO");
        jPanel7.add(jLabel68, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 90, 60, 20));
        jPanel7.add(txtCelLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 90, 120, -1));

        jLabel23.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel23.setText("DATOS PACIENTE");

        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel17.setText("CATEGORIA");
        jPanel8.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 9, -1, -1));

        cobCategoriaLab.addActionListener(this::cobCategoriaLabActionPerformed);
        jPanel8.add(cobCategoriaLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(76, 6, 192, -1));

        jLabel18.setText("EXAMEN");
        jPanel8.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(274, 9, 56, -1));

        cobExamenLab.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { " " }));
        cobExamenLab.addActionListener(this::cobExamenLabActionPerformed);
        jPanel8.add(cobExamenLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(336, 6, 159, -1));

        jLabel29.setText("COSTO");
        jPanel8.add(jLabel29, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 44, -1));
        jPanel8.add(txtCosto, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 50, 114, -1));

        jLabel30.setText("CANTIDAD");
        jPanel8.add(jLabel30, new org.netbeans.lib.awtextra.AbsoluteConstraints(201, 52, 63, -1));

        txtCantidadLab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCantidadLabKeyPressed(evt);
            }
        });
        jPanel8.add(txtCantidadLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 49, 74, -1));

        jLabel31.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel31.setText("TOTAL");
        jPanel8.add(jLabel31, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 80, 48, -1));

        lblTotal.setText("-------");
        jPanel8.add(lblTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 80, 99, -1));

        btnAgregarLab.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        btnAgregarLab.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Agregar.png"))); // NOI18N
        btnAgregarLab.setText("AGREGAR");
        btnAgregarLab.addActionListener(this::btnAgregarLabActionPerformed);
        jPanel8.add(btnAgregarLab, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 70, -1, 30));

        jLabel42.setText("COBERTURA $");
        jPanel8.add(jLabel42, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 96, -1));

        txtCobertura.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCoberturaKeyPressed(evt);
            }
        });
        jPanel8.add(txtCobertura, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 80, 87, -1));

        jLabel28.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel28.setText("DATOS EXAMEN");

        TablaLaboratorio.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CATEGORIA", "EXAMEN", "CANTIDAD", "TOTAL"
            }
        ));
        jScrollPane1.setViewportView(TablaLaboratorio);
        if (TablaLaboratorio.getColumnModel().getColumnCount() > 0) {
            TablaLaboratorio.getColumnModel().getColumn(0).setPreferredWidth(120);
            TablaLaboratorio.getColumnModel().getColumn(2).setPreferredWidth(30);
            TablaLaboratorio.getColumnModel().getColumn(3).setPreferredWidth(40);
        }

        jLabel19.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel19.setText("DETALLE DEL EXAMEN");

        jLabel32.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel32.setText("PAGAR");

        lblCifraTotal.setFont(new java.awt.Font("PMingLiU-ExtB", 1, 12)); // NOI18N
        lblCifraTotal.setText("--------");

        jButton1.setBackground(new java.awt.Color(255, 102, 102));
        jButton1.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jButton1.setText("ELIMINAR FILA");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        jButton2.setBackground(new java.awt.Color(255, 51, 51));
        jButton2.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jButton2.setText("ELIMINAR TODAS");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        btnCheckOut.setBackground(new java.awt.Color(153, 255, 153));
        btnCheckOut.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        btnCheckOut.setForeground(new java.awt.Color(51, 153, 0));
        btnCheckOut.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/comprar.png"))); // NOI18N
        btnCheckOut.setText("CHECK OUT");
        btnCheckOut.addActionListener(this::btnCheckOutActionPerformed);

        jLabel69.setFont(new java.awt.Font("SansSerif", 1, 12)); // NOI18N
        jLabel69.setText("DATOS DEL DOCTOR");

        jLabel70.setText("NOMBRE DOCTOR");

        txtDoctorLab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtDoctorLabKeyReleased(evt);
            }
        });

        jLabel71.setText("ORIGEN");

        txtOrigenLab.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtOrigenLabKeyReleased(evt);
            }
        });

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel70)
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addGap(23, 23, 23)
                        .addComponent(jLabel71, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtDoctorLab, javax.swing.GroupLayout.DEFAULT_SIZE, 185, Short.MAX_VALUE)
                    .addComponent(txtOrigenLab))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtDoctorLab, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel70))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel71, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtOrigenLab, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(133, 133, 133)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 134, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton2))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 653, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(198, 198, 198)
                                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 174, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(46, 46, 46)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblCifraTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(btnCheckOut)))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(79, 79, 79)
                                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 640, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(97, 97, 97)
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(109, 109, 109)
                                        .addComponent(jLabel69, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(127, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel69)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel28)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(0, 0, Short.MAX_VALUE)
                                        .addComponent(jLabel23))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addComponent(jLabel15)
                                        .addGap(0, 11, Short.MAX_VALUE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(40, 40, 40)))
                        .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel19)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(72, 72, 72)
                                .addComponent(jButton1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jButton2))))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(98, 98, 98)
                        .addComponent(btnCheckOut, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel32)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblCifraTotal)))
                .addGap(0, 110, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("LABORATORIO", jPanel4);

        jPanel5.setBackground(new java.awt.Color(204, 255, 204));

        jLabel20.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/portallab.png"))); // NOI18N
        jLabel20.setText("jLabel15");

        jLabel21.setFont(new java.awt.Font("Britannic Bold", 0, 18)); // NOI18N
        jLabel21.setText("ADMINISTRADOR DE EXAMENES");

        jLabel34.setFont(new java.awt.Font("sansserif", 1, 18)); // NOI18N
        jLabel34.setText("LISTADO DE EXAMENES");

        TablaExamen.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID_EXAMEN", "CATEGORIA", "EXAMEN", "COSTO"
            }
        ));
        TablaExamen.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablaExamenMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(TablaExamen);

        jLabel37.setText("CATEGORIA");

        jLabel38.setText("NOMBRE");

        txtNombreAdm.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNombreAdmKeyReleased(evt);
            }
        });

        jLabel39.setText("COSTO");

        txtCostoAdm.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCostoAdmKeyTyped(evt);
            }
        });

        btnAgregarAdm.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Agregar.png"))); // NOI18N
        btnAgregarAdm.setText("AGREGAR");
        btnAgregarAdm.addActionListener(this::btnAgregarAdmActionPerformed);

        btnEliminarAdm.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/eliminar.png"))); // NOI18N
        btnEliminarAdm.setText("ELIMINAR EXAMEN");
        btnEliminarAdm.addActionListener(this::btnEliminarAdmActionPerformed);

        btnActualizarAdm.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Actualizar.png"))); // NOI18N
        btnActualizarAdm.setText("ACTUALIZAR EXAMEN");
        btnActualizarAdm.addActionListener(this::btnActualizarAdmActionPerformed);

        txtCategoriaAdm.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtCategoriaAdmKeyReleased(evt);
            }
        });

        jLabel43.setText("ID_EXAMEN");

        txtIDexamen.setEditable(false);
        txtIDexamen.setEnabled(false);
        txtIDexamen.setFocusable(false);

        btnActCat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Actualizar.png"))); // NOI18N
        btnActCat.setText("ACTUALIZAR CATEGORIA");
        btnActCat.addActionListener(this::btnActCatActionPerformed);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(jLabel43)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtIDexamen, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(btnActualizarAdm, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(btnAgregarAdm)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                        .addComponent(btnEliminarAdm, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(37, 37, 37)
                        .addComponent(btnActCat)
                        .addGap(26, 26, 26))
                    .addGroup(jPanel9Layout.createSequentialGroup()
                        .addComponent(txtCategoriaAdm, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel38)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNombreAdm, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 48, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCostoAdm, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel37)
                    .addComponent(jLabel38)
                    .addComponent(txtNombreAdm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCategoriaAdm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel43)
                    .addComponent(txtIDexamen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel39)
                    .addComponent(txtCostoAdm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnActualizarAdm, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnActCat, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnEliminarAdm, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnAgregarAdm, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        jLabel35.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(102, 102, 255));
        jLabel35.setText("AGRAGAR O ACTUALIZAR EXAMEN");

        jLabel40.setText("CATEGORIA");

        cobCategoria.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                cobCategoriaMousePressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel40)
                    .addComponent(cobCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(16, Short.MAX_VALUE))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel40)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 8, Short.MAX_VALUE)
                .addComponent(cobCategoria, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jLabel36.setFont(new java.awt.Font("sansserif", 1, 12)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(102, 102, 255));
        jLabel36.setText("BUSCAR EXAMEN POR CATEGORIA");

        btnListaExamen.setBackground(new java.awt.Color(153, 255, 204));
        btnListaExamen.setFont(new java.awt.Font("Bookman Old Style", 1, 12)); // NOI18N
        btnListaExamen.setText("LISTAR TODOS EXAMENES");
        btnListaExamen.addActionListener(this::btnListaExamenActionPerformed);

        btnEliminarTod.setBackground(new java.awt.Color(255, 102, 102));
        btnEliminarTod.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnEliminarTod.setText("ELIMINAR TODOS EXAMENES");
        btnEliminarTod.addActionListener(this::btnEliminarTodActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addComponent(jLabel35)
                                .addGap(205, 205, 205)
                                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(31, 31, 31)
                                .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 259, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                                        .addGap(125, 125, 125)
                                        .addComponent(btnEliminarTod)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel34)
                                        .addGap(163, 163, 163)))
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, 229, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(125, 125, 125)
                                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 853, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(783, 783, 783)
                        .addComponent(btnListaExamen)))
                .addContainerGap(210, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(73, 73, 73)
                                .addComponent(jLabel21)))
                        .addGap(14, 14, 14))
                    .addComponent(jLabel35, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel36)
                        .addGap(4, 4, 4)
                        .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnListaExamen))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel34))
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addComponent(btnEliminarTod)))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("ADMINISTRAR EXAMEN", jPanel5);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout panelGraficoLayout = new javax.swing.GroupLayout(panelGrafico);
        panelGrafico.setLayout(panelGraficoLayout);
        panelGraficoLayout.setHorizontalGroup(
            panelGraficoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 530, Short.MAX_VALUE)
        );
        panelGraficoLayout.setVerticalGroup(
            panelGraficoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        jLabel44.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel44.setText("INICIO");

        jLabel45.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel45.setText("FIN");

        lblBuscarCosto.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBuscarCosto.setForeground(new java.awt.Color(0, 51, 204));
        lblBuscarCosto.setText("BUSCAR");
        lblBuscarCosto.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblBuscarCosto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBuscarCostoMouseClicked(evt);
            }
        });

        jLabel46.setFont(new java.awt.Font("High Tower Text", 1, 24)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(102, 102, 255));
        jLabel46.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/lab (2).png"))); // NOI18N
        jLabel46.setText("LABORATORIO FERNANDEZ LOPEZ");

        jLabel47.setFont(new java.awt.Font("High Tower Text", 1, 18)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(153, 153, 255));
        jLabel47.setText("REPORTE MESUAL POR CITAS");

        jLabel48.setFont(new java.awt.Font("High Tower Text", 1, 18)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(153, 153, 255));
        jLabel48.setText("BUSCAR FACTURA POR FECHAS");

        jLabel49.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel49.setText("INICIO");

        jLabel50.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel50.setText("FIN");

        lblBuscFact.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblBuscFact.setForeground(new java.awt.Color(102, 102, 255));
        lblBuscFact.setText("BUSCAR");
        lblBuscFact.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblBuscFact.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBuscFactMouseClicked(evt);
            }
        });

        TablaFactura.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "FECHA DE CITA", "FACTURA"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TablaFactura.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablaFacturaMouseClicked(evt);
            }
        });
        jScrollPane4.setViewportView(TablaFactura);
        if (TablaFactura.getColumnModel().getColumnCount() > 0) {
            TablaFactura.getColumnModel().getColumn(0).setPreferredWidth(10);
        }

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(83, 83, 83)
                                .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(116, 116, 116)
                                .addComponent(jLabel45, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(50, 50, 50)
                                .addComponent(JDateInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(30, 30, 30)
                                .addComponent(JDateFinal, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(lblBuscarCosto, javax.swing.GroupLayout.PREFERRED_SIZE, 62, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(66, 66, 66)
                                .addComponent(jLabel47))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(panelGrafico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(49, 49, 49)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(99, 99, 99)
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addGap(42, 42, 42)
                                        .addComponent(jLabel49, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(137, 137, 137)
                                        .addComponent(jLabel50, javax.swing.GroupLayout.PREFERRED_SIZE, 43, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addComponent(JDateInicia1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(50, 50, 50)
                                        .addComponent(JDateFinal1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(12, 12, 12)
                                        .addComponent(lblBuscFact, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel48)))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(50, 50, 50)
                                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(311, 311, 311)
                        .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 624, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel46, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel48)
                    .addComponent(jLabel47))
                .addGap(6, 6, 6)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel44)
                            .addComponent(jLabel45))
                        .addGap(4, 4, 4)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JDateInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JDateFinal, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(lblBuscarCosto))))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel49)
                            .addComponent(jLabel50))
                        .addGap(4, 4, 4)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(JDateInicia1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JDateFinal1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblBuscFact))))
                .addGap(12, 12, 12)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 270, Short.MAX_VALUE)
                    .addComponent(panelGrafico, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(185, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("REPORTE", jPanel6);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));

        jLabel55.setFont(new java.awt.Font("Segoe UI Black", 0, 18)); // NOI18N
        jLabel55.setForeground(new java.awt.Color(51, 204, 255));
        jLabel55.setText("HISTORIAL PACIENTE");

        jLabel56.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/historial.png"))); // NOI18N

        jLabel57.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel57.setText("CEDULA");

        jLabel58.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel58.setText("NOMBRE");

        txtNombreHistorial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNombreHistorialKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNombreHistorialKeyReleased(evt);
            }
        });

        txtCedulaHistorial.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCedulaHistorialKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCedulaHistorialKeyTyped(evt);
            }
        });

        jLabel59.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel59.setText("POR FAVOR INGRESAR DATOS A BUSCAR");

        TablaHistorial.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "NOMBRE", "TIPO DOCUMENTO", "NUM_IDENTIFICACION", "SEGURO", "FECHA DE CITA", "COSTO", "FACTURA"
            }
        ));
        TablaHistorial.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablaHistorialMouseClicked(evt);
            }
        });
        jScrollPane5.setViewportView(TablaHistorial);
        if (TablaHistorial.getColumnModel().getColumnCount() > 0) {
            TablaHistorial.getColumnModel().getColumn(0).setPreferredWidth(140);
            TablaHistorial.getColumnModel().getColumn(1).setPreferredWidth(80);
            TablaHistorial.getColumnModel().getColumn(4).setPreferredWidth(55);
            TablaHistorial.getColumnModel().getColumn(5).setPreferredWidth(15);
            TablaHistorial.getColumnModel().getColumn(6).setPreferredWidth(200);
        }

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(297, 297, 297)
                        .addComponent(jLabel58)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtNombreHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, 233, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel57)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCedulaHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(448, 448, 448)
                        .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel55, javax.swing.GroupLayout.PREFERRED_SIZE, 208, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel59)))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(512, 512, 512)
                        .addComponent(jLabel56))
                    .addGroup(jPanel12Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 1125, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(128, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel56)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel55)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 40, Short.MAX_VALUE)
                .addComponent(jLabel59)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel57)
                    .addComponent(jLabel58)
                    .addComponent(txtNombreHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCedulaHistorial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(162, 162, 162))
        );

        jTabbedPane1.addTab("HISTORIAL PACIENTE", jPanel12);

        jPanel15.setBackground(new java.awt.Color(252, 235, 235));

        jLabel72.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/portallab.png"))); // NOI18N

        jLabel73.setFont(new java.awt.Font("Britannic Bold", 0, 18)); // NOI18N
        jLabel73.setText("AGREGAR HALLAZGOS Y RANGO DE EXAMEN");

        jLabel74.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel74.setText("PORTAL PARA AGREGAR Y ADMINISTRAR LOS HALLAZGO Y RANGO DE EXAMEN");

        cobCat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                cobCatMousePressed(evt);
            }
        });
        cobCat.addActionListener(this::cobCatActionPerformed);

        jLabel75.setText("CATEGORIA");

        jLabel76.setText("EXAMEN");

        cobExam.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mousePressed(java.awt.event.MouseEvent evt) {
                cobExamMousePressed(evt);
            }
        });

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel76, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel75, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(cobExam, 0, 212, Short.MAX_VALUE)
                    .addComponent(cobCat, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(84, Short.MAX_VALUE))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel75)
                    .addComponent(cobCat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel76)
                    .addComponent(cobExam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        jLabel77.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel77.setForeground(new java.awt.Color(51, 0, 255));
        jLabel77.setText("SELECCIONE EL CATEGORIA Y EXAMEN A AGREGAR ");

        jLabel79.setText("HALLAZGO");

        txtHallazg.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtHallazgKeyReleased(evt);
            }
        });

        jLabel80.setText("RANGO");

        btnAgrega.setBackground(new java.awt.Color(0, 255, 0));
        btnAgrega.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAgrega.setForeground(new java.awt.Color(255, 255, 255));
        btnAgrega.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Agregar.png"))); // NOI18N
        btnAgrega.setText("AGREGAR");
        btnAgrega.addActionListener(this::btnAgregaActionPerformed);

        btnCance.setBackground(new java.awt.Color(255, 51, 51));
        btnCance.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCance.setForeground(new java.awt.Color(231, 230, 230));
        btnCance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/eliminar.png"))); // NOI18N
        btnCance.setText("CANCELAR");

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel79, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtHallazg, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAgrega))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCance)
                    .addGroup(jPanel17Layout.createSequentialGroup()
                        .addComponent(jLabel80, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtRang, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel79)
                    .addComponent(txtHallazg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel80)
                    .addComponent(txtRang, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnAgrega, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCance, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addGap(0, 12, Short.MAX_VALUE))
        );

        jLabel78.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel78.setForeground(new java.awt.Color(51, 0, 255));
        jLabel78.setText("AGREGAR HALLAZGOS Y RANGO");

        TablaHallz.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "CATEGORIA", "EXAMEN", "HALLAZGO", "RANGO", "ID"
            }
        ));
        TablaHallz.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablaHallzMouseClicked(evt);
            }
        });
        jScrollPane7.setViewportView(TablaHallz);
        if (TablaHallz.getColumnModel().getColumnCount() > 0) {
            TablaHallz.getColumnModel().getColumn(0).setPreferredWidth(140);
            TablaHallz.getColumnModel().getColumn(1).setPreferredWidth(90);
            TablaHallz.getColumnModel().getColumn(3).setPreferredWidth(70);
            TablaHallz.getColumnModel().getColumn(4).setPreferredWidth(10);
        }

        jLabel81.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel81.setText("LISTADO DE HALLAZGO Y RANGO");

        jLabel82.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel82.setText("BUSCAR POR CATEGORIA");

        cobCatBusc.addActionListener(this::cobCatBuscActionPerformed);

        jLabel83.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel83.setText("BUSCAR POR EXAMEN");

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel82)
                    .addComponent(cobCatBusc, javax.swing.GroupLayout.PREFERRED_SIZE, 185, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel83)
                    .addComponent(cobExamBusc, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel82)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cobCatBusc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel83)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cobExamBusc, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jLabel84.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel84.setForeground(new java.awt.Color(51, 0, 255));
        jLabel84.setText("OPCIONES DE FILTRAR BUSQUEDA");

        btnActualizarHallz.setBackground(new java.awt.Color(153, 204, 255));
        btnActualizarHallz.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnActualizarHallz.setForeground(new java.awt.Color(255, 255, 255));
        btnActualizarHallz.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/Actualizar.png"))); // NOI18N
        btnActualizarHallz.setText("ACTUALIZAR");
        btnActualizarHallz.addActionListener(this::btnActualizarHallzActionPerformed);

        jButton5.setBackground(new java.awt.Color(255, 51, 51));
        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/eliminar.png"))); // NOI18N
        jButton5.setText("ELIMINAR");

        btnLimpiar.setBackground(new java.awt.Color(0, 255, 51));
        btnLimpiar.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("LIMPIAR TODOS LOS DATOS");
        btnLimpiar.addActionListener(this::btnLimpiarActionPerformed);

        lblBuscHallz.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblBuscHallz.setForeground(new java.awt.Color(51, 0, 255));
        lblBuscHallz.setText("BUSCAR");
        lblBuscHallz.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        lblBuscHallz.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lblBuscHallzMouseClicked(evt);
            }
        });

        btnTodos.setBackground(new java.awt.Color(153, 255, 204));
        btnTodos.setFont(new java.awt.Font("Bookman Old Style", 1, 12)); // NOI18N
        btnTodos.setText("TODOS LOS HALLAZGOS");
        btnTodos.addActionListener(this::btnTodosActionPerformed);

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGap(87, 87, 87)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel84)
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addGap(10, 10, 10)
                                .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addGap(64, 64, 64)
                                .addComponent(lblBuscHallz, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addGap(33, 33, 33)
                                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel15Layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(btnActualizarHallz)
                                        .addGap(42, 42, 42)
                                        .addComponent(btnLimpiar)
                                        .addGap(42, 42, 42)
                                        .addComponent(jButton5))
                                    .addGroup(jPanel15Layout.createSequentialGroup()
                                        .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 548, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnTodos))))
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addGap(203, 203, 203)
                                .addComponent(jLabel81, javax.swing.GroupLayout.PREFERRED_SIZE, 193, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGap(95, 95, 95)
                        .addComponent(jLabel72)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addGap(120, 120, 120)
                                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel15Layout.createSequentialGroup()
                                        .addGap(56, 56, 56)
                                        .addComponent(jLabel73, javax.swing.GroupLayout.PREFERRED_SIZE, 352, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel74)))
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel15Layout.createSequentialGroup()
                                        .addGap(39, 39, 39)
                                        .addComponent(jLabel77))
                                    .addGroup(jPanel15Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel78)
                                    .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(192, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addComponent(jLabel73, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel74)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel77)
                            .addComponent(jLabel78))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel17, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel72))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addComponent(jLabel81)
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addGap(136, 136, 136)
                                .addComponent(btnTodos)))
                        .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addGap(7, 7, 7)
                                .addComponent(jButton5, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel15Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(btnActualizarHallz, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnLimpiar)))))
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addComponent(jLabel84)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblBuscHallz)))
                .addContainerGap(163, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("ADMINISTRADOR DE HALLAZGOS", jPanel15);

        jPanel13.setBackground(new java.awt.Color(241, 254, 245));

        jLabel62.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/portallab.png"))); // NOI18N

        jLabel63.setFont(new java.awt.Font("Britannic Bold", 0, 18)); // NOI18N
        jLabel63.setText("Historial De Examen");

        txtNombResultados.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtNombResultadosKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtNombResultadosKeyReleased(evt);
            }
        });

        jLabel64.setText("NOMBRE PACIENTE");

        jLabel65.setText("CEDULA");

        txtCedulaHist.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                txtCedulaHistKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                txtCedulaHistKeyTyped(evt);
            }
        });

        jLabel66.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        jLabel66.setText("PORTAL PARA AGREGAR LOS RESULTADOS A PACIENTES");

        jLabel67.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel67.setText("POR FAVOR AGREGAR EL NOMBRE PACIENTE O CEDULA PARA BUSCAR PACIENTE");

        TablaResultados.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID_EXAM", "NOMBRE PACIENTE", "DOCUMENTO", "IDENTIFICACION", "EXAMEN", "COLECCION", "VALIDACION"
            }
        ));
        TablaResultados.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablaResultadosMouseClicked(evt);
            }
        });
        jScrollPane6.setViewportView(TablaResultados);
        if (TablaResultados.getColumnModel().getColumnCount() > 0) {
            TablaResultados.getColumnModel().getColumn(0).setPreferredWidth(10);
            TablaResultados.getColumnModel().getColumn(1).setPreferredWidth(120);
            TablaResultados.getColumnModel().getColumn(2).setPreferredWidth(80);
            TablaResultados.getColumnModel().getColumn(3).setPreferredWidth(70);
            TablaResultados.getColumnModel().getColumn(5).setPreferredWidth(70);
            TablaResultados.getColumnModel().getColumn(6).setPreferredWidth(50);
        }

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGap(416, 416, 416)
                        .addComponent(jLabel62)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel66)
                            .addGroup(jPanel13Layout.createSequentialGroup()
                                .addGap(73, 73, 73)
                                .addComponent(jLabel63, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGap(16, 16, 16)
                        .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 1179, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel13Layout.createSequentialGroup()
                                .addComponent(jLabel65, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtCedulaHist, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jLabel64, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNombResultados, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jLabel67))))
                .addContainerGap(79, Short.MAX_VALUE))
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addGap(81, 81, 81)
                        .addComponent(jLabel63)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel66))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel62)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel67)
                .addGap(20, 20, 20)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNombResultados, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel64)
                    .addComponent(jLabel65)
                    .addComponent(txtCedulaHist, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane6, javax.swing.GroupLayout.PREFERRED_SIZE, 283, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(178, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("AGREGAR RESULTADOS", jPanel13);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/lab (2).png"))); // NOI18N

        jLabel2.setFont(new java.awt.Font("Gill Sans MT", 1, 12)); // NOI18N
        jLabel2.setText("LABORATORIO");

        jLabel3.setFont(new java.awt.Font("Gill Sans MT", 1, 12)); // NOI18N
        jLabel3.setText("FERNANDEZ ROQUE");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 137, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel3))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1274, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(2544, 2544, 2544))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 125, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jTabbedPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 706, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
private void LimpiarPaciente()
{
     txtNombrePac.setText("");
        jDateChooser1.setDate(null);
        txtEdad.setText("");
        cobSexo.setSelectedIndex(0);
        combIdentificacionPac.setSelectedIndex(0);
        txtIdentificacionPac.setText("");
        txtSeguro.setText("");
        txtTelefono.setText("");
        txtDireccionPac.setText("");
}
private void LlenarPacientes()
{
    List<Pacientes> listPat = patDao.ListarPacientes();
   DefaultTableModel modelo = (DefaultTableModel)TablaPaciente.getModel();
   modelo.setRowCount(0);
   
    Object[] fila = new Object[10];
    for(Pacientes p: listPat)
    {
        fila[0] = p.getTipo_identificacion();
        fila[1] = p.getNum_identificacion();
        fila[2] = p.getNombre_paciente();
        fila[3] = p.getSexo();
        fila[4] = p.getFecha();
        fila[5] = p.getEdad();
        fila[6] = p.getSeguro();
        fila[7] = p.getTelefono();
        fila[8] = p.getDireccion();
        modelo.addRow(fila);
        
        
    }
    
}
    private void jTabbedPane1StateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_jTabbedPane1StateChanged
        // TODO add your handling code here:
        int index = jTabbedPane1.getSelectedIndex();
        if(index==1)
        {
            if(combIdentificacion.getSelectedIndex()==-1)
            {
                combIdentificacion.requestFocus();
                combIdentificacion.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.RED, 2));
            }

        }
    }//GEN-LAST:event_jTabbedPane1StateChanged

    private void TablaFacturaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablaFacturaMouseClicked
        // TODO add your handling code here:
        int fila = TablaFactura.getSelectedRow();
        if (fila != -1) {
            Object valor = TablaFactura.getValueAt(fila, 1); // columna 1 = PDF
            if (valor != null) {
                String nombreArchivo = valor.toString();
                String rutaArchivo = "C:\\Lab_FernandezRoque\\Citas\\";
                File archivo = new File(rutaArchivo + nombreArchivo);

                if (archivo.exists()) {
                    try {
                        Desktop.getDesktop().open(archivo);
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "No se pudo abrir el PDF: " + e.getMessage());
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "El archivo no existe en la carpeta de reportes.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "La cita seleccionada no tiene PDF registrado.");
            }
        }
    }//GEN-LAST:event_TablaFacturaMouseClicked

    private void lblBuscFactMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBuscFactMouseClicked
        // TODO add your handling code here:
        Date inicioDat = JDateInicia1.getDate();
        Date finDat = JDateFinal1.getDate();

        if (inicioDat == null || finDat == null) {
            JOptionPane.showMessageDialog(null, "Debes seleccionar ambas fechas.");
            return;
        }

        LocalDate fechaInicio = inicioDat.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate fechaFin = finDat.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();

        List<Citas> facturas = citDao.BuscarFacturasPorFecha(fechaInicio, fechaFin);

        DefaultTableModel modelo = (DefaultTableModel) TablaFactura.getModel();
        modelo.setRowCount(0); // limpiar tabla

        Object[] filas = new Object[2];
        for (Citas f : facturas) {
            filas[0] = f.getFecha();
            filas[1] = f.getRutapdf();
            modelo.addRow(filas);
        }
    }//GEN-LAST:event_lblBuscFactMouseClicked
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

    private void lblBuscarCostoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBuscarCostoMouseClicked
        // TODO add your handling code here:

        Date inicioDat = JDateInicio.getDate();
        Date finDat = JDateFinal.getDate();

        LocalDate fechaInicio = null;
        LocalDate fechaFin = null;

        if (inicioDat != null && finDat != null) {
            fechaInicio = inicioDat.toInstant()
            .atZone(ZoneId.systemDefault())
            .toLocalDate();

            fechaFin = finDat.toInstant()
            .atZone(ZoneId.systemDefault())
            .toLocalDate();

        } else {
            JOptionPane.showMessageDialog(null, "Debes seleccionar ambas fechas.");
            return; // salir si no hay fechas
        }
        Map<String, Double> datos = citDao.ListarCostosPorMes(fechaInicio, fechaFin);

        if (!datos.isEmpty()) {
            DefaultPieDataset dataset = new DefaultPieDataset();

            for (Map.Entry<String, Double> entry : datos.entrySet()) {
                dataset.setValue(entry.getKey(), entry.getValue());
            }

            JFreeChart graficoPastel = ChartFactory.createPieChart(
                "Ingresos por Mes",
                dataset,
                true,   // leyenda
                true,   // tooltips
                false   // urls
            );

            ChartPanel chartPanel = new ChartPanel(graficoPastel);
            chartPanel.setPreferredSize(new java.awt.Dimension(500,270));
            panelGrafico.setLayout(new java.awt.BorderLayout());
            panelGrafico.removeAll(); // limpiar gráfico anterior
            panelGrafico.add(chartPanel, java.awt.BorderLayout.CENTER);
            panelGrafico.validate();
        } else {
            JOptionPane.showMessageDialog(null, "No hay datos en el rango seleccionado.");
        }

    }//GEN-LAST:event_lblBuscarCostoMouseClicked

    private void btnEliminarTodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarTodActionPerformed
        // TODO add your handling code here:
        int confirmacion = JOptionPane.showConfirmDialog(null,"DESEAS ELIMINAR EXAMEN "+txtNombreAdm.getText()+" ?","ELIMINAR EXAMEN",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
        if(confirmacion==JOptionPane.YES_OPTION)
        {
            if (exDao.EliminarExamenes())
            {
                JOptionPane.showMessageDialog(null,"TODOS LOS EXAMENES HAN SIDO ELIMINADOS");
                LimpiarTablaExam();
                LiimpiarExamen();
            }
        }
        else
        {
            JOptionPane.showMessageDialog(null,"EXAMEN NO FUE ELIMINADO");
            return;
        }

    }//GEN-LAST:event_btnEliminarTodActionPerformed

    private void btnListaExamenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListaExamenActionPerformed
        // TODO add your handling code here:
        LlenarExamen();

    }//GEN-LAST:event_btnListaExamenActionPerformed

    private void cobCategoriaMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cobCategoriaMousePressed
        // TODO add your handling code here:
        LlenarCobCategoria();
    }//GEN-LAST:event_cobCategoriaMousePressed
        //Esto permite copiar y pegar en los JtextField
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
    private void btnActCatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActCatActionPerformed
        // TODO add your handling code here:

        if(!"".equals(txtCategoriaAdm.getText())&&!"".equals(txtNombreAdm.getText())&&!"".equals(txtCostoAdm.getText())&&!"".equals(txtIDexamen.getText()))
        {

            if(TablaExamen.getSelectedRow()==-1)
            {
                JOptionPane.showMessageDialog(null, "Seleccione el examen a actualizar","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            }
            int fila = TablaExamen.getSelectedRow();
            String categoriaAnt = TablaExamen.getValueAt(fila,1).toString();
            String categoriaNuev = txtCategoriaAdm.getText();

            int confirmacion = JOptionPane.showConfirmDialog(null,"Desea actualizar categoria: "+ categoriaAnt +" por "+categoriaNuev+" ?","ACTUALIZAR CATEGORIA",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if(confirmacion==JOptionPane.YES_OPTION)
            {
                if(exDao.ActualizarCategoria(categoriaAnt, categoriaNuev))
                {
                    JOptionPane.showMessageDialog(null,"CATEGORIA ACTUALIZADA");

                    cobCategoria.removeAllItems();
                    Object seleccionado = cobCategoria.getSelectedItem();
                    if(seleccionado == null)
                    {
                        cobCategoria.addItem("");
                        LlenarCobCategoria();
                        //LlenarExamen();
                        DefaultTableModel modelo = (DefaultTableModel)TablaExamen.getModel();
                        modelo.setRowCount(0);
                        LiimpiarExamen();
                    }

                }
            }
        }
        else
        {
            JOptionPane.showMessageDialog(null, "HAY CAMPOS VACIOS");
        }
    }//GEN-LAST:event_btnActCatActionPerformed

    private void txtCategoriaAdmKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCategoriaAdmKeyReleased
        // TODO add your handling code here:

        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtCategoriaAdm.getCaretPosition(); // guardar posición
        String texto = txtCategoriaAdm.getText().toUpperCase();
        txtCategoriaAdm.setText(texto);
        // Restaurar posición sin salirse del rango
        txtCategoriaAdm.setCaretPosition(Math.min(pos, texto.length()));

    }//GEN-LAST:event_txtCategoriaAdmKeyReleased

    private void btnActualizarAdmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarAdmActionPerformed
        // TODO add your handling code here:
        if(!"".equals(txtCategoriaAdm.getText())&&!"".equals(txtNombreAdm.getText())&&!"".equals(txtCostoAdm.getText())&&!"".equals(txtIDexamen.getText()))
        {
            if(TablaExamen.getSelectedRow()==-1)
            {
                JOptionPane.showMessageDialog(null, "Seleccione el examen a actualizar","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            }
            int confirmacion = JOptionPane.showConfirmDialog(null,"DESEAS ACTUALIZAR "+txtNombreAdm.getText()+" ?","ACTUALIZAR EXAMEN",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if(confirmacion==JOptionPane.YES_OPTION)
            {
                ex.setId_examen(Integer.parseInt(txtIDexamen.getText()));
                ex.setCategoria(txtCategoriaAdm.getText());
                ex.setNombre(txtNombreAdm.getText());
                ex.setCosto(Integer.parseInt(txtCostoAdm.getText()));
                if (exDao.ActualizarExamen(ex))
                {
                    JOptionPane.showMessageDialog(null,"EXAMEN "+txtNombreAdm.getText()+" ACTUALIZADO");
                    LiimpiarExamen();

                    DefaultTableModel modelo = (DefaultTableModel)TablaExamen.getModel();
                    modelo.setRowCount(0);

                    Object[] fila = new Object[4];

                    fila[0] = ex.getId_examen();
                    fila[1] = ex.getCategoria();
                    fila[2] = ex.getNombre();
                    fila[3] = ex.getCosto();
                    modelo.addRow(fila);
                }
                LlenarCobCategoria();
            }
            else
            {
                JOptionPane.showMessageDialog(null,"EXAMEN NO FUE ELIMINADO");
                return;
            }

        }
        else
        {
            JOptionPane.showMessageDialog(null,"EXISTEN DATOS VACIOS");
        }
    }//GEN-LAST:event_btnActualizarAdmActionPerformed

    private void btnEliminarAdmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarAdmActionPerformed

        // TODO add your handling code here:
        if(!"".equals(txtCategoriaAdm.getText())&&!"".equals(txtNombreAdm.getText())&&!"".equals(txtCostoAdm.getText())&&!"".equals(txtIDexamen.getText()))
        {
            if(TablaExamen.getSelectedRow()==-1)
            {
                JOptionPane.showMessageDialog(null, "Seleccione el examen a eliminar","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            }
            int confirmacion = JOptionPane.showConfirmDialog(null,"DESEAS ELIMINAR EXAMEN "+txtNombreAdm.getText()+" ?","ELIMINAR EXAMEN",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if(confirmacion==JOptionPane.YES_OPTION)
            {
                int fila = TablaExamen.getSelectedRow();
                int id = Integer.parseInt(TablaExamen.getValueAt(fila,0).toString());
                if (exDao.EliminarExamen(id))
                {
                    JOptionPane.showMessageDialog(null,"EXAMEN "+txtNombreAdm.getText()+" ELIMINADO");
                    LimpiarTablaExam();
                    LiimpiarExamen();
                    LlenarCobCategoria();
                }
            }
            else
            {
                JOptionPane.showMessageDialog(null,"EXAMEN NO FUE ELIMINADO");
                return;
            }

        }
        else
        {
            JOptionPane.showMessageDialog(null,"EXISTEN DATOS VACIOS");
        }

    }//GEN-LAST:event_btnEliminarAdmActionPerformed

    private void btnAgregarAdmActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarAdmActionPerformed
        // TODO add your handling code here:
        if(!"".equals(txtCategoriaAdm.getText())&&!"".equals(txtNombreAdm.getText())&&!"".equals(txtCostoAdm.getText()))
        {
            int ultimoID = exDao.UltimoID()+1;
            ex.setId_examen(ultimoID);
            ex.setCategoria(txtCategoriaAdm.getText());
            ex.setNombre(txtNombreAdm.getText());
            ex.setCosto(Integer.parseInt(txtCostoAdm.getText()));

            if(exDao.RegistrarExamen(ex))
            {

                JOptionPane.showMessageDialog(null, "EXAMEN REGISTRADO SATISFACTORIAMENTE");
                DefaultTableModel modelo =(DefaultTableModel)TablaExamen.getModel();
                modelo.setRowCount(0);
                Object[] fila = new Object[4];
                fila[0] = ex.getId_examen();
                fila[1] = ex.getCategoria();
                fila[2] = ex.getNombre();
                fila[3] = ex.getCosto();
                modelo.addRow(fila);
                LiimpiarExamen();
                LlenarCobCategoria();
            }
            else
            {
                return;
            }

        }
        else
        {
            JOptionPane.showMessageDialog(null, "DATOS EN BLANCO","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            return;
        }

    }//GEN-LAST:event_btnAgregarAdmActionPerformed

    private void txtCostoAdmKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCostoAdmKeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();
        if(!Character.isDigit(c))
        {
            evt.consume();
        }
    }//GEN-LAST:event_txtCostoAdmKeyTyped

    private void txtNombreAdmKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreAdmKeyReleased
        // TODO add your handling code here:
        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtNombreAdm.getCaretPosition(); // guardar posición
        String texto = txtNombreAdm.getText().toUpperCase();
        txtNombreAdm.setText(texto);
        // Restaurar posición sin salirse del rango
        txtNombreAdm.setCaretPosition(Math.min(pos, texto.length()));

    }//GEN-LAST:event_txtNombreAdmKeyReleased

    private void TablaExamenMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablaExamenMouseClicked
        // TODO add your handling code here:
        int fila = TablaExamen.getSelectedRow();
        txtIDexamen.setText(TablaExamen.getValueAt(fila, 0).toString());
        txtCategoriaAdm.setText(TablaExamen.getValueAt(fila,1).toString());
        txtNombreAdm.setText(TablaExamen.getValueAt(fila,2).toString());
        txtCostoAdm.setText(TablaExamen.getValueAt(fila, 3).toString());
    }//GEN-LAST:event_TablaExamenMouseClicked

    private void btnCheckOutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCheckOutActionPerformed
        // TODO add your handling code here:
        int fila = TablaLaboratorio.getRowCount();

        if (!"".equals(txtIdentificacionLab.getText()) &&
            !"".equals(txtNombreLab.getText()) &&
            !"".equals(txtEdadLab.getText()) &&
            !"".equals(cobSexoLab.getSelectedItem().toString()) &&
            !"".equals(combIdentificacion.getSelectedItem().toString())&&
            fila > 0)
        {
            // Registrar Cita
            // CORRECTO - así debe quedar
cit.setNum_identificacion(txtIdentificacionLab.getText().trim());
cit.setTipo_identificacion(combIdentificacion.getSelectedItem().toString());
cit.setNombre_paciente(txtNombreLab.getText().trim());
cit.setCosto((int)cifraTotal);
cit.setSeguro(txtSeguroLab.getText().trim());
String fechaHora = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

cit.setFecha(fechaHora);

//Registrar datos en Resultado
DefaultTableModel modelo = (DefaultTableModel)TablaLaboratorio.getModel();

for(int i = 0; i < modelo.getRowCount();i++)
{
    result.setNombre_paciente(txtNombreLab.getText().trim());
    result.setTipo_identificacion(combIdentificacion.getSelectedItem().toString());
    result.setNum_identificacion(txtIdentificacionLab.getText().trim());
    result.setExamen(TablaLaboratorio.getValueAt(i,1).toString());
    result.setCostxexamen(Double.parseDouble(TablaLaboratorio.getValueAt(i, 3).toString()));
    String ahora = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    result.setFecha_coleccion(String.valueOf(ahora));
    result.setFecha_validacion("PENDIENTE");
    result.setDoctor("PENDIENTE");
    result.setOrigen("PENDIENTE");
    if(resultDao.RegistrarResultado(result))
    {
        System.out.println("EXAMENES AGREGADOS EN LA TABLA RESULTADOS");
    }
    else
    {
        System.out.println("EXAMENES NO FUERON AGREGADOS EN LA TABLA RESULTADOS");
        return;
    }
    
}

String fecha = java.time.LocalDate.now().toString();
String paciente = txtNombreLab.getText().trim();
String basePath = "C:\\Lab_FernandezRoque\\Citas\\";
File carpeta = new File(basePath);
if (!carpeta.exists()) {
    carpeta.mkdirs();
}
int numero_cita = citDao.UltimoID()+1;    // ← DESPUÉS obtener ID
String nombreArchivo = "Cita_" + numero_cita + "_" + paciente.replace(" ", "_") + "_" + fecha + ".pdf";
String rutaArchivo = basePath + nombreArchivo;
cit.setRutapdf(nombreArchivo);
String doctor = txtDoctorLab.getText().trim();
String origen = txtOrigenLab.getText().trim();
cit.setDcotor(doctor);
cit.setOrigen(origen);
citDao.RegistrarCita(cit);              // ← PRIMERO registrar
JOptionPane.showMessageDialog(null,"Cita completada satisfactoriamente");
generarPDF(TablaLaboratorio, rutaArchivo, paciente,doctor,origen);

txtIdentificacionLab.setText("");
combIdentificacion.setSelectedIndex(0);
txtNombreLab.setText("");
txtEdadLab.setText("");
cobSexoLab.setSelectedIndex(0);
txtSeguroLab.setText("");
modelo.setRowCount(0);
cifraTotal = 0;
lblCifraTotal.setText("0.0");
txtDoctorLab.setText("");
txtOrigenLab.setText("");
txtCelLab.setText("");
            
        } else {
            JOptionPane.showMessageDialog(null,
                "No se puede registrar la Cita:\nAsegúrese de llenar los campos requeridos",
                "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnCheckOutActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        if(TablaLaboratorio.getRowCount()!=0)
        {

            int confirmacion = JOptionPane.showConfirmDialog(null,"Desea eliminar todos los examenes en la Tabla?","ELIMINACION",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);

            if(confirmacion==JOptionPane.YES_OPTION)
            {

                DefaultTableModel modelo = (DefaultTableModel)TablaLaboratorio.getModel();
                modelo.setRowCount(0);
                JOptionPane.showMessageDialog(null, "Examenes fueron eliminados");
                cifraTotal = 0.0;
                lblCifraTotal.setText("0.0");
            }

        }
        else
        {
            JOptionPane.showMessageDialog(null, "NO HAY REGISTRO A ELIMINAR");
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        int fila = TablaLaboratorio.getSelectedRow();
        if (fila >= 0) {
            String examen = TablaLaboratorio.getValueAt(fila,1).toString();
            String valorStr = String.valueOf(TablaLaboratorio.getValueAt(fila,3));

            double valorEliminar;
            try {
                valorEliminar = Double.parseDouble(valorStr);
            } catch(NumberFormatException e) {
                JOptionPane.showMessageDialog(null,"Error: el costo no es válido");
                return;
            }

            int confirmacion = JOptionPane.showConfirmDialog(
                null,
                "¿Desea eliminar el examen " + examen + " con costo " + valorEliminar + "?",
                "ELIMINACIÓN",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
            );

            if (confirmacion == JOptionPane.YES_OPTION) {
                DefaultTableModel modelo = (DefaultTableModel) TablaLaboratorio.getModel();
                modelo.removeRow(fila);

                cifraTotal -= valorEliminar;
                lblCifraTotal.setText(String.valueOf(cifraTotal));

                JOptionPane.showMessageDialog(null, "Examen " + examen + " fue eliminado");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Seleccione una fila");
        }

    }//GEN-LAST:event_jButton1ActionPerformed

    private void txtCoberturaKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCoberturaKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode()==KeyEvent.VK_ENTER)
        {
            if(!cobCategoriaLab.getSelectedItem().toString().equals("")&&!cobExamenLab.getSelectedItem().toString().equals("")&&
                !"".equals(txtCosto.getText())&&!"".equals(txtCantidadLab.getText())&&!"".equals(txtCobertura.getText())&&!cobCategoriaLab.getSelectedItem().toString().equals("SELECCIONE CATEGORIA")
                &&!cobExamenLab.getSelectedItem().toString().equals("SELECCIONE EXAMEN"))
            {
                int costo = Integer.parseInt(txtCosto.getText());
                int cantidad = Integer.parseInt(txtCantidadLab.getText());
                int cobertura = Integer.parseInt(txtCobertura.getText());

                costo *= cantidad;
                int total = costo - cobertura;
                lblTotal.setText(String.valueOf(total));
                JOptionPane.showMessageDialog(null,"Hacer click en agregar");
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Por favor ingresar los datos que faltan");
            }
        }
    }//GEN-LAST:event_txtCoberturaKeyPressed

    private void btnAgregarLabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarLabActionPerformed
        // TODO add your handling code here:
        if(!cobCategoriaLab.getSelectedItem().toString().equals("")&&!cobExamenLab.getSelectedItem().toString().equals("")&&
            !"".equals(txtCosto.getText())&&!"".equals(txtCantidadLab.getText())&&!"".equals(txtCobertura.getText())&&!cobCategoriaLab.getSelectedItem().toString().equals("SELECCIONE CATEGORIA")
            &&!cobExamenLab.getSelectedItem().toString().equals("SELECCIONE EXAMEN"))
        {
            //CALCULAR COSTO DE EXAMENES
            int precio = Integer.parseInt(txtCosto.getText());
            int cantidad  = Integer.parseInt(txtCantidadLab.getText());
            int cobertura = Integer.parseInt(txtCobertura.getText());
            double totalEx;
            precio = precio * cantidad;
            totalEx = precio - cobertura;
            lblTotal.setText(String.valueOf(totalEx));
            DefaultTableModel modelo = (DefaultTableModel)TablaLaboratorio.getModel();

            Object[] fila = new Object[4];
            String examen = cobExamenLab.getSelectedItem().toString();
            for(int i = 0; i < modelo.getRowCount();i++)
            {

                if(examen.equals(modelo.getValueAt(i,1).toString()))
                {
                    JOptionPane.showMessageDialog(null,"Examen "+cobExamenLab.getSelectedItem().toString()+"\n Ya esta registrado");
                    return;
                }

            }
            fila[0] = cobCategoriaLab.getSelectedItem().toString();
            fila[1] = cobExamenLab.getSelectedItem().toString();
            fila[2] = txtCantidadLab.getText();
            fila[3] = lblTotal.getText();
            modelo.addRow(fila);

            double valorCeldas = 0;
            for(int i = 0; i < modelo.getRowCount();i++)
            {
                String valorStr = (String.valueOf(modelo.getValueAt(i,3).toString()));
                double valor = Double.parseDouble(valorStr);
                valorCeldas = valorCeldas + valor;
            }
            cifraTotal = valorCeldas;
            lblCifraTotal.setText(String.valueOf(cifraTotal));
            LimpiarLab();
        }
        else
        {
            JOptionPane.showMessageDialog(null,"Faltan datos. Revisar los datos");
        }
    }//GEN-LAST:event_btnAgregarLabActionPerformed

    private void txtCantidadLabKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCantidadLabKeyPressed
        // TODO add your handling code here:

        if(evt.getKeyCode()==KeyEvent.VK_ENTER)
        {
            if(!cobCategoriaLab.getSelectedItem().toString().equals("")&&!cobExamenLab.getSelectedItem().toString().equals("")&&
                !"".equals(txtCosto.getText())&&!"".equals(txtCantidadLab.getText())&&!cobCategoriaLab.getSelectedItem().toString().equals("SELECCIONE CATEGORIA")
                &&!cobExamenLab.getSelectedItem().toString().equals("SELECCIONE EXAMEN"))
            {
                int costo = Integer.parseInt(txtCosto.getText());
                int cantidad = Integer.parseInt(txtCantidadLab.getText());
                int resultado = costo * cantidad;
                lblTotal.setText(String.valueOf(resultado));
                txtCobertura.requestFocus();
                txtCobertura.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.RED, 2));
            }
            else
            {
                JOptionPane.showMessageDialog(null,"Por favor ingresar los datos requeridos","ALERTA",JOptionPane.WARNING_MESSAGE);
            }

        }
    }//GEN-LAST:event_txtCantidadLabKeyPressed

    private void cobExamenLabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cobExamenLabActionPerformed
        // TODO add your handling code here:
        Object seleccionado = cobExamenLab.getSelectedItem();
        if (seleccionado == null || seleccionado.toString().equals("SELECCIONE EXAMEN")) {
            return; // no hacer nada si está vacío o es el ítem inicial
        }
        String examen = seleccionado.toString();

        txtCosto.setText(String.valueOf(exDao.LlenarCobCosto(examen)));
        int costo = Integer.parseInt(txtCosto.getText());
        txtCantidadLab.requestFocus();
        //Para colocar un borde rojo al txtCantidadLab cuando se le de enter al txtCosto
        txtCantidadLab.setBorder(javax.swing.BorderFactory.createLineBorder(java.awt.Color.RED, 2));
        if(costo <= 0 )
        {
            JOptionPane.showMessageDialog(null,"Error con el precio del examen");
        }

    }//GEN-LAST:event_cobExamenLabActionPerformed

    private void cobCategoriaLabActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cobCategoriaLabActionPerformed
        // TODO add your handling code here:

        Object seleccionado = cobCategoriaLab.getSelectedItem();
        if (seleccionado != null && !seleccionado.toString().equals("SELECCIONE CATEGORIA")) {
            String categoria = seleccionado.toString();
            LlenarCobExLab(categoria); // delega la carga aquí
        }
        else
        {
            cobCategoriaLab.setSelectedItem("");
        }
    }//GEN-LAST:event_cobCategoriaLabActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        // TODO add your handling code here:
        txtNombrePac.setText("");
        jDateChooser1.setDate(null);
        txtEdad.setText("");
        cobSexo.setSelectedIndex(0);
        combIdentificacionPac.setSelectedIndex(0);
        txtIdentificacionPac.setText("");
       cobSexoLab.setSelectedIndex(0);
        txtTelefono.setText("");
        txtDireccionPac.setText("");
        LimpiarPaciente();
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        // TODO add your handling code here:
        if(!"".equals(txtIdentificacionPac.getText())&&!"".equals(txtNombrePac.getText())&&cobSexo!=null
            && jDateChooser1 != null && !"".equals(txtTelefono.getText())&&!"".equals(txtDireccionPac.getText())&&!"".equals(txtSeguro.getText())
            &&!cobSexo.getSelectedItem().toString().equals("ESCOGER SEXO") &&!combIdentificacionPac.getSelectedItem().toString().equals("Seleccione identificacion"))
        {
            pat.setNum_identificacion(txtIdentificacionPac.getText());
            pat.setTipo_identificacion(combIdentificacionPac.getSelectedItem().toString());
            pat.setNombre_paciente(txtNombrePac.getText());
            pat.setSexo(cobSexo.getSelectedItem().toString());
            pat.setEdad(Integer.parseInt(txtEdad.getText()));
            pat.setFecha(jDateChooser1.getDate()
                .toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate());
            pat.setTelefono(txtTelefono.getText());
            pat.setDireccion(txtDireccionPac.getText());
            pat.setSeguro(txtSeguro.getText());
            
            if(combIdentificacion.getSelectedItem().toString().equals("CEDULA")||
              combIdentificacion.getSelectedItem().toString().equals("PASAPORTE"))
            {
                          String num_identificacion = txtIdentificacionPac.getText();
            List<Pacientes> listaCedulas = patDao.VerificarCedula();
            for(Pacientes p : listaCedulas)
            {
                if(p.getNum_identificacion().equals(num_identificacion))
                {
                    int confirmacion = JOptionPane.showConfirmDialog(null,"Ya el paciente con esta IDENTIFICACION esta registrado\n"+
                        "Deseas registrar la cita?","ALERTA",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
                    if(confirmacion==JOptionPane.YES_OPTION)
                    {
                        jTabbedPane1.setSelectedIndex(1);
                        
                    }
                    return;
                }
            }  
            }

            if(patDao.RegistrarPacientes(pat))
            {
                JOptionPane.showMessageDialog(null,"PACIENTE REGISTRADO");

                DefaultTableModel modelo = (DefaultTableModel)TablaPaciente.getModel();
                modelo.setRowCount(0);
                Object[] fila = new Object[9];
                fila[0] = pat.getTipo_identificacion();
                fila[1] = pat.getNum_identificacion();
                fila[2] = pat.getNombre_paciente();
                fila[3] = pat.getSexo();
                fila[4] = pat.getFecha();
                fila[5] = pat.getEdad();
                fila[6] = pat.getSeguro();
                fila[7] = pat.getTelefono();
                fila[8] = pat.getDireccion();
                modelo.addRow(fila);

                LimpiarPaciente();
            }

        }
        else
        {
            JOptionPane.showMessageDialog(null, "FALTAN DATOS");
            return;
        }

    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void txtDireccionPacKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDireccionPacKeyReleased
        // TODO add your handling code here:
        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtDireccionPac.getCaretPosition(); // guardar posición
        String texto = txtDireccionPac.getText().toUpperCase();
        txtDireccionPac.setText(texto);
        // Restaurar posición sin salirse del rango
        txtDireccionPac.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtDireccionPacKeyReleased

    private void txtSeguroKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSeguroKeyReleased
        // TODO add your handling code here:
        // Ignorar teclas de navegación y control
        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtSeguro.getCaretPosition(); // guardar posición
        String texto = txtSeguro.getText().toUpperCase();
        txtSeguro.setText(texto);
        // Restaurar posición sin salirse del rango
        txtSeguro.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtSeguroKeyReleased

    private void jDateChooser1PropertyChange(java.beans.PropertyChangeEvent evt) {//GEN-FIRST:event_jDateChooser1PropertyChange
        // TODO add your handling code here:
        if (jDateChooser1.getDate() != null) {
            LocalDate fechaNac = jDateChooser1.getDate()
            .toInstant()
            .atZone(ZoneId.systemDefault())
            .toLocalDate();

            int edad = java.time.Period.between(fechaNac, LocalDate.now()).getYears();
            txtEdad.setText(String.valueOf(edad));
        }
    }//GEN-LAST:event_jDateChooser1PropertyChange

    private void txtEdadKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtEdadKeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();
        if(!Character.isDigit(c))
        {
            evt.consume();
        }
    }//GEN-LAST:event_txtEdadKeyTyped

    private void txtNombrePacKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombrePacKeyReleased
        // TODO add your handling code here:
        // Ignorar teclas de navegación y control
        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtNombrePac.getCaretPosition(); // guardar posición
        String texto = txtNombrePac.getText().toUpperCase();
        txtNombrePac.setText(texto);
        // Restaurar posición sin salirse del rango
        txtNombrePac.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtNombrePacKeyReleased

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        DefaultTableModel modelo = (DefaultTableModel)TablaPaciente.getModel();
        modelo.setRowCount(0);
        LimpiarPaciente();
    }//GEN-LAST:event_jButton4ActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        if(!"".equals(txtIdentificacionPac.getText())&&!"".equals(txtNombrePac.getText())&&cobSexo!=null
            && jDateChooser1 != null && !"".equals(txtTelefono.getText())&&!"".equals(txtDireccionPac.getText())&&!"".equals(txtSeguro.getText()))
        {
            if(TablaPaciente.getSelectedRow()==-1)
            {
                JOptionPane.showMessageDialog(null, "Seleccione la fila a actualizar","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirmacion = JOptionPane.showConfirmDialog(null,"DESEA ELIMINAR PACIENTE?","ELIMINACION",JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);

            if(confirmacion==JOptionPane.YES_OPTION)
            {
                String cedula = txtIdentificacionPac.getText();
                if(patDao.EliminarPacientes(cedula))
                {
                    JOptionPane.showMessageDialog(null,"PACIENTE ELIMINADO");
                    DefaultTableModel modelo = (DefaultTableModel)TablaPaciente.getModel();
                    modelo.setRowCount(0);
                    LimpiarPaciente();
                }

            }
            else
            {
                return;
            }

        }
        else
        {
            JOptionPane.showMessageDialog(null, "FALTAN DATOS");
            return;
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnActualizarPacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarPacActionPerformed
        // TODO add your handling code here:
        if(!"".equals(txtIdentificacionPac.getText())&&!"".equals(txtNombrePac.getText())&&cobSexo!=null
            &&jDateChooser1 != null && !"".equals(txtTelefono.getText())&&!"".equals(txtDireccionPac.getText())&&!"".equals(txtSeguro.getText()))
        {
            if(TablaPaciente.getSelectedRow()==-1)
            {
                JOptionPane.showMessageDialog(null, "Seleccione la fila a actualizar","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
                return;
            }
            int fila = TablaPaciente.getSelectedRow();
            String cedulaAntigua = TablaPaciente.getValueAt(fila, 1).toString();
            pat.setNum_identificacion(txtIdentificacionPac.getText());
            pat.setTipo_identificacion(combIdentificacionPac.getSelectedItem().toString());
            pat.setNombre_paciente(txtNombrePac.getText());
            pat.setSexo(cobSexo.getSelectedItem().toString());
            pat.setFecha(jDateChooser1.getDate()
                .toInstant()
                .atZone(ZoneId.systemDefault()).toLocalDate());
            pat.setTelefono(txtTelefono.getText());
            pat.setDireccion(txtDireccionPac.getText());
            pat.setEdad(Integer.parseInt(txtEdad.getText()));
            pat.setSeguro(txtSeguro.getText());
            if(patDao.ActualizarPaciente(pat,cedulaAntigua))
            {
                JOptionPane.showMessageDialog(null,"PACIENTE ACTUALIZADO");

                DefaultTableModel modelo = (DefaultTableModel)TablaPaciente.getModel();
                modelo.setRowCount(0);
                Object[] filas = new Object[9];
                filas[0] = pat.getTipo_identificacion();
                filas[1] = pat.getNum_identificacion();
                filas[2] = pat.getNombre_paciente();
                filas[3] = pat.getSexo();
                filas[4] = pat.getFecha();
                filas[5] = pat.getEdad();
                filas[6] = pat.getSeguro();
                filas[7] = pat.getTelefono();
                filas[8] = pat.getDireccion();
                modelo.addRow(filas);
            }

        }
        else
        {
            JOptionPane.showMessageDialog(null, "FALTAN DATOS");
            return;
        }

    }//GEN-LAST:event_btnActualizarPacActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        // TODO add your handling code here:
        LlenarPacientes();
        if(TablaPaciente.getRowCount()==0)
        {
            JOptionPane.showMessageDialog(null, "No hay Pacientes registrados");
        }
    }//GEN-LAST:event_jButton8ActionPerformed

    private void txtCedulaBusKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCedulaBusKeyTyped
        // TODO add your handling code here:
        char c = evt.getKeyChar();
        if(!Character.isDigit(c))
        {
            evt.consume(); // evita que se escriba si no es número
        }
    }//GEN-LAST:event_txtCedulaBusKeyTyped

    private void txtCedulaBusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCedulaBusKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode()==evt.VK_ENTER)
        {
            String cedula = txtCedulaBus.getText();
           pat = patDao.BuscarPacientesxCedula(cedula);
           

            DefaultTableModel modelo = (DefaultTableModel)TablaPaciente.getModel();
            Object[] fila = new Object[9];

            if(pat != null)
            {
                modelo.setRowCount(0);
             
                    fila[0] = pat.getTipo_identificacion();
                    fila[1] = pat.getNum_identificacion();
                    fila[2] = pat.getNombre_paciente();
                    fila[3] = pat.getSexo();
                    fila[4] = pat.getFecha();
                    fila[5] = pat.getEdad();
                    fila[6] = pat.getSeguro();
                    fila[7] = pat.getTelefono();
                    fila[8] = pat.getDireccion();
                    modelo.addRow(fila);
               
                 
            }
            else
            {
                JOptionPane.showMessageDialog(null,"PACIENTE NO ENCONTRADO","ERROR INESPERADO",JOptionPane.ERROR_MESSAGE);
                return;
            }

        }
    }//GEN-LAST:event_txtCedulaBusKeyPressed

    private void txtNombreBusKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreBusKeyReleased
        // TODO add your handling code here:
        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtNombreBus.getCaretPosition(); // guardar posición
        String texto = txtNombreBus.getText().toUpperCase().trim();
        txtNombreBus.setText(texto);
        // Restaurar posición sin salirse del rango
        txtNombreBus.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtNombreBusKeyReleased

    private void txtNombreBusKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreBusKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode()==evt.VK_ENTER)
        {
            String nombre = txtNombreBus.getText();
            List<Pacientes> listaPac=  patDao.BuscarPacientesxNomb(nombre);

            DefaultTableModel modelo = (DefaultTableModel)TablaPaciente.getModel();
            Object[] fila = new Object[9];

            if (!listaPac.isEmpty()) {
                modelo.setRowCount(0);
                for(Pacientes p : listaPac) {
                    fila[0] = p.getTipo_identificacion();
                    fila[1] = p.getNum_identificacion();
                    fila[2] = p.getNombre_paciente();
                    fila[3] = p.getSexo();
                    fila[4] = p.getFecha();
                    fila[5] = p.getEdad();
                    fila[6] = p.getSeguro();
                    fila[7] = p.getTelefono();
                    fila[8] = p.getDireccion();
                    modelo.addRow(fila);
                }
            } else {
                JOptionPane.showMessageDialog(null,"PACIENTE NO ENCONTRADO","ERROR INESPERADO",JOptionPane.ERROR_MESSAGE);
            }

        }

    }//GEN-LAST:event_txtNombreBusKeyPressed

    private void TablaPacienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablaPacienteMouseClicked
        // TODO add your handling code here:
        int fila = TablaPaciente.getSelectedRow();
       combIdentificacionPac.setSelectedItem(TablaPaciente.getValueAt(fila,0).toString());
        txtIdentificacionPac.setText(TablaPaciente.getValueAt(fila, 1).toString());
        LocalDate ld = (LocalDate) TablaPaciente.getValueAt(fila,4);
        jDateChooser1.setDate(java.sql.Date.valueOf(ld));
        txtNombrePac.setText(TablaPaciente.getValueAt(fila,2).toString());
        cobSexo.setSelectedItem(TablaPaciente.getValueAt(fila,3).toString());
        txtEdad.setText(TablaPaciente.getValueAt(fila,5).toString());
        txtSeguro.setText(TablaPaciente.getValueAt(fila,6).toString());
        txtTelefono.setText(TablaPaciente.getValueAt(fila,7).toString());
        txtDireccionPac.setText(TablaPaciente.getValueAt(fila,8).toString());
        

    }//GEN-LAST:event_TablaPacienteMouseClicked

    private void txtNombreHistorialKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreHistorialKeyReleased
        // TODO add your handling code here:
        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtNombreHistorial.getCaretPosition(); // guardar posición
        String texto = txtNombreHistorial.getText().toUpperCase();
        txtNombreHistorial.setText(texto);
        // Restaurar posición sin salirse del rango
        txtNombreHistorial.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtNombreHistorialKeyReleased

    private void txtCedulaHistorialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCedulaHistorialKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode()==evt.VK_ENTER)
        {
           String cedula = txtCedulaHistorial.getText().trim();

        if (!cedula.isEmpty()) {
            // ✅ Solo UNA llamada a la BD
            List<Citas> listacita = citDao.HistorialCitaXced(cedula);
            DefaultTableModel modelo = (DefaultTableModel) TablaHistorial.getModel();
            if (!listacita.isEmpty()) {
                
                modelo.setRowCount(0);
                Object[] fila = new Object[7];

                for (Citas c : listacita) {
                    fila[0] = c.getNombre_paciente();
                    fila[1] = c.getTipo_identificacion();
                    fila[2] = c.getNum_identificacion();
                    fila[3] = c.getSeguro();
                    fila[4] = c.getFecha();
                    fila[5] = c.getCosto();
                    fila[6] = c.getRutapdf();
                    modelo.addRow(fila);
                }
                  System.out.println("Resultados encontrados: " + listacita.size() + " para: " + cedula);
            } else {
                JOptionPane.showMessageDialog(null,
                    "No hay CITAS con esta Cedula agendadas",
                    "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
                modelo.setRowCount(0);
            }
        } else {
            JOptionPane.showMessageDialog(null,
                "Tiene que ingresar un NOMBRE a buscar",
                "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
        }
    }
    }//GEN-LAST:event_txtCedulaHistorialKeyPressed

    private void txtNombreHistorialKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreHistorialKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode()==evt.VK_ENTER)
        {
            String nombre = txtNombreHistorial.getText().trim();
            
            if(!nombre.isEmpty())
            {
                List<Citas> listacita = citDao.HistorialCitaXnombre(nombre);
                DefaultTableModel modelo = (DefaultTableModel)TablaHistorial.getModel();
               if(!listacita.isEmpty())
               {
                    
                   modelo.setRowCount(0);
                   Object[] fila = new Object[7];
                   
                   for(Citas c : listacita)
                   {
                       fila[0] = c.getNombre_paciente();
                       fila[1] = c.getTipo_identificacion();
                       fila[2] = c.getNum_identificacion();
                       fila[3] = c.getSeguro();
                       fila[4] = c.getFecha();
                       fila[5] = c.getCosto();
                       fila[6] = c.getRutapdf();
                       modelo.addRow(fila);
                   }
               }
               else
               {
                   JOptionPane.showMessageDialog(null, "No hay CITAS con ese nombre agendadas","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
                   modelo.setRowCount(0);
               }
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Tiene que ingresar un NOMBRE a buscar","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_txtNombreHistorialKeyPressed

    private void TablaHistorialMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablaHistorialMouseClicked
        // TODO add your handling code here:
        int fila = TablaHistorial.getSelectedRow();
        if (fila != -1) {
            int Confirmacion = JOptionPane.showConfirmDialog(null, "Desea abrir la Factura de la cita?", "FACTURA", JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
            if(Confirmacion == JOptionPane.YES_OPTION)
            {
                Object valor = TablaHistorial.getValueAt(fila, 6); // columna 1 = PDF
            if (valor != null) {
                String nombreArchivo = valor.toString();
                String rutaArchivo = "C:\\Lab_FernandezRoque\\Citas\\";
                File archivo = new File(rutaArchivo + nombreArchivo);

                if (archivo.exists()) {
                    try {
                        Desktop.getDesktop().open(archivo);
                    } catch (Exception e) {
                        JOptionPane.showMessageDialog(null, "No se pudo abrir el PDF: " + e.getMessage());
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "El archivo no existe en la carpeta de reportes.");
                }
            } else {
                JOptionPane.showMessageDialog(null, "La cita seleccionada no tiene PDF registrado.");
            }
        }
            }
            
    }//GEN-LAST:event_TablaHistorialMouseClicked

    private void txtNombreLabKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombreLabKeyReleased
        // TODO add your handling code here:
                int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtNombreLab.getCaretPosition(); // guardar posición
        String texto = txtNombreLab.getText().toUpperCase();
        txtNombreLab.setText(texto);
        // Restaurar posición sin salirse del rango
        txtNombreLab.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtNombreLabKeyReleased

    private void txtSeguroLabKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtSeguroLabKeyReleased
        // TODO add your handling code here:
        int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtSeguroLab.getCaretPosition(); // guardar posición
        String texto = txtSeguroLab.getText().toUpperCase();
        txtSeguroLab.setText(texto);
        // Restaurar posición sin salirse del rango
        txtSeguroLab.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtSeguroLabKeyReleased

    private void txtIdentificacionPacKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIdentificacionPacKeyReleased
        // TODO add your handling code here:
         int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtIdentificacionPac.getCaretPosition(); // guardar posición
        String texto = txtIdentificacionPac.getText().toUpperCase();
        txtIdentificacionPac.setText(texto);
        // Restaurar posición sin salirse del rango
        txtIdentificacionPac.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtIdentificacionPacKeyReleased

    private void txtTelefonoKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTelefonoKeyReleased
        // TODO add your handling code here:
          int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtTelefono.getCaretPosition(); // guardar posición
        String texto = txtTelefono.getText().toUpperCase();
        txtTelefono.setText(texto);
        // Restaurar posición sin salirse del rango
        txtTelefono.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtTelefonoKeyReleased

    private void txtIdentificacionLabKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIdentificacionLabKeyReleased
        // TODO add your handling code here:
        if (!eventoActivo) {
        return; // si está pausado, no hace nada
    }
         int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtIdentificacionLab.getCaretPosition(); // guardar posición
        String texto = txtIdentificacionLab.getText().toUpperCase();
        txtIdentificacionLab.setText(texto);
        // Restaurar posición sin salirse del rango
        txtIdentificacionLab.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtIdentificacionLabKeyReleased

    private void txtCedulaHistorialKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCedulaHistorialKeyTyped
        // TODO add your handling code here:
          char c = evt.getKeyChar();
        if(!Character.isDigit(c))
        {
            evt.consume();
        }
    }//GEN-LAST:event_txtCedulaHistorialKeyTyped

    private void txtIdentificacionLabKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIdentificacionLabKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode()== evt.VK_ENTER)
        {
            
            if(combIdentificacion.getSelectedIndex()==0)
            {
                JOptionPane.showMessageDialog(null, "Seleccione tipo de identificacion","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            String num_identificacion = txtIdentificacionLab.getText();
             Pacientes pt =   patDao.BuscarPacientesxCedula(num_identificacion);
            
            if(pt != null)
            {
                txtNombreLab.setText(pt.getNombre_paciente());
                cobSexoLab.setSelectedItem(pt.getSexo());
                txtEdadLab.setText(String.valueOf(pt.getEdad()));
                txtSeguroLab.setText(pt.getSeguro());
                txtCelLab.setText(pt.getTelefono());
            }
            else
            {
             JOptionPane.showMessageDialog(null, "<html>No hay pacientes registrados con este <b>NUMERO IDENTIFICACION</b></html>");
            }
        }
    }//GEN-LAST:event_txtIdentificacionLabKeyPressed

    private void combIdentificacionPacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combIdentificacionPacActionPerformed
        // TODO add your handling code here:
         txtIdentificacionPac.setText("");
                if(combIdentificacionPac.getSelectedItem().toString().equals("MENOR"))
        {
            txtIdentificacionPac.setEnabled(false);
            txtIdentificacionPac.setText("MENOR");
        }
                else
                {
                    txtIdentificacionPac.setEnabled(true);
                }
    }//GEN-LAST:event_combIdentificacionPacActionPerformed

    private void combIdentificacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_combIdentificacionActionPerformed
        // TODO add your handling code here:
        if(combIdentificacion.getSelectedItem().toString().equals("MENOR"))
        {
            eventoActivo = false;
            txtIdentificacionLab.setText("Menor");
            txtIdentificacionLab.setEnabled(false);
        }
        else
        {
            txtIdentificacionLab.setEnabled(true);
            txtIdentificacionLab.setText("");
            eventoActivo = true;
        }
    }//GEN-LAST:event_combIdentificacionActionPerformed

    private void txtCedulaHistKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCedulaHistKeyTyped
        // TODO add your handling code here:
          char c = evt.getKeyChar();
        if(!Character.isDigit(c))
        {
            evt.consume(); // evita que se escriba si no es número
        }
    }//GEN-LAST:event_txtCedulaHistKeyTyped

    private void txtNombResultadosKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombResultadosKeyPressed
        // TODO add your handling code here:
        if(evt.getKeyCode()==evt.VK_ENTER)
        {
            if(!txtNombResultados.getText().isEmpty())
            {
                
                String nombre = txtNombResultados.getText().trim();
                List<Resultado> listResult = resultDao.BuscarResultadxNomb(nombre);
                DefaultTableModel modelo = (DefaultTableModel)TablaResultados.getModel();
                modelo.setRowCount(0);
                Object[] fila = new Object[7];
               if(!listResult.isEmpty())
               {
                   for(Resultado r : listResult)
                   {
                       fila[0] = r.getId_exam();
                       fila[1] = r.getNombre_paciente();
                       fila[2] = r.getTipo_identificacion();
                       fila[3] = r.getNum_identificacion();
                       fila[4] = r.getExamen();
                       fila[5] = r.getFecha_coleccion();
                       fila[6] = r.getFecha_validacion();
                       modelo.addRow(fila);
                   }
               }
               else
               {
                   JOptionPane.showMessageDialog(null, "Ningun paciente encontrado","ADVERTENCIA",JOptionPane.INFORMATION_MESSAGE);
               }
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Introduzca el nombre paciente","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            }
        }
    }//GEN-LAST:event_txtNombResultadosKeyPressed
public void actualizarPendiente(int id_exam) {
    DefaultTableModel modelo = (DefaultTableModel) TablaResultados.getModel();
    for (int i = 0; i < modelo.getRowCount(); i++) {
        int id = Integer.parseInt(modelo.getValueAt(i, 0).toString());
        if (id == id_exam) {
            String fechaHora = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            modelo.setValueAt(fechaHora, i, 6); // columna pendiente
            resultDao.ActualizarValidacion(fechaHora, id_exam);
            break;
        }
    }
}

    private void TablaResultadosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablaResultadosMouseClicked
        // TODO add your handling code here:
        int fila = TablaResultados.getSelectedRow();
    if (fila != -1) {
        String pendiente = TablaResultados.getValueAt(fila, 6).toString();
        String examen = TablaResultados.getValueAt(fila, 4).toString();
        int id_exam = Integer.parseInt(TablaResultados.getValueAt(fila, 0).toString());

        if (pendiente.equals("PENDIENTE")) 
        {
            int respuesta = JOptionPane.showConfirmDialog(null,
                "<html><b>¿DESEAS AGREGAR EL INFORME?</b></html>",
                "ADVERTENCIA", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (respuesta == JOptionPane.YES_OPTION) {
                Hallazgo hallazgo = new Hallazgo(examen, id_exam, false,this);
                hallazgo.setVisible(true);
            }
        }
        else
        {
            String valor = TablaResultados.getValueAt(fila, 6).toString();

// Expresión regular para yyyy-MM-dd HH:mm:ss
String regex = "\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2}";

if (valor.matches(regex)) {
    // El valor cumple con el formato
   int respuesta = JOptionPane.showConfirmDialog(null,
                "<html><b>YA ESTE EXAMEN FUE VALIDO EN "+valor+".</b><br>¿Deseas actualizar el informe?</html>",
                "AGREGAR INFORME", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);

            if (respuesta == JOptionPane.YES_OPTION) {
                Hallazgo hallazgo = new Hallazgo(examen, id_exam, true,this);
                hallazgo.setVisible(true);
            }
} else {
    // El valor NO cumple con el formato
    JOptionPane.showMessageDialog(null, "ERROR AL VALIDAD EXAMEN. SOLICITE AYUDA AL ADIMINISTRADOR","ADVERTENCIA",JOptionPane.ERROR_MESSAGE);
}
  }
    }
    }//GEN-LAST:event_TablaResultadosMouseClicked

    private void txtCedulaHistKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtCedulaHistKeyPressed
        // TODO add your handling code here:
         if(evt.getKeyCode()==evt.VK_ENTER)
        {
            if(!txtCedulaHist.equals(""))
            {
                String cedula = txtCedulaHist.getText().trim();
                List<Resultado> listResult = resultDao.BuscarResultadoxCed(cedula);
                DefaultTableModel modelo = (DefaultTableModel)TablaResultados.getModel();
                modelo.setRowCount(0);
                Object[] fila = new Object[7];
               if(!listResult.isEmpty())
               {
                   for(Resultado r : listResult)
                   {
                       fila[0] = r.getId_exam();
                       fila[1] = r.getNombre_paciente();
                       fila[2] = r.getTipo_identificacion();
                       fila[3] = r.getNum_identificacion();
                       fila[4] = r.getExamen();
                       fila[5] = r.getFecha_coleccion();
                       fila[6] = r.getFecha_validacion();
                       modelo.addRow(fila);
                   }
               }
               else
               {
                   JOptionPane.showMessageDialog(null, "Ningun paciente encontrado","ADVERTENCIA",JOptionPane.INFORMATION_MESSAGE);
               }
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Introduzca el nombre paciente","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            }
        }
         
    }//GEN-LAST:event_txtCedulaHistKeyPressed

    private void txtNombResultadosKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtNombResultadosKeyReleased
        // TODO add your handling code here:
      int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtNombResultados.getCaretPosition(); // guardar posición
        String texto = txtNombResultados.getText().toUpperCase();
        txtNombResultados.setText(texto);
        // Restaurar posición sin salirse del rango
        txtNombResultados.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtNombResultadosKeyReleased

    private void txtDoctorLabKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtDoctorLabKeyReleased
        // TODO add your handling code here:
               int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtDoctorLab.getCaretPosition(); // guardar posición
        String texto = txtDoctorLab.getText().toUpperCase();
        txtDoctorLab.setText(texto);
        // Restaurar posición sin salirse del rango
        txtDoctorLab.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtDoctorLabKeyReleased

    private void txtOrigenLabKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtOrigenLabKeyReleased
        // TODO add your handling code here:
          int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtOrigenLab.getCaretPosition(); // guardar posición
        String texto = txtOrigenLab.getText().toUpperCase();
        txtOrigenLab.setText(texto);
        // Restaurar posición sin salirse del rango
        txtOrigenLab.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtOrigenLabKeyReleased

    private void txtTelefonoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtTelefonoKeyTyped
        // TODO add your handling code here:
         char c = evt.getKeyChar();
      if(!Character.isDigit(c) && c != ' ')
        {
            evt.consume();
        }
    }//GEN-LAST:event_txtTelefonoKeyTyped

    private void txtIdentificacionPacKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtIdentificacionPacKeyTyped
        // TODO add your handling code here:
         char c = evt.getKeyChar();
        if(!Character.isDigit(c) && c != ' ')
        {
            evt.consume();
        }
    }//GEN-LAST:event_txtIdentificacionPacKeyTyped

    private void ck_seguroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ck_seguroActionPerformed
        // TODO add your handling code here:
        if(ck_seguro.isSelected())
        {
            txtSeguro.setText("EFECTIVO");
        }
        else
        {
            txtSeguro.setText("");
        }
    }//GEN-LAST:event_ck_seguroActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        txtHallazg.setText("");
        txtRang.setText("");
        DefaultTableModel modelo = (DefaultTableModel)TablaHallz.getModel();
        modelo.setRowCount(0);
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void cobCatMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cobCatMousePressed
        // TODO add your handling code here:
         LlenarCobCategoria();
    }//GEN-LAST:event_cobCatMousePressed

    private void cobExamMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_cobExamMousePressed
        // TODO add your handling code here:
      //  LlenarCobEx();
    }//GEN-LAST:event_cobExamMousePressed

    private void cobCatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cobCatActionPerformed
        // TODO add your handling code here:
        
        if(cobCat.getSelectedItem()==null||cobCat.getSelectedIndex()==0)
        {
             cobExam.addItem("");
              cobExam.setSelectedIndex(0);
            System.out.println("SELECCIONE UNA CATEGORIA");
        }
        else
        {
            String cat = cobCat.getSelectedItem().toString();
            LlenarCobEx(cat);
        }
        
    }//GEN-LAST:event_cobCatActionPerformed

    private void cobCatBuscActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cobCatBuscActionPerformed
        // TODO add your handling code here:
           if(cobCatBusc.getSelectedItem()==null)
        {
             cobExamBusc.addItem("");
              cobExamBusc.setSelectedIndex(0);
            System.out.println("SELECCIONE UNA CATEGORIA");
        }
        else
        {   
            
            cobExamBusc.removeAllItems();
            cobExamBusc.addItem("SELECCIONE EXAMEN");
            cobExamBusc.setSelectedIndex(0);
            String cat = cobCatBusc.getSelectedItem().toString();
              List<Examen> listEx = exDao.LlenarCobEx(cat);
        if (listEx.isEmpty()) {
            System.out.println("No hay examenes en esta categoria");
        }
        else {
            
        for (Examen ex : listEx) {
            cobExamBusc.addItem(ex.getNombre());
        }
        
           
        }
        }
    }//GEN-LAST:event_cobCatBuscActionPerformed

    private void lblBuscHallzMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lblBuscHallzMouseClicked
        // TODO add your handling code here:
        if(cobCatBusc.getSelectedItem().toString().equals("SELECCIONE UNA CATEGORIA")||cobExamBusc.getSelectedItem().toString().equals("SELECCIONE EXAMEN"))
        {
            JOptionPane.showMessageDialog(null, "Llenar la opcion del filtro completo","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
        }
        else
        {
            Object[] filas = new Object[5];
            DefaultTableModel modelo = (DefaultTableModel)TablaHallz.getModel();
            modelo.setRowCount(0);
            String categoria = cobCatBusc.getSelectedItem().toString().trim();
            String examen = cobExamBusc.getSelectedItem().toString().trim();
            List<Hallazgos_resultados> listHallz = hallzDao.BuscarHallaz(categoria, examen);
            
            if(!listHallz.isEmpty())
            {
                for(Hallazgos_resultados ha : listHallz)
                {
                    filas[0] = ha.getCategoria();
                    filas[1] = ha.getExamen();
                    filas[2] = ha.getHallazgo();
                    filas[3] = ha.getRango();
                    filas[4] = ha.getId_hallazgo();
                    modelo.addRow(filas);
                    cobCatBusc.setSelectedIndex(0);
                }
            }
            else
            {
                JOptionPane.showMessageDialog(null, "NO HAY EXAMENES ENCONTRADOS. AGREGAR UN HALLAZGO NUEVO");
            }
        }
        
    }//GEN-LAST:event_lblBuscHallzMouseClicked

    private void btnAgregaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregaActionPerformed
        // TODO add your handling code here:
        if(cobCat.getSelectedIndex()<=0||cobExam.getSelectedIndex()<=0||txtHallazg.getText().equals("")||txtRang.getText().equals(""))
        {
            JOptionPane.showMessageDialog(null, "HAY DATOS QUE FALTAN","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
            return;
        }
        else
        {
            String hallazgo = txtHallazg.getText();
            String categoria = cobCat.getSelectedItem().toString().trim();
            String examen = cobExam.getSelectedItem().toString().trim();
            String rango = txtRang.getText().trim();
          int confirmacion = JOptionPane.showConfirmDialog(null, "DESEA AGREGAR EL HALLAZAGO "+hallazgo+ " ?","AGREGAR", JOptionPane.YES_NO_OPTION,JOptionPane.QUESTION_MESSAGE);
          
          if(confirmacion == JOptionPane.YES_OPTION)
          {
           hallzRe.setCategoria(categoria);
           hallzRe.setHallazgo(hallazgo);
           hallzRe.setRango(rango);
           hallzRe.setExamen(examen);
           if(!hallzDao.RegistrarPortalHalz(hallzRe))
           {
               System.out.println("ERROR REGISTRANDO HALLAZGO");
           }
           else
           {
               int id = hallzDao.UltimoIDHallz();
               Object[] fila = new Object[5];
               fila[0] = categoria;
               fila[1] = examen;
               fila[2] = hallazgo;
               fila[3] = rango;
               fila[4] = id;
               txtHallazg.setText("");
               txtRang.setText("");
              DefaultTableModel modelo = (DefaultTableModel)TablaHallz.getModel();
              modelo.setRowCount(0);
              modelo.addRow(fila);
               JOptionPane.showMessageDialog(null,"HALLAZGO REGISTRADO PERFECTAMENTE");
               
           }
          }
        }
    }//GEN-LAST:event_btnAgregaActionPerformed

    private void txtHallazgKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtHallazgKeyReleased
        // TODO add your handling code here:
              int key = evt.getKeyCode();
        if (key == KeyEvent.VK_LEFT || key == KeyEvent.VK_RIGHT ||
            key == KeyEvent.VK_HOME || key == KeyEvent.VK_END ||
            key == KeyEvent.VK_SHIFT || key == KeyEvent.VK_CONTROL) {
            return;
        }

        int pos = txtHallazg.getCaretPosition(); // guardar posición
        String texto = txtHallazg.getText().toUpperCase();
        txtHallazg.setText(texto);
        // Restaurar posición sin salirse del rango
        txtDoctorLab.setCaretPosition(Math.min(pos, texto.length()));
    }//GEN-LAST:event_txtHallazgKeyReleased

    private void TablaHallzMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablaHallzMouseClicked
        // TODO add your handling code here:
        int fila = TablaHallz.getSelectedRow();
        cobCat.setSelectedItem(TablaHallz.getValueAt(fila,0).toString());
        cobExam.setSelectedItem(TablaHallz.getValueAt(fila,1).toString());
        txtHallazg.setText(TablaHallz.getValueAt(fila,2).toString());
        txtRang.setText(TablaHallz.getValueAt(fila,3).toString());
    }//GEN-LAST:event_TablaHallzMouseClicked

    private void btnActualizarHallzActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarHallzActionPerformed
        // TODO add your handling code here:
        if (TablaHallz.getSelectedRow() == -1) {
        JOptionPane.showMessageDialog(null, "SELECCIONE UN HALLAZGO A ACTUALIZAR",
            "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
        return;
    }

    int fila = TablaHallz.getSelectedRow();

    // ✅ Leer el ID de la tabla y los NUEVOS valores de los campos de texto
    int id = Integer.parseInt(TablaHallz.getValueAt(fila, 4).toString());
    String categoria = cobCat.getSelectedItem() != null ? cobCat.getSelectedItem().toString() : TablaHallz.getValueAt(fila, 0).toString();
    String examen = cobExam.getSelectedItem() != null ? cobExam.getSelectedItem().toString() : TablaHallz.getValueAt(fila, 1).toString();
    String hallazgo = txtHallazg.getText().trim();
    String rango = txtRang.getText().trim();

    if (hallazgo.isEmpty() || rango.isEmpty()) {
        JOptionPane.showMessageDialog(null, "HALLAZGO Y RANGO NO PUEDEN ESTAR VACIOS",
            "ADVERTENCIA", JOptionPane.WARNING_MESSAGE);
        return;
    }

    hallzRe.setId_hallazgo(id);
    hallzRe.setCategoria(categoria);
    hallzRe.setExamen(examen);
    hallzRe.setHallazgo(hallazgo);
    hallzRe.setRango(rango);

    System.out.println("Actualizando ID: " + id + " hallazgo: " + hallazgo);

    if (hallzDao.ActualizarHallzPortal(hallzRe)) {
        // ✅ Actualizar también la fila en la tabla Swing
        DefaultTableModel modelo = (DefaultTableModel) TablaHallz.getModel();
        modelo.setValueAt(categoria, fila, 0);
        modelo.setValueAt(examen, fila, 1);
        modelo.setValueAt(hallazgo, fila, 2);
        modelo.setValueAt(rango, fila, 3);
        JOptionPane.showMessageDialog(null, "Hallazgo actualizado perfectamente");
        txtHallazg.setText("");
        txtRang.setText("");
    } else {
        JOptionPane.showMessageDialog(null, "No se pudo actualizar",
            "ERROR", JOptionPane.ERROR_MESSAGE);
    }
    }//GEN-LAST:event_btnActualizarHallzActionPerformed

    private void btnTodosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTodosActionPerformed
        // TODO add your handling code here:
        List<Hallazgos_resultados> listHalz = hallzDao.ListarTodos();
        DefaultTableModel modelo = (DefaultTableModel)TablaHallz.getModel();
        Object[] filas = new Object[5];
        if(!listHalz.isEmpty())
        {
                       modelo.setRowCount(0); 
        for(Hallazgos_resultados h: listHalz)
        {
          filas[0] = h.getCategoria();
          filas[1] = h.getExamen();
          filas[2] = h.getHallazgo();
          filas[3] = h.getRango();
          filas[4] = h.getId_hallazgo();
          modelo.addRow(filas);
        }
        }

        else
        {
            JOptionPane.showMessageDialog(null, "NO HAY HALLAZGOS ENCONTRADOS","ADVERTENCIA",JOptionPane.WARNING_MESSAGE);
        }
        
    }//GEN-LAST:event_btnTodosActionPerformed
    private void LimpiarLab()
    {
        cobCategoriaLab.setSelectedIndex(0);
        cobExamenLab.setSelectedIndex(0);
        txtCosto.setText("");
        lblTotal.setText("0.0");
        txtCantidadLab.setText("");
        txtCobertura.setText("");
        
    }       
    //PARA AGREGAR ESTE METODO HAY QUE AGREGAR LA LIBRERIA iText 5
    public void generarPDF(JTable tabla, String rutaArchivo,String paciente,String doctor,String origen) {
  Document documento = new Document();
    try {
        PdfWriter.getInstance(documento, new FileOutputStream(rutaArchivo));
        documento.open();

        // 🔹 Fecha
        String fecha = java.time.LocalDate.now().toString();
        Paragraph fechacita = new Paragraph("Fecha: " + fecha);
        fechacita.setAlignment(Element.ALIGN_RIGHT);
        documento.add(fechacita);

        // 🔹 Logo
        java.net.URL logoUrl = getClass().getResource("/Imagenes/lab (2).png");
        Image logo = Image.getInstance(logoUrl);
        logo.scaleToFit(100, 100);
        logo.setAlignment(Image.ALIGN_CENTER);
        documento.add(logo);

        // 🔹 Fuentes
        Font fontBoldBlue = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BaseColor.BLUE);
        Font fontBold = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK);
        Font fontNormal = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);

        // 🔹 Título
        Paragraph tituloLab = new Paragraph("Laboratorio Fernandez Roque\n\n", fontBoldBlue);
        tituloLab.setAlignment(Element.ALIGN_CENTER);
        documento.add(tituloLab);

       // 🔹 Datos del paciente en tabla
PdfPTable tablaDatos = new PdfPTable(2); // 2 columnas
tablaDatos.setWidthPercentage(100);

// Primera fila: Tipo Documento y Doctor
tablaDatos.addCell(new Phrase("Tipo Documento:", fontBold));
tablaDatos.addCell(new Phrase(combIdentificacion.getSelectedItem().toString(), fontNormal));

tablaDatos.addCell(new Phrase("Doctor:", fontBold));
tablaDatos.addCell(new Phrase(doctor, fontNormal));

// Segunda fila: Número Identificación y Origen
tablaDatos.addCell(new Phrase("Número Identificación:", fontBold));
tablaDatos.addCell(new Phrase(txtIdentificacionLab.getText(), fontNormal));

tablaDatos.addCell(new Phrase("Origen:", fontBold));
tablaDatos.addCell(new Phrase(origen, fontNormal));

// Tercera fila: Titular y Edad
tablaDatos.addCell(new Phrase("Titular:", fontBold));
tablaDatos.addCell(new Phrase(paciente, fontNormal));

tablaDatos.addCell(new Phrase("Edad:", fontBold));
tablaDatos.addCell(new Phrase(txtEdadLab.getText(), fontNormal));

// Cuarta fila: Sexo y Seguro
tablaDatos.addCell(new Phrase("Sexo:", fontBold));
tablaDatos.addCell(new Phrase(cobSexoLab.getSelectedItem().toString(), fontNormal));

tablaDatos.addCell(new Phrase("Seguro:", fontBold));
tablaDatos.addCell(new Phrase(txtSeguroLab.getText(), fontNormal));

tablaDatos.setSpacingAfter(15f);
documento.add(tablaDatos);


        // 🔹 Separador
        documento.add(new com.itextpdf.text.pdf.draw.LineSeparator());

        // 🔹 Tabla PDF
        DefaultTableModel modelo = (DefaultTableModel) tabla.getModel();
        PdfPTable pdfTable = new PdfPTable(modelo.getColumnCount());

        Font fontHeader = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12, BaseColor.BLACK);

        for (int i = 0; i < modelo.getColumnCount(); i++) {
            PdfPCell celdaHeader = new PdfPCell(new Phrase(modelo.getColumnName(i), fontHeader));
            celdaHeader.setBackgroundColor(BaseColor.LIGHT_GRAY); // encabezado con color
            pdfTable.addCell(celdaHeader);
        }

        for (int fila = 0; fila < modelo.getRowCount(); fila++) {
            for (int col = 0; col < modelo.getColumnCount(); col++) {
                Object valor = modelo.getValueAt(fila, col);
                pdfTable.addCell(valor != null ? valor.toString() : "");
            }
        }

        documento.add(pdfTable);

        // 🔹 Total destacado
        PdfPTable totalTable = new PdfPTable(1);
        PdfPCell celdaTotal = new PdfPCell(new Phrase("Total de la cita: " + lblCifraTotal.getText() + " $", fontBold));
        celdaTotal.setBackgroundColor(BaseColor.YELLOW);
        celdaTotal.setHorizontalAlignment(Element.ALIGN_CENTER);
        totalTable.addCell(celdaTotal);
        documento.add(totalTable);

        // 🔹 Pie de página institucional
        Paragraph footer = new Paragraph(
            "\n\nGracias por confiar en Laboratorio Fernandez Roque.\n" +
            "Dirección: Av. Manuel Pumarol, plaza Jesus Ferreira, San Antonio de Guerra\n" +
            "Tel: (809) 555-1234",
            FontFactory.getFont(FontFactory.HELVETICA, 10, BaseColor.GRAY)
        );
        footer.setAlignment(Element.ALIGN_CENTER);
        documento.add(footer);

        // 🔹 Firma del paciente (manual)
        Paragraph firmaPaciente = new Paragraph(
            "\n\n\n______________________________\nFirma del Paciente",
            FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK)
        );
        firmaPaciente.setAlignment(Element.ALIGN_CENTER);
        documento.add(firmaPaciente);

        // 🔹 Opción de firma digitalizada (si tienes imagen)
        /*
        Image firma = Image.getInstance("C:\\ruta\\firma.png");
        firma.scaleToFit(120, 60);
        firma.setAlignment(Image.ALIGN_CENTER);
        documento.add(firma);
        */

        documento.close();

        JOptionPane.showMessageDialog(null, "PDF generado en: " + rutaArchivo);

// Intentar abrir el PDF de forma segura
File archivoPdf = new File(rutaArchivo);
if (Desktop.isDesktopSupported() && archivoPdf.exists()) {
    try {
        Desktop.getDesktop().open(archivoPdf);
    } catch (IOException ex) {
        // No hay aplicación asociada para PDF, mostrar la ruta al usuario
        JOptionPane.showMessageDialog(null,
            "El PDF fue generado pero no se pudo abrir automáticamente.\n" +
            "Por favor ábralo manualmente desde:\n" + rutaArchivo,
            "PDF Generado", JOptionPane.INFORMATION_MESSAGE);
    }
}

    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error al generar PDF: " + e.getMessage());
    }

}
    
    private void LlenarCobCategoria()
{
     cobCategoria.addItem("SELECCIONE CATEGORIA");
    cobCategoriaLab.addItem("SELECCIONE CATEGORIA");
    cobCat.addItem("SELECCIONE CATEGORIA");
    cobCatBusc.addItem("SELECCIONE CATEGORIA");
     cobCategoria.setSelectedIndex(0);
     cobCategoriaLab.setSelectedIndex(0);
     cobCat.setSelectedIndex(0);
     cobCatBusc.setSelectedIndex(0);
  List<Examen> listEx = exDao.ListaExmXCateg();
 if (listEx.isEmpty()) {
    System.out.println("No se encontraron exámenes en esa categoría");
} else {
     cobCategoria.removeAllItems();
     cobCategoriaLab.removeAllItems();
     cobCat.removeAllItems();
     cobCatBusc.removeAllItems();
     cobCategoria.addItem("SELECCIONE CATEGORIA");
    cobCategoriaLab.addItem("SELECCIONE CATEGORIA");
    cobCat.addItem("SELECCIONE CATEGORIA");
    cobCatBusc.addItem("SELECCIONE CATEGORIA");
     cobCategoria.setSelectedIndex(0);
     cobCategoriaLab.setSelectedIndex(0);
     cobCat.setSelectedIndex(0);
     cobCatBusc.setSelectedIndex(0);

    for (Examen ex : listEx) 
    {   
        cobCategoria.addItem(ex.getCategoria());
        cobCategoriaLab.addItem(ex.getCategoria());
        cobCat.addItem(ex.getCategoria());
        cobCatBusc.addItem(ex.getCategoria());
    }
}
}
    private void LlenarCobEx(String cat)
    {
        
        cobExam.removeAllItems();
        cobExamBusc.removeAllItems();
        Object seleccionado = cobExam.getSelectedItem();
        if(seleccionado==null)
        {
            cobExam.addItem("SELECCIONE UN EXAMEN");
            cobExam.setSelectedIndex(0);
        }
       
        List<Examen> listEx = exDao.LlenarCobEx(cat);
        if (listEx.isEmpty()) {
            System.out.println("No hay examenes en esta categoria");
        }
        else {
            
        for (Examen ex : listEx) {
            cobExam.addItem(ex.getNombre());
        }
        
        }
        
    }
private void LlenarCobExLab(String Cat)
{

    cobExamenLab.removeAllItems(); // limpiar antes de llenar
    Object seleccionado = cobExamenLab.getSelectedItem();
    if(seleccionado == null)
    {
        cobExamenLab.addItem("SELECCIONE EXAMEN");
        cobExamenLab.setSelectedIndex(0);
    }
    List<Examen> listEx = exDao.LlenarCobEx(Cat);
    if (listEx.isEmpty()) {
        System.out.println("No hay examenes en esta categoria");
    } else {
        for (Examen ex : listEx) {
            cobExamenLab.addItem(ex.getNombre());
        }
    }
  
    }

private void LimpiarTablaExam()
{
    DefaultTableModel modelo = (DefaultTableModel)TablaExamen.getModel();
    modelo.setRowCount(0);
}
    private void LlenarExamen()
{
    List<Examen> listaEx = exDao.ListarExamen();
   DefaultTableModel modelo = (DefaultTableModel)TablaExamen.getModel();
   modelo.setRowCount(0);
   
    Object[] fila = new Object[7];
    for(Examen ex: listaEx)
    {
        fila[0] = ex.getId_examen();
        fila[1] = ex.getCategoria();
        fila[2] = ex.getNombre();
        fila[3] = ex.getCosto();
        modelo.addRow(fila);
        
        
    }
    
}
    private void LiimpiarExamen()
{
    txtCategoriaAdm.setText("");
    txtNombreAdm.setText("");
    txtCostoAdm.setText("");
    txtIDexamen.setText("");
    cobCategoria.setSelectedIndex(0);
    
}

    public static void main(String args[]) throws ClassNotFoundException, InstantiationException, UnsupportedLookAndFeelException, IllegalAccessException {

        java.awt.EventQueue.invokeLater(() -> new MenuPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private com.toedter.calendar.JDateChooser JDateFinal;
    private com.toedter.calendar.JDateChooser JDateFinal1;
    private com.toedter.calendar.JDateChooser JDateInicia1;
    private com.toedter.calendar.JDateChooser JDateInicio;
    private javax.swing.JTable TablaExamen;
    private javax.swing.JTable TablaFactura;
    private javax.swing.JTable TablaHallz;
    private javax.swing.JTable TablaHistorial;
    private javax.swing.JTable TablaLaboratorio;
    private javax.swing.JTable TablaPaciente;
    private javax.swing.JTable TablaResultados;
    private javax.swing.JButton btnActCat;
    private javax.swing.JButton btnActualizarAdm;
    private javax.swing.JButton btnActualizarHallz;
    private javax.swing.JButton btnActualizarPac;
    private javax.swing.JButton btnAgrega;
    private javax.swing.JButton btnAgregarAdm;
    private javax.swing.JButton btnAgregarLab;
    private javax.swing.JButton btnCance;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnCheckOut;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnEliminarAdm;
    private javax.swing.JButton btnEliminarTod;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnListaExamen;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JButton btnTodos;
    private javax.swing.JCheckBox ck_seguro;
    private javax.swing.JComboBox<String> cobCat;
    private javax.swing.JComboBox<String> cobCatBusc;
    private javax.swing.JComboBox<String> cobCategoria;
    private javax.swing.JComboBox<String> cobCategoriaLab;
    private javax.swing.JComboBox<String> cobExam;
    private javax.swing.JComboBox<String> cobExamBusc;
    private javax.swing.JComboBox<String> cobExamenLab;
    private javax.swing.JComboBox<String> cobSexo;
    private javax.swing.JComboBox<String> cobSexoLab;
    private javax.swing.JComboBox<String> combIdentificacion;
    private javax.swing.JComboBox<String> combIdentificacionPac;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton8;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel56;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel jLabel79;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel80;
    private javax.swing.JLabel jLabel81;
    private javax.swing.JLabel jLabel82;
    private javax.swing.JLabel jLabel83;
    private javax.swing.JLabel jLabel84;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblBuscFact;
    private javax.swing.JLabel lblBuscHallz;
    private javax.swing.JLabel lblBuscarCosto;
    private javax.swing.JLabel lblCifraTotal;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JPanel panelGrafico;
    private javax.swing.JTextField txtCantidadLab;
    private javax.swing.JTextField txtCategoriaAdm;
    private javax.swing.JTextField txtCedulaBus;
    private javax.swing.JTextField txtCedulaHist;
    private javax.swing.JTextField txtCedulaHistorial;
    private javax.swing.JTextField txtCelLab;
    private javax.swing.JTextField txtCobertura;
    private javax.swing.JTextField txtCosto;
    private javax.swing.JTextField txtCostoAdm;
    private javax.swing.JTextField txtDireccionPac;
    private javax.swing.JTextField txtDoctorLab;
    private javax.swing.JTextField txtEdad;
    private javax.swing.JTextField txtEdadLab;
    private javax.swing.JTextField txtHallazg;
    private javax.swing.JTextField txtIDexamen;
    private javax.swing.JTextField txtIdentificacionLab;
    private javax.swing.JTextField txtIdentificacionPac;
    private javax.swing.JTextField txtNombResultados;
    private javax.swing.JTextField txtNombreAdm;
    private javax.swing.JTextField txtNombreBus;
    private javax.swing.JTextField txtNombreHistorial;
    private javax.swing.JTextField txtNombreLab;
    private javax.swing.JTextField txtNombrePac;
    private javax.swing.JTextField txtOrigenLab;
    private javax.swing.JTextField txtRang;
    private javax.swing.JTextField txtSeguro;
    private javax.swing.JTextField txtSeguroLab;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
