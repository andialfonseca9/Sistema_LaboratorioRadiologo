
package Modelo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class UsuariosDao {
    public boolean RegistrarUsuario(Usuarios user)
    {
        String sql = "INSERT INTO usuarios(nombre,apellido,nombre_usuario,contrasena,telefono) VALUES (?,?,?,?,?)";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1, user.getNombre());
            ps.setString(2, user.getApellido());
            ps.setString(3, user.getUser_name());
            ps.setString(4, user.getContrasena());
            ps.setLong(5,user.getTelefono());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public boolean VerificadorUsuario(String user, String pass)
    {
        String sql = "SELECT * FROM usuarios WHERE nombre_usuario = ? AND contrasena =?";
        try (Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1, user);
            ps.setString(2, pass);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next())
            {
                return true;
            }
            
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public String RecuperarPass(String username)
    {
        String sql = "SELECT contrasena FROM usuarios WHERE nombre_usuario = ?";
        String pass = "";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next())
            {
              pass = rs.getString("contrasena");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return pass;
    }
    
    public String RecuperarUsername(String nombre, String apellido,long cel)
    {
        String sql = "SELECT nombre_usuario FROM usuarios WHERE nombre = ? AND apellido = ? AND telefono = ?";
        String username = "";
        try (Connection cn = Conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1, nombre);
            ps.setString(2, apellido);
            ps.setLong(3, cel);
            ResultSet rs = ps.executeQuery();
            
            if(rs.next())
            {
              username = rs.getString("nombre_usuario");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
        return username;
    }
    public boolean CambiarPass(String nombreUsua,String Pass)
    {
        String sql = "UPDATE usuarios SET contrasena = ? WHERE nombre_usuario = ?";
        try(Connection cn = Conexion.getConnection();
           PreparedStatement ps = cn.prepareStatement(sql))
        {
           ps.setString(1,Pass);
           ps.setString(2,nombreUsua);
           return ps.executeUpdate() > 0;
            
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    public boolean EliminarUser(String username, String pass)
    {
        String sql = "DELETE FROM usuarios WHERE nombre_usuario = ? AND contrasena = ?";
        try(Connection cn = Conexion.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql))
        {
           ps.setString(1,username);
           ps.setString(2,pass);
           return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
}
