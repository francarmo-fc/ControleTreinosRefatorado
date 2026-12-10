package service;

import dao.RegistroTreinoDAO;
import model.RegistroTreino;
import java.sql.SQLException;
import java.util.List;

public class RegistroTreinoService {

    private RegistroTreinoDAO registroTreinoDAO;

    public RegistroTreinoService() {
        registroTreinoDAO = new RegistroTreinoDAO();
    }

    public void cadastrar(RegistroTreino registro) throws SQLException {

        if (registro.getUsuarioId() <= 0) {
            throw new IllegalArgumentException("Informe um usuário válido.");
        }

        if (registro.getTreinoId() <= 0) {
            throw new IllegalArgumentException("Informe um treino válido.");
        }

        registroTreinoDAO.inserir(registro);
    }

    public List<RegistroTreino> listar() throws SQLException {
        return registroTreinoDAO.listar();
    }
}