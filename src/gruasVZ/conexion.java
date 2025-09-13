/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gruasVZ;
import java.sql.*;
import javax.swing.JOptionPane;
/**
 *
 * @author laptop46
 */
public class conexion {
    public static Connection getConnection() {
                    String url = "jdbc:sqlserver://127.0.0.1:1433;"
                    + "database=BD_GruasV;"
                    + "user=sa;"
                    + "password=admin;"
                    + "encrypt=true;"
                    + "trustServerCertificate=true;";
                    
        try {
            
        Connection con = DriverManager.getConnection(url);

            
            
            return con;
        } catch (SQLException ex) {
            ex.printStackTrace(); // Imprime detalles de la excepción en la consola
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
            return null;
        }

    }
}
