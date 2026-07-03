package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // URL de la base de datos
    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/contaminacion?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";

    // Usuario de MySQL
    private static final String USUARIO = "root";

    // Escribe aquí la contraseña de tu usuario root
    private static final String PASSWORD = "Cristiano.7";

    public static Connection conectar() {

        Connection conexion = null;

        try {
            // Cargar el driver de MySQL
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Establecer la conexión
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);

            System.out.println("Conexión exitosa a MySQL.");

        } catch (ClassNotFoundException e) {
            System.out.println("Error: No se encontró el Driver JDBC.");
        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }

        return conexion;
    }
}