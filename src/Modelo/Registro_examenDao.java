
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Registro_examenDao {
     public boolean RegistrarHallazgo(Registro_examen re)
    {
String sql = "INSERT INTO registro_examen(nombre_examen, hallazgo,rango) VALUES (?,?,?)";
try (Connection cn = Conexion.getConnection();
     PreparedStatement ps = cn.prepareStatement(sql))
        {
       ps.setString(1, re.getNombre_examen());
       ps.setString(2, re.getHallazgo()); 
       ps.setString(3, re.getRango());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
             System.out.println(" Error al registrar hallazgos y rango \n" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
     
       public List<Registro_examen> ListarRegistro()
     {
         String sql = "SELECT nombre_examen,hallazgo,rango FROM registro_examen";
         List<Registro_examen> listExam = new ArrayList<>();
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ResultSet rs = ps.executeQuery();
             while(rs.next())
             {
                 Registro_examen re = new Registro_examen();
                 re.setNombre_examen(rs.getString("nombre_examen"));
                 re.setHallazgo(rs.getString("hallazgo"));
                 re.setRango(rs.getString("rango"));
                 listExam.add(re);
             }
             
         } catch (Exception e) {
             System.out.println(e.getMessage());
             e.printStackTrace();
         }
         return listExam;
     }
}
