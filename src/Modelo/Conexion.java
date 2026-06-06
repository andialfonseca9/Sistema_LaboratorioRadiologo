
package Modelo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Conexion {
    
    private static final String URL = "jdbc:mysql://localhost:3306/lab_fernandez"
                                    + "?useSSL=false"
                                    + "&serverTimezone=UTC"
                                    + "&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String PASS = "AndiSql09#";
    
    public static Connection getConnection()
    {
        Connection con = null;
        try 
        {
            con = DriverManager.getConnection(URL,USUARIO,PASS);
            return con;
        } catch (SQLException e) {
             System.out.println("Error al conectar a la BD:");
            System.out.println(e.toString());
            // Opcional: mostrar mensaje al usuario
            JOptionPane.showMessageDialog(null,
                "No se pudo conectar a la base de datos\n" + e.getMessage(),
                "Error de conexión",
                JOptionPane.ERROR_MESSAGE);
            
            return null;
        }
    }
    
}
