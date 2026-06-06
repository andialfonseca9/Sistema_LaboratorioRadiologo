
package Modelo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class ExamenDao {
   
    public boolean RegistrarExamen(Examen ex)
    {
        String sql = "INSERT INTO examen(id,categoria,nombre,costo) VALUES (?,?,?,?)";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setInt(1,ex.getId_examen());
            ps.setString(2,ex.getCategoria());
            ps.setString(3,ex.getNombre());
            ps.setInt(4,ex.getCosto());
           
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
             System.out.println(" Error al registrar Examen \n" + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    public List<Examen> ListarExamen()
    {
       List<Examen> listaExam = new ArrayList<>();
       String sql = "SELECT * FROM examen";
       
        try (Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery())
        {
            while (rs.next())
            {
                Examen ex = new Examen();
                ex.setId_examen(rs.getInt("id"));
                ex.setNombre(rs.getString("nombre"));
                ex.setCategoria(rs.getString("categoria"));
                ex.setCosto(rs.getInt("costo"));
              
                listaExam.add(ex);
            }
            return listaExam;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error al Listar Examen: \n"+e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
        return listaExam;
    }
             public boolean ActualizarExamen(Examen ex)
    {
        String sql = "UPDATE examen SET categoria = ?,nombre = ?,costo = ? WHERE id = ?";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql)) 
        {
            ps.setString(1, ex.getCategoria());
            ps.setString(2,ex.getNombre());
            ps.setInt(3,ex.getCosto());
           ps.setInt(4,ex.getId_examen());
           return ps.executeUpdate()>0;
            
        } catch (Exception e) 
        {
            JOptionPane.showMessageDialog(null,"Error al actualizar pacientes \n"+e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }
             
               public boolean ActualizarCategoria(String categoriaAntg,String categoriaNuev)
    {
        String sql = "UPDATE examen SET categoria = ? WHERE categoria = ?";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql)) 
        {
            ps.setString(1, categoriaNuev);
            ps.setString(2,categoriaAntg);
           return ps.executeUpdate()>0;
            
        } catch (Exception e) 
        {
            JOptionPane.showMessageDialog(null,"Error al actualizar pacientes \n"+e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }
            public boolean EliminarExamen(int id)
    {
        String sql = "DELETE FROM examen where id = ?";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Error eliminando Examen\n" + e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }
       
        public boolean EliminarExamenes()
    {
        String sql = "DELETE FROM examen";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql))
        {
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Error eliminando todos los examentes\n" + e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }
            public int UltimoID()
            {
                String sql = "SELECT MAX(id) AS ULTIMOID FROM examen";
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
     public List<Examen> ListaExmXCateg()
     {
         List<Examen> listEx = new ArrayList<>();
         String sql = "SELECT DISTINCT categoria FROM examen";
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) 
         {
            ResultSet rs = ps.executeQuery();
            
            while(rs.next())
            {
                Examen ex = new Examen();
                ex.setCategoria(rs.getString("categoria"));
                listEx.add(ex);
            }
            return listEx;
             
         } catch (Exception e) {
             JOptionPane.showMessageDialog(null,"Error enlistando categorias de la tabla examen","ERROR INESPERADO",JOptionPane.WARNING_MESSAGE);
             e.printStackTrace();
         }
         return listEx;
     } 
     public List<Examen> ListaExmXCateg(String categoria)
     {
         List<Examen> listEx = new ArrayList<>();
         String sql = "SELECT*FROM examen WHERE categoria = ?";
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) 
         {
            ps.setString(1,categoria);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next())
            {
                Examen ex = new Examen();
                ex.setId_examen(rs.getInt("id"));
                ex.setCategoria(rs.getString("categoria"));
                ex.setNombre(rs.getString("nombre"));
                ex.setCosto(rs.getInt("costo"));
                listEx.add(ex);
            }
            return listEx;
             
         } catch (Exception e) {
             JOptionPane.showMessageDialog(null,"ERROR ENCONTRANDO SEGUROS POR CATEGORIA","ERROR INESPERADO",JOptionPane.WARNING_MESSAGE);
             e.printStackTrace();
         }
         return listEx;
     }
     public List<Examen> LlenarCobEx(String categoria)
     {
         List<Examen> listEx = new ArrayList<>();
         String sql = "SELECT DISTINCT nombre FROM examen WHERE categoria = ?";
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) 
         {
             ps.setString(1, categoria);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next())
            {
                Examen ex = new Examen();
                ex.setNombre(rs.getString("nombre"));
                listEx.add(ex);
            }
            return listEx;
             
         } catch (Exception e) {
             JOptionPane.showMessageDialog(null,"Error enlistando Examenes por categoria","ERROR INESPERADO",JOptionPane.WARNING_MESSAGE);
             e.printStackTrace();
         }
         return listEx;
     } 
     public int LlenarCobCosto(String examen)
     {
         int costo = 0;
         String sql = "SELECT costo FROM examen WHERE nombre = ?";
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ps.setString(1,examen);
             ResultSet rs = ps.executeQuery();
             if(rs.next())
             {
                 costo = rs.getInt("costo");
             }
             return costo;
         } catch (Exception e) {
             JOptionPane.showMessageDialog(null,e.getMessage());
             e.printStackTrace();
         }
         return costo;
     }
           
}
