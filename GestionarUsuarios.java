package programamenuproyecto;

import programamenuproyecto.Connector;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;


public class GestionarUsuarios {

     public boolean registrarUsuario(String dni, String nombre, String apellido, String contrasena) {
        Connection con = null;
        Statement st = null;

        try {
            Connector conector = new Connector();
            con = conector.ObtenerConexion();
            st = con.createStatement();

            String sql = "INSERT INTO usuarios VALUES('" + dni + "','" + nombre + "','" + apellido + "','" + contrasena + "')";
            int filas = st.executeUpdate(sql);

            return filas > 0;

        } catch (Exception e) {
            System.out.println("Error al registrar usuario: " + e.getMessage());
            return false;

        } finally {
            try {
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (Exception e) {}
        }
    }

    // INICIAR SESION (validar si dni y contrasena existen)
    public boolean verificarUsuario(String dni, String contrasena) {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            Connector conector = new Connector();
            con = conector.ObtenerConexion();
            st = con.createStatement();

            String sql = "SELECT * FROM usuarios WHERE dni='" + dni + "' AND contrasena='" + contrasena + "'";
            rs = st.executeQuery(sql);

            return rs.next();

        } catch (Exception e) {
            System.out.println("Error al verificar usuario: " + e.getMessage());
            return false;

        } finally {
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (Exception e) {}
        }
    }

    
   public boolean cambiarContrasena(String dni, String nuevaContrasena) {
    Connection con = null;
    Statement st = null;

    try {
        Connector conector = new Connector();
        con = conector.ObtenerConexion();
        st = con.createStatement();

        String sqlUpdate = "UPDATE usuarios SET contrasena='" + nuevaContrasena + "' WHERE dni='" + dni + "'";
        int filas = st.executeUpdate(sqlUpdate);

        return filas > 0; // Si actualizó al menos 1 fila, es correcto

    } catch (Exception e) {
        System.out.println("Error al cambiar contraseña: " + e.getMessage());
        return false;

    } finally {
        try {
            if (st != null) st.close();
            if (con != null) con.close();
        } catch (Exception e) {}
    }
   }
}