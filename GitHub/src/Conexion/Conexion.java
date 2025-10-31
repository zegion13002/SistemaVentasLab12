package Conexion;

//Clase Conexion
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Conexion {
    Connection conn;
    String bd = "Lab12"; //Poner el nombre de la base de datos creada
    String url = "jdbc:mysql://localhost:3306/"; //Cambiar 3306 por el puerto que aparezca en XAMPP de MySQL
    String user = "root";
    String password = "";
    String driver = "com.mysql.cj.jdbc.Driver";
    
    public Conexion() {
    }
    
    public Connection getConexion(){
        try {
            Class.forName(driver);
            conn = DriverManager.getConnection(url+bd, user, password);
        } catch (ClassNotFoundException | SQLException ex) {
            Logger.getLogger(Conexion.class.getName()).log(Level.SEVERE, null, ex);
        }
        return conn;
    }

    public Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}