
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.JOptionPane;


public class CitasDao {
        public boolean RegistrarCita(Citas cit)
    {
String sql = "INSERT INTO cita(nombre_paciente, tipo_identificacion,num_identificacion,seguro,costo,fecha,ruta_pdf,doctor,origen) VALUES (?,?,?,?,?,?,?,?,?)";
try (Connection cn = Conexion.getConnection();
     PreparedStatement ps = cn.prepareStatement(sql))
        {
       ps.setString(1, cit.getNombre_paciente());
        ps.setString(2, cit.getTipo_identificacion());
        ps.setString(3, cit.getNum_identificacion());
        ps.setString(4, cit.getSeguro());
        ps.setInt(5, cit.getCosto());
        ps.setTimestamp(6, Timestamp.valueOf(cit.getFecha().replace("T", " ")));//Para convertir un string a tipo TImestamp
        ps.setString(7, cit.getRutapdf()); // 👈 aquí guardas el nombre del PDF
        ps.setString(8,cit.getDcotor());
        ps.setString(9,cit.getOrigen());
         
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
             System.out.println(" Error al registrar Examen \n" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
      public int UltimoID()
            {
                String sql = "SELECT MAX(id) AS ULTIMOID FROM cita";
                int ultimoID = 0;
                try(Connection cn = Conexion.getConnection();
                    PreparedStatement ps = cn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery())
                {
                   if(rs.next())
                   {
                       ultimoID = rs.getInt("ULTIMOID");
                   }
                   return ultimoID;
                }
                catch (Exception e) {
                    JOptionPane.showMessageDialog(null,e.getMessage());
                    e.printStackTrace();
                }
                return ultimoID;
            }
public Map<String, Double> ListarCostosPorMes(LocalDate inicio, LocalDate fin) {
    Map<String, Double> costosPorMes = new LinkedHashMap<>();
    String sql = "SELECT MONTH(fecha) AS mes, SUM(costo) AS total " +
                 "FROM cita WHERE fecha BETWEEN ? AND ? " +
                 "GROUP BY MONTH(fecha) ORDER BY MONTH(fecha)";
    try (Connection cn = Conexion.getConnection();
         PreparedStatement ps = cn.prepareStatement(sql)) {

        // Usar Timestamp para columnas DATETIME/TIMESTAMP
        ps.setTimestamp(1, Timestamp.valueOf(inicio.atStartOfDay()));//esto convierte 2026-05-31 23:59:59
        ps.setTimestamp(2, Timestamp.valueOf(fin.atTime(23, 59, 59)));

        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            int mes = rs.getInt("mes");
            double total = rs.getDouble("total");
            String nombreMes = Month.of(mes).getDisplayName(TextStyle.FULL, new Locale("es", "ES"));
            costosPorMes.put(nombreMes, total);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
    return costosPorMes;
}

public List<Citas> BuscarFacturasPorFecha(LocalDate inicio, LocalDate fin) {
    List<Citas> lista = new ArrayList<>();
    String sql = "SELECT fecha, ruta_pdf FROM cita WHERE fecha BETWEEN ? AND ?";
    try (Connection cn = Conexion.getConnection();
         PreparedStatement ps = cn.prepareStatement(sql)) {
        
        ps.setTimestamp(1, Timestamp.valueOf(inicio.atStartOfDay()));//esto convierte 2026-05-31 23:59:59
        ps.setTimestamp(2, Timestamp.valueOf(fin.atTime(23, 59, 59)));
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            Citas cit = new Citas();
            cit.setFecha(rs.getTimestamp("fecha").toString());
            cit.setRutapdf(rs.getString("ruta_pdf"));
            lista.add(cit);
        }
        
    } catch (Exception e) {
        System.out.println(e.getMessage());
        e.printStackTrace();
    }
    return lista;
}

public List<Citas> HistorialCitaXced(String cedula)
{
    String sql = "SELECT * FROM cita WHERE num_identificacion = ?";
    List<Citas> listaCitas = new ArrayList<>();
    try (Connection cn = Conexion.getConnection();
         PreparedStatement ps = cn.prepareStatement(sql)
         )
    {
        ps.setString(1,cedula);
        ResultSet rs = ps.executeQuery();
        while(rs.next())
        {
            Citas cit = new Citas();
            cit.setNombre_paciente(rs.getString("nombre_paciente"));
            cit.setTipo_identificacion(rs.getString("tipo_identificacion"));
            cit.setNum_identificacion(rs.getString("num_identificacion"));
            cit.setSeguro(rs.getString("seguro"));
            cit.setFecha(rs.getTimestamp("fecha").toString());
            cit.setCosto(rs.getInt("costo"));
            cit.setRutapdf(rs.getString("ruta_pdf"));
            listaCitas.add(cit);
        }
    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
    return listaCitas;
}
public List<Citas> HistorialCitaXnombre(String nombre)
{
    String sql = "SELECT * FROM cita WHERE nombre_paciente like ?";
    List<Citas> listaCitas = new ArrayList<>();
    try (Connection cn = Conexion.getConnection();
         PreparedStatement ps = cn.prepareStatement(sql)
         )
    {
        ps.setString(1,"%"+nombre+"%");
        ResultSet rs = ps.executeQuery();
        while(rs.next())
        {
            Citas cit = new Citas();
            cit.setNombre_paciente(rs.getString("nombre_paciente"));
            cit.setTipo_identificacion(rs.getString("tipo_identificacion"));
            cit.setNum_identificacion(rs.getString("num_identificacion"));
            cit.setSeguro(rs.getString("seguro"));
            cit.setFecha(rs.getTimestamp("fecha").toString());
            cit.setCosto(rs.getInt("costo"));
            cit.setRutapdf(rs.getString("ruta_pdf"));
            listaCitas.add(cit);
        }
    } catch (Exception e) {
        System.out.println(e.getMessage());
    }
    return listaCitas;
}

}
