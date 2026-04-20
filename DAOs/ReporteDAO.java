package DAOs;

import lib.DatabaseConnection;
import model.Reporte;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReporteDAO {
    private Connection connection;

    public ReporteDAO() {
        this.connection = DatabaseConnection.getInstance().getConnection();
    }

    public boolean insertar(Reporte reporte) {
        String sql = "INSERT INTO reportes (id_reporte, fecha_generacion, tipo, contenido) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, reporte.getIdReporte());
            stmt.setDate(2, new java.sql.Date(reporte.getFechaGeneracion().getTime()));
            stmt.setString(3, reporte.getTipo());
            stmt.setString(4, reporte.getContenido());
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar reporte: " + e.getMessage());
            return false;
        }
    }

    public Reporte buscarPorId(String id) {
        String sql = "SELECT * FROM reportes WHERE id_reporte = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new Reporte(
                    rs.getString("id_reporte"),
                    rs.getDate("fecha_generacion"),
                    rs.getString("tipo")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar reporte: " + e.getMessage());
        }
        return null;
    }

    public List<Reporte> listarTodos() {
        List<Reporte> reportes = new ArrayList<>();
        String sql = "SELECT * FROM reportes ORDER BY fecha_generacion DESC";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                reportes.add(new Reporte(
                    rs.getString("id_reporte"),
                    rs.getDate("fecha_generacion"),
                    rs.getString("tipo")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar reportes: " + e.getMessage());
        }
        return reportes;
    }

    public List<Reporte> buscarPorTipo(String tipo) {
        List<Reporte> reportes = new ArrayList<>();
        String sql = "SELECT * FROM reportes WHERE tipo = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, tipo);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                reportes.add(new Reporte(
                    rs.getString("id_reporte"),
                    rs.getDate("fecha_generacion"),
                    rs.getString("tipo")
                ));
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar reportes por tipo: " + e.getMessage());
        }
        return reportes;
    }

    public boolean eliminar(String id) {
        String sql = "DELETE FROM reportes WHERE id_reporte = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar reporte: " + e.getMessage());
            return false;
        }
    }
}