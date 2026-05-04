package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import modelo.Usuario;
import util.ConexionBD;

public class UsuarioDAO {

    public String validarCampos(String email, String username) {
        String sql = "SELECT email, username FROM usuarios WHERE email = ? OR username = ?";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, email);
            ps.setString(2, username);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                if (email.equals(rs.getString("email")))       return "email";
                if (username.equals(rs.getString("username"))) return "username";
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return "error_db";
        }
        return "ok";
    }

    public boolean insertarUsuario(Usuario u) {
        String sql = "INSERT INTO usuarios (name, lastname, email, username, password) VALUES (?,?,?,?,?)";
        try (Connection con = ConexionBD.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, u.getName());
            ps.setString(2, u.getLastName());
            ps.setString(3, u.getEmail());
            ps.setString(4, u.getUserName());
            ps.setString(5, u.getPassword());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
