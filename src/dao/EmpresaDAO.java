package dao;

import conexion.ConexionBD;
import modelo.Empresa;
import java.sql.*;

public class EmpresaDAO {

    public void insertar(Empresa empresa) {
        String sql = "INSERT INTO empresa (nombre, ubicacion) VALUES (?, ?)";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, empresa.getNombre());
            ps.setString(2, empresa.getUbicacion());
            ps.executeUpdate();

            System.out.println("Empresa registrada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al insertar empresa: " + e.getMessage());
        }
    }

    public void listar() {
        String sql = "SELECT * FROM empresa";

        try (Connection conexion = ConexionBD.conectar();
             Statement st = conexion.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id_empresa"));
                System.out.println("Nombre: " + rs.getString("nombre"));
                System.out.println("Ubicación: " + rs.getString("ubicacion"));
                System.out.println("----------------------");
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar empresas: " + e.getMessage());
        }
    }

    public void actualizar(Empresa empresa) {
        String sql = "UPDATE empresa SET nombre = ?, ubicacion = ? WHERE id_empresa = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setString(1, empresa.getNombre());
            ps.setString(2, empresa.getUbicacion());
            ps.setInt(3, empresa.getIdEmpresa());
            ps.executeUpdate();

            System.out.println("Empresa actualizada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al actualizar empresa: " + e.getMessage());
        }
    }

    public void eliminar(int idEmpresa) {
        String sql = "DELETE FROM empresa WHERE id_empresa = ?";

        try (Connection conexion = ConexionBD.conectar();
             PreparedStatement ps = conexion.prepareStatement(sql)) {

            ps.setInt(1, idEmpresa);
            ps.executeUpdate();

            System.out.println("Empresa eliminada correctamente.");

        } catch (SQLException e) {
            System.out.println("Error al eliminar empresa: " + e.getMessage());
        }
    }
}