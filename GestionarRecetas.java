import java.sql.*;
import programamenuproyecto.Connector;
import java.sql.Connection;
public class GestionarRecetas {

    
    public boolean registrarReceta(String nombre, String dniAutor, String categoria, int raciones,
                                   String ingredientes, String procedimiento) {
        Connection con = null;
        Statement st = null;
        try {
            Connector conector = new Connector();
            con = conector.ObtenerConexion();
            st = con.createStatement();

            String sql = "INSERT INTO Recetas (NombreReceta, DniAutor, Categoria, Raciones, Ingredientes, Procedimiento) " +
                         "VALUES('" + nombre + "','" + dniAutor + "','" + categoria + "'," + raciones + ",'" +
                         ingredientes + "','" + procedimiento + "')";
            int filas = st.executeUpdate(sql);

            return filas > 0; 

        } catch (Exception e) {
            System.out.println("Error al registrar receta: " + e.getMessage());
            return false;

        } finally {
            try {
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (Exception e) {}
        }
    }

    
    public boolean existeReceta(int idReceta) {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;
        boolean existe = false;

        try {
            Connector conector = new Connector();
            con = conector.ObtenerConexion();
            st = con.createStatement();

            String sql = "SELECT * FROM Recetas WHERE IdReceta=" + idReceta;
            rs = st.executeQuery(sql);

            if (rs.next()) {
                existe = true; 
            }

        } catch (Exception e) {
            System.out.println("Error al buscar receta: " + e.getMessage());

        } finally {
            try {
                if (rs != null) rs.close();
                if (st != null) st.close();
                if (con != null) con.close();
            } catch (Exception e) {}
        }

        return existe;
    }

    
    public ResultSet listarRecetas() {
        Connection con = null;
        Statement st = null;
        ResultSet rs = null;

        try {
            Connector conector = new Connector();
            con = conector.ObtenerConexion();
            st = con.createStatement();
            String sql = "SELECT * FROM Recetas";
            rs = st.executeQuery(sql);

            return rs; 

        } catch (Exception e) {
            System.out.println("Error al listar recetas: " + e.getMessage());
            return null;
        }
    }
}
