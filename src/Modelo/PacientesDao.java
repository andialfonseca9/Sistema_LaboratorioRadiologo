
package Modelo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
public class PacientesDao {
    
    public boolean RegistrarPacientes(Pacientes pat)
    {
        String sql = "INSERT INTO pacientes(num_identificacion,tipo_identificacion,nombre_paciente,sexo,fecha_nacimiento,edad,seguro,telefono,direccion) VALUES(?,?,?,?,?,?,?,?,?)";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1,pat.getNum_identificacion());
            ps.setString(2,pat.getTipo_identificacion());
            ps.setString(3,pat.getNombre_paciente());
            ps.setString(4,pat.getSexo());
            ps.setDate(5, java.sql.Date.valueOf(pat.getFecha()));
            ps.setInt(6,pat.getEdad());
            ps.setString(7,pat.getSeguro());
            ps.setString(8,pat.getTelefono());
            ps.setString(9,pat.getDireccion());
           
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
             JOptionPane.showMessageDialog(null, " Error al registrar Paciente \n" + e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }
    
       public List<Pacientes> ListarPacientes()
    {
       List<Pacientes> ListarPat = new ArrayList<>();
       String sql = "SELECT * FROM pacientes";
       
        try (Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery())
        {
            while (rs.next())
            {
                Pacientes pat = new Pacientes();
                pat.setNum_identificacion(rs.getString("num_identificacion"));
                pat.setTipo_identificacion(rs.getString("tipo_identificacion"));
                pat.setNombre_paciente(rs.getString("nombre_paciente"));
                pat.setSexo(rs.getString("sexo"));
               pat.setFecha(rs.getDate("fecha_nacimiento").toLocalDate());
               pat.setEdad(rs.getInt("edad"));
                pat.setSeguro(rs.getString("seguro"));
                pat.setTelefono(rs.getString("telefono"));
                pat.setDireccion(rs.getString("direccion"));
               
                ListarPat.add(pat);
            }
            return ListarPat;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error al enlistando pacientes: \n"+e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        return ListarPat;
    }
       
       public boolean ActualizarPaciente(Pacientes pat,String cedulaAntigua)
    {
        String sql = "UPDATE pacientes SET nombre_paciente = ?,sexo = ?,fecha_nacimiento = ?,edad = ?,seguro = ?,telefono = ?, direccion = ?, tipo_identificacion = ?,"
                + "num_identificacion = ? WHERE num_identificacion = ?";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql)) 
        {
            ps.setString(1, pat.getNombre_paciente());
            ps.setString(2,pat.getSexo());
            ps.setDate(3,java.sql.Date.valueOf(pat.getFecha()));
            ps.setInt(4,pat.getEdad());
            ps.setString(5,pat.getSeguro());
            ps.setString(6,pat.getTelefono());
            ps.setString(7,pat.getDireccion());
             ps.setString(8,pat.getTipo_identificacion());
            ps.setString(9,pat.getNum_identificacion());
            ps.setString(10,cedulaAntigua);
           return ps.executeUpdate()>0;
            
        } catch (Exception e) 
        {
            JOptionPane.showMessageDialog(null,"Error al actualizar pacientes \n"+e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }
       
        public boolean EliminarPacientes(String cedula)
    {
        String sql = "DELETE FROM pacientes where num_identificacion = ?";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1, cedula);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Error eliminando Paciente\n" + e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }
    
        public Pacientes BuscarPacientesxCedula(String cedula)
        {
            String sql = "SELECT * FROM pacientes where num_identificacion = ?";
            try(Connection cn = Conexion.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql);
                )
            {
                ps.setString(1,cedula);
                ResultSet rs = ps.executeQuery();
                if (rs.next())
                {
                     Pacientes pat = new Pacientes();
                    pat.setNum_identificacion(rs.getString("num_identificacion"));
                    pat.setTipo_identificacion(rs.getString("tipo_identificacion"));
                    pat.setNombre_paciente(rs.getString("nombre_paciente"));
                    pat.setSexo(rs.getString("sexo"));
                    pat.setFecha(rs.getDate("fecha_nacimiento").toLocalDate());
                    pat.setEdad(rs.getInt("edad"));
                    pat.setSeguro(rs.getString("seguro"));
                    pat.setTelefono(rs.getString("telefono"));
                    pat.setDireccion(rs.getString("direccion"));
                    return pat;
                }
                return null;
              
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error Encontrando Pacientes \n"+e.getMessage(),"Error",
                        JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
                
            }
            return null;
        }
        
         public List<Pacientes> BuscarPacientesxNomb(String nombre)
        {
            List<Pacientes> listPat = new ArrayList<>();
            String sql = "SELECT DISTINCT * FROM pacientes where nombre_paciente LIKE ?";
            try(Connection cn = Conexion.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql);
                )
            {
                ps.setString(1,"%"+nombre+"%");
                ResultSet rs = ps.executeQuery();
                while (rs.next())
                {
                    Pacientes pat = new Pacientes();
                    pat.setNum_identificacion(rs.getString("num_identificacion"));
                    pat.setTipo_identificacion(rs.getString("tipo_identificacion"));
                    pat.setNombre_paciente(rs.getString("nombre_paciente"));
                    pat.setSexo(rs.getString("sexo"));
                    pat.setFecha(rs.getDate("fecha_nacimiento").toLocalDate());
                    pat.setEdad(rs.getInt("edad"));
                    pat.setSeguro(rs.getString("seguro"));
                    pat.setTelefono(rs.getString("telefono"));
                    pat.setDireccion(rs.getString("direccion"));
                    listPat.add(pat);
                }
                return  listPat;
              
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error Encontrando Pacientes con el Nombre insertado \n"+e.getMessage(),"Error",
                        JOptionPane.ERROR_MESSAGE);
                e.printStackTrace();
                
            }
            return null;
        }
         
     public List<Pacientes> VerificarCedula()
        {
            List<Pacientes> listaCedulas = new ArrayList<>();
            String sql = "SELECT num_identificacion FROM pacientes";
            try(Connection cn = Conexion.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    Pacientes pat = new Pacientes();
                    pat.setNum_identificacion(rs.getString("num_identificacion"));
                    listaCedulas.add(pat);
                }
                return  listaCedulas;
              
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,e.getMessage());
                e.printStackTrace();
                
            }
            return listaCedulas;
        }
       public boolean ActualizarEdad()
       {
       String sql = "UPDATE pacientes SET edad = TIMESTAMPDIFF(YEAR, fecha_nacimiento, CURDATE())";
             try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
             {
             System.out.println("Edades actualizadas correctamente");
             return ps.executeUpdate()> 0;
             
             } 
             catch (Exception e) 
             {
             e.printStackTrace();
             return false;
             }
       }
}
