package com.vianna.dao;

import com.vianna.model.Usuario;

import java.sql.*;

public class UsuarioDAO {

    // URL de conexão JDBC. Altere 'sua_base_de_dados' para o nome do DB que você criou.
    static final String DB_URL = "jdbc:mysql://localhost:3306/sua_base_de_dados";

    // Nome do usuário de login do banco de dados
    static final String USER = "admin";

    // Senha do usuário do banco de dados
    static final String PASS = "123456";

    public boolean criarUsuario(Usuario usuario) {

        String criarQuery = "INSERT INTO Usuarios (id,nome, email, senha) VALUES (?,?, ?, ?)";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pst = conn.prepareStatement(criarQuery)) {

            pst.setString(1, String.valueOf(usuario.getId()));
            pst.setString(2, usuario.getNome());
            pst.setString(3, usuario.getEmail());
            pst.setString(4, usuario.getSenha());

            int rowsAffected = pst.executeUpdate();

            return rowsAffected > 0;

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage() + "Erro ao criar usuario");
        }
    }

    public Usuario buscarUsuarioPorEmail(String email) {

        String buscarQuery = "SELECT * FROM Usuarios WHERE email = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pst = conn.prepareStatement(buscarQuery)) {

            pst.setString(1, email);
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                Usuario usuarioEncontrado = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("senha")
                );
                return usuarioEncontrado;
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar usuário.", e);
        }
    }


    public Usuario buscarUsuarioPorId(int id) {

        String buscarQuery = "SELECT * FROM Usuarios WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pst = conn.prepareStatement(buscarQuery)) {

            pst.setString(1, String.valueOf(id));
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                Usuario usuarioEncontrado = new Usuario(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("email"),
                        rs.getString("senha")
                );
                return usuarioEncontrado;
            }
            return null;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar usuário.", e);
        }
    }

    public boolean deletarUsuarioPorId(int id) {
        String deletarQuery = "DELETE FROM Usuarios WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pst = conn.prepareStatement(deletarQuery)) {

            pst.setString(1, String.valueOf(id));

            int rowsAffected = pst.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar usuário.", e);
        }
    }

    public boolean alterarUsuario(int idOriginal, Usuario alteracaoUsuario) {
        String alterarQuery = "UPDATE Usuarios SET nome = ?, email = ? , senha = ? WHERE id = ?";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             PreparedStatement pst = conn.prepareStatement(alterarQuery)) {

            Usuario usuarioOriginal = buscarUsuarioPorId(idOriginal);

            if(usuarioOriginal != null){
                pst.setString(1, alteracaoUsuario.getNome() == null ? usuarioOriginal.getNome() : alteracaoUsuario.getNome() );
                pst.setString(2, alteracaoUsuario.getEmail() == null ? usuarioOriginal.getEmail() : alteracaoUsuario.getEmail() );
                pst.setString(3, alteracaoUsuario.getSenha() == null ? usuarioOriginal.getSenha() : alteracaoUsuario.getSenha() );
                pst.setString(4, String.valueOf(idOriginal));

                int rowsAffected = pst.executeUpdate();

                return rowsAffected > 0;

            }else {
                throw new RuntimeException("Usuario nao encontrado");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar usuário.", e);
        }

    }

    public void criarTabelaUsuario() {
        String criarTabelaSQL = "CREATE TABLE IF NOT EXISTS Usuarios ("
                + "id INT NOT NULL, "
                + "nome VARCHAR(100) NOT NULL, "
                + "email VARCHAR(255) NOT NULL UNIQUE, "
                + "senha VARCHAR(255) NOT NULL, "
                + "PRIMARY KEY (id)"
                + ");";

        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
             Statement stmt = conn.createStatement()) {

            stmt.execute(criarTabelaSQL);

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar a tabela 'Usuarios': " + e.getMessage(), e);
        }
    }

}
