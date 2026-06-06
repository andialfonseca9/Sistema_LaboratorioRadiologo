
package Modelo;

import com.mysql.cj.jdbc.PreparedStatementWrapper;
import com.mysql.cj.jdbc.result.ResultSetImpl;
import java.security.Timestamp;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ResultadoDao {
     public boolean RegistrarResultado(Resultado res)
    {
        String sql = "INSERT INTO resultados(nombre_paciente,tipo_identificacion,num_identificacion,examen,costxexamen,"
                + "fecha_coleccion,fecha_validacion,doctor,origen) VALUES (?,?,?,?,?,?,?,?,?)";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1,res.getNombre_paciente());
            ps.setString(2, res.getTipo_identificacion());
            ps.setString(3, res.getNum_identificacion());
            ps.setString(4, res.getExamen());
            ps.setDouble(5, res.getCostxexamen());
           ps.setString(6,res.getFecha_coleccion());
            ps.setString(7,res.getFecha_validacion());
            ps.setString(8,res.getDoctor());
            ps.setString(9,res.getOrigen());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return false;
    }
     public List<Resultado> BuscarResultadxNomb(String nombre)
     {
         String sql = "SELECT id_exam,nombre_paciente,tipo_identificacion,num_identificacion,examen,fecha_coleccion,fecha_validacion "
                 + "FROM resultados WHERE nombre_paciente LIKE ?";
         List<Resultado> listExam = new ArrayList<>();
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ps.setString(1,"%"+nombre+"%");
             ResultSet rs = ps.executeQuery();
             while(rs.next())
             {
                 Resultado result = new Resultado();
                 result.setId_exam(rs.getInt("id_exam"));
                 result.setNombre_paciente(rs.getString("nombre_paciente"));
                 result.setTipo_identificacion(rs.getString("tipo_identificacion"));
                 result.setNum_identificacion(rs.getString("num_identificacion"));
                 result.setExamen(rs.getString("examen"));
                 String fechaHoraStr = rs.getString("fecha_coleccion").replace("T"," ");
                 result.setFecha_coleccion(fechaHoraStr);
                 result.setFecha_validacion(rs.getString("fecha_validacion"));
                 listExam.add(result);
             }
             
         } catch (Exception e) {
             System.out.println(e.getMessage());
             e.printStackTrace();
         }
         return listExam;
     }
     
      public List<Resultado> BuscarResultadoxCed(String cedula)
     {
         String sql = "SELECT id_exam,nombre_paciente,tipo_identificacion,num_identificacion,examen,fecha_coleccion,fecha_validacion "
                 + "FROM resultados WHERE num_identificacion = ?";
         List<Resultado> listExam = new ArrayList<>();
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ps.setString(1,cedula);
             ResultSet rs = ps.executeQuery();
             while(rs.next())
             {
                 Resultado result = new Resultado();
                 result.setId_exam(rs.getInt("id_exam"));
                 result.setNombre_paciente(rs.getString("nombre_paciente"));
                 result.setTipo_identificacion(rs.getString("tipo_identificacion"));
                 result.setNum_identificacion(rs.getString("num_identificacion"));
                 result.setExamen(rs.getString("examen"));
                 String fechaHoraStr = rs.getString("fecha_coleccion").replace("T"," ");
                 result.setFecha_coleccion(fechaHoraStr);
                 result.setFecha_validacion(rs.getString("fecha_validacion"));
                 listExam.add(result);
             }
             
         } catch (Exception e) {
             System.out.println(e.getMessage());
             e.printStackTrace();
         }
         return listExam;
     }
      
      public boolean ActualizarValidacion(String fecha_validacion,int id_exam)
      {
          String sql = "UPDATE resultados SET fecha_validacion = ? WHERE id_exam = ?";
          try (Connection cn = Conexion.getConnection();
              PreparedStatement ps = cn.prepareCall(sql)) 
          {
             
             ps.setString(1,fecha_validacion);
             ps.setInt(2,id_exam);
             return ps.executeUpdate()>0;
             
          } catch (Exception e) {
              System.out.println(e.getMessage());
              e.printStackTrace();
          }
          return false;
      }
}
