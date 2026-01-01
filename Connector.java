package programamenuproyecto;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connector {
    
    
    public Connection ObtenerConexion() {
        Connection con = null; 

        try {
            
            String url = "jdbc:mysql://localhost:3306/recetario"; 
            String user = "root";
            String password = "1234567B"; 

            con = DriverManager.getConnection(url, user, password);
            


        } catch (SQLException e) {
            System.err.println("Error al establecer la conexión: " + e.getMessage());
        }
        return con;
    }
    
    
    public static void main(String[] args) {
        Connector conector = new Connector();
        Connection testCon = conector.ObtenerConexion();
        
        if (testCon != null) {
            System.out.println("Conexión exitosa y objeto obtenido.");
            try {
                testCon.close(); 
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Fallo al obtener la conexión.");
        }
    }
}