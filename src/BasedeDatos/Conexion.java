

package BasedeDatos;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {
    protected Connection conn;

    public Connection getConexion(){
        try {
        Class.forName("com.mysql.cj.jdbc.Driver"); // Cargar el driver
        
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/prueba1", "root", "");
        System.out.println("Conexión exitosa a la base de datos.");
    } catch (ClassNotFoundException ex) {
        System.out.println("Driver no encontrado: " + ex.getMessage());
    } catch (SQLException ex) {
        System.out.println("Error al conectar a la base de datos: " + ex.getMessage());
    }
    return conn; 
}

    // Método para cerrar la conexión
    public void cerrarConexion() {
        if (conn != null) {
            try {
                conn.close();
               // System.out.println("Conexión cerrada correctamente.");
            } catch (SQLException e) {
                Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, e);
            }
        }
    }

    // Método para probar la conexión
    public static void main(String[] args) {
        Conexion conexion = new Conexion();
        Connection conn = conexion.getConexion();

        if (conn != null) {
            // Hacer algo, como una consulta simple para comprobar la conexión
            try (Statement stmt = conn.createStatement()) {
                ResultSet rs = stmt.executeQuery("SELECT 1");
                if (rs.next()) {
                 //   System.out.println("Prueba de conexión ejecutada correctamente: " + rs.getInt(1));
                }
            } catch (SQLException e) {
                e.printStackTrace();
            } finally {
                // Cerrar la conexión al final
                conexion.cerrarConexion();
            }
        }
    }
}



