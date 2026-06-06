
package Modelo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class HallazgosDao {
    public boolean Registrarhallazgo(Hallazgos_resultados hr)
    {
        String sql = "INSERT INTO hallazgos_resultados(id,categoria,id_exam,hallazgo,resultado,rango) values(?,?,?,?,?,?)";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) 
        {
            ps.setInt(1,hr.getId_hallazgo());
            ps.setString(2, hr.getCategoria());
            ps.setInt(3,hr.getId_exam());
            ps.setString(4, hr.getHallazgo());
            ps.setString(5,hr.getResultado());
            ps.setString(6,hr.getRango());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
          
        }
        return false;
    }
    
      public boolean RegistrarPortalHalz(Hallazgos_resultados hr)
    {
        String sql = "INSERT INTO hallazgos_resultados(categoria,examen,hallazgo,rango) values(?,?,?,?)";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) 
        {
            ps.setString(1, hr.getCategoria());
             ps.setString(2, hr.getExamen());
            ps.setString(3,hr.getHallazgo());
            ps.setString(4,hr.getRango());
            return ps.executeUpdate()>0;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
          
        }
        return false;
    }
    
    public List<Hallazgos_resultados> ListaHallazgo(int id_exam)
    {
        List<Hallazgos_resultados> listahallazgo = new ArrayList<>();
        String sql = "SELECT * FROM hallazgos_resultados WHERE id_exam = ?";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql);
            )
        {
            ps.setInt(1, id_exam);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Hallazgos_resultados hallazgos = new Hallazgos_resultados();
                hallazgos.setCategoria(rs.getString("categoria"));
                hallazgos.setId_exam(rs.getInt("id_exam"));
                hallazgos.setId_hallazgo(rs.getInt("id"));
                hallazgos.setHallazgo(rs.getString("hallazgo"));
                hallazgos.setResultado(rs.getString("resultado"));
                hallazgos.setRango(rs.getString("rango"));
                listahallazgo.add(hallazgos);
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return listahallazgo;
    }
    public int UltimoIDHallz()
    {
        String sql = "SELECT MAX(id) AS UltimoID FROM hallazgos_resultados";
        int ultimoid = 0;
        try(Connection cn = Conexion.getConnection();
           PreparedStatement ps = cn.prepareStatement(sql);
           ResultSet rs = ps.executeQuery()) 
        {
            if(rs.next())
            {
                ultimoid = rs.getInt("UltimoID");
                
            }
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return ultimoid;
    }
    
 public boolean ActualizarHallz(int id_exam,String categoria,String hallazgo,String rango)
    {
        String sql = "UPDATE hallazgos_resultados SET categoria = ?,hallazgo = ?, rango = ? WHERE id_exam = ?";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql)) 
        {
            ps.setString(1, categoria);
            ps.setString(2,hallazgo);
            ps.setString(3,rango);
            ps.setInt(4,id_exam);
           return ps.executeUpdate()>0;
            
        } catch (Exception e) 
        {
            JOptionPane.showMessageDialog(null,"Error al actualizar hallza \n"+e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
            return false;
        }
    }
 
   public boolean ActualizarHallzPortal(Hallazgos_resultados hr)
    {
        String sql = "UPDATE hallazgos_resultados SET categoria = ?,examen = ?,hallazgo = ?,rango = ? WHERE id = ?";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql)) 
        {
            ps.setString(1,hr.getCategoria());
            ps.setString(2,hr.getExamen());
            ps.setString(3,hr.getHallazgo());
            ps.setString(4,hr.getRango());
            ps.setInt(5,hr.getId_hallazgo());
           return ps.executeUpdate()>0;
            
        } catch (Exception e) 
        {
            JOptionPane.showMessageDialog(null,"Error al actualizar hallza \n"+e.getMessage(),
                    "ERROR",JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
          return false;
    }
 public List<Hallazgos_resultados> BuscarHallaz(String cat, String exam)
     {
         String sql = "SELECT id,categoria,examen,hallazgo,rango FROM hallazgos_resultados WHERE categoria = ? AND examen = ?";
         List<Hallazgos_resultados> listHalz = new ArrayList<>();
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ps.setString(1,cat);
             ps.setString(2,exam);
             ResultSet rs = ps.executeQuery();
             while(rs.next())
             {
                 Hallazgos_resultados hr = new Hallazgos_resultados();
                 hr.setId_hallazgo(rs.getInt("id"));
                 hr.setCategoria(rs.getString("categoria"));
                 hr.setExamen(rs.getString("examen"));
                 hr.setHallazgo(rs.getString("hallazgo"));
                 hr.setRango(rs.getString("rango"));
                 listHalz.add(hr);
             }
             
         } catch (Exception e) {
             System.out.println(e.getMessage());
             e.printStackTrace();
         }
         return listHalz;
     }
 
 public List<Hallazgos_resultados>ListarTodos()
     {
         String sql = "SELECT DISTINCT id,categoria,examen,hallazgo,rango FROM hallazgos_resultados";
         List<Hallazgos_resultados> listHalz = new ArrayList<>();
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ResultSet rs = ps.executeQuery();
             while(rs.next())
             {
                 Hallazgos_resultados hr = new Hallazgos_resultados();
                 hr.setId_hallazgo(rs.getInt("id"));
                 hr.setCategoria(rs.getString("categoria"));
                 hr.setExamen(rs.getString("examen"));
                 hr.setHallazgo(rs.getString("hallazgo"));
                 hr.setRango(rs.getString("rango"));
                 listHalz.add(hr);
             }
             
         } catch (Exception e) {
             System.out.println(e.getMessage());
             e.printStackTrace();
         }
         return listHalz;
     }
 public List<Hallazgos_resultados>TodasCategoria()
     {
         String sql = "SELECT DISTINCT categoria FROM hallazgos_resultados";
         List<Hallazgos_resultados> listHalz = new ArrayList<>();
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ResultSet rs = ps.executeQuery();
             while(rs.next())
             {
                 Hallazgos_resultados hr = new Hallazgos_resultados();
                 hr.setCategoria(rs.getString("categoria"));
                 listHalz.add(hr);
             }
             
         } catch (Exception e) {
             System.out.println(e.getMessage());
             e.printStackTrace();
         }
         return listHalz;
     }
 public List<Hallazgos_resultados> BuscarHallaz(String cat)
     {
         String sql = "SELECT DISTINCT categoria,examen FROM hallazgos_resultados WHERE categoria = ?";
         List<Hallazgos_resultados> listHalz = new ArrayList<>();
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ps.setString(1,cat);
             ResultSet rs = ps.executeQuery();
             while(rs.next())
             {
                 Hallazgos_resultados hr = new Hallazgos_resultados();
                 hr.setCategoria(rs.getString("categoria"));
                 hr.setExamen(rs.getString("examen"));
                 listHalz.add(hr);
             }
             
         } catch (Exception e) {
             System.out.println(e.getMessage());
             e.printStackTrace();
         }
         return listHalz;
     }
 
 public List<Hallazgos_resultados> BuscarHallazxEx(String ex)
     {
         String sql = "SELECT DISTINCT hallazgo FROM hallazgos_resultados WHERE examen = ?";
         List<Hallazgos_resultados> listHalz = new ArrayList<>();
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ps.setString(1,ex);
             ResultSet rs = ps.executeQuery();
             while(rs.next())
             {
                 Hallazgos_resultados hr = new Hallazgos_resultados();
                 hr.setHallazgo(rs.getString("hallazgo"));
                 listHalz.add(hr);
             }
             
         } catch (Exception e) {
             System.out.println(e.getMessage());
             e.printStackTrace();
         }
         return listHalz;
     }
 public List<Hallazgos_resultados> BuscarRangoxHalz(String cat,String ex,String halz)
     {
         String sql = "SELECT rango FROM hallazgos_resultados WHERE categoria = ? AND examen = ? AND hallazgo = ?";
         List<Hallazgos_resultados> listHalz = new ArrayList<>();
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ps.setString(1,cat);
             ps.setString(2, ex);
             ps.setString(3, halz);
             ResultSet rs = ps.executeQuery();
             while(rs.next())
             {
                 Hallazgos_resultados hr = new Hallazgos_resultados();
                 hr.setRango(rs.getString("rango"));
                 listHalz.add(hr);
             }
             
         } catch (Exception e) {
             System.out.println(e.getMessage());
             e.printStackTrace();
         }
         return listHalz;
     }
 
 public List<Hallazgos_resultados> BuscarIDHalz(String cat,String ex,String halz,String rango)
     {
         String sql = "SELECT id FROM hallazgos_resultados WHERE categoria = ? AND examen = ? AND hallazgo = ? AND rango = ?";
         List<Hallazgos_resultados> listHalz = new ArrayList<>();
         try(Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
         {
             ps.setString(1,cat);
             ps.setString(2, ex);
             ps.setString(3, halz);
             ps.setString(4, rango);
             ResultSet rs = ps.executeQuery();
             if(rs.next())
             {
                 Hallazgos_resultados hr = new Hallazgos_resultados();
                 hr.setId_hallazgo(rs.getInt("id"));
                 listHalz.add(hr);
             }
             
         } catch (Exception e) {
             System.out.println(e.getMessage());
             e.printStackTrace();
         }
         return listHalz;
     }
 
 
}
