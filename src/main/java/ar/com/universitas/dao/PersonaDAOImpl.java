package ar.com.universitas.dao;

import ar.com.universitas.modelo.Persona;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PersonaDAOImpl implements PersonaDAO {
    @Override
    public void insertar(Persona p) throws Exception {
        String sql = "INSERT INTO persona (nombre, apellido, email) VALUES (?,?,?)";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setString(3, p.getEmail());
            ps.executeUpdate();
        }
    }
    @Override
    public List<Persona> listarTodos() throws Exception {
        List<Persona> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, email FROM persona ORDER BY id DESC";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Persona(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("apellido"),
                    rs.getString("email")
                ));
            }
        }
        return lista;
    }
    @Override
    public void actualizar(Persona p) throws Exception {
        String sql = "UPDATE persona SET nombre=?, apellido=?, email=? WHERE id=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getApellido());
            ps.setString(3, p.getEmail());
            ps.setInt(4, p.getId());
            ps.executeUpdate();
        }
    }
    @Override
    public void eliminar(int id) throws Exception {
        String sql = "DELETE FROM persona WHERE id=?";
        try (Connection con = Conexion.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
 
}
