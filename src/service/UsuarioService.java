package service;

import dao.UsuarioDAO;
import model.Usuario;
import java.sql.SQLException;
import java.util.List;

public class UsuarioService {

    private UsuarioDAO usuarioDAO;

    public UsuarioService() {
        usuarioDAO = new UsuarioDAO();
    }

    public void cadastrar(Usuario usuario) throws SQLException {

        if (usuario.getNome() == null || usuario.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do usuário.");
        }

        if (usuario.getEmail() == null || usuario.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o e-mail do usuário.");
        }

        usuarioDAO.inserir(usuario);
    }

    public List<Usuario> listar() throws SQLException {
        return usuarioDAO.listar();
    }
}