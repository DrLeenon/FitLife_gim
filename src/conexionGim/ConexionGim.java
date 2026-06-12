package conexionGim;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionGim {
	    private static final String CONTROLADOR = "com.mysql.jdbc.Driver";
	    private static final String URL = "jdbc:mysql://localhost:3306/FitLife";
	    private static final String USUARIO = "root";
	    private static final String CLAVE = "poroto58063";
	    
	    static {
	        try {
	            Class.forName(CONTROLADOR);
	        } catch (ClassNotFoundException e) {
	            System.out.println("Error al cargar el Controlador");
	            e.printStackTrace();
	        }
	    }
	    
	    public Connection conectar() {
	    	Connection conexion = null;
	        try {
	            conexion = DriverManager.getConnection(URL, USUARIO, CLAVE);
	            System.out.println("Conexion exitosa!");
	        } catch (SQLException e) {
	            System.out.println("Error al conectar");
	            e.printStackTrace();
	        }
	        return conexion;
	        
	    }
}