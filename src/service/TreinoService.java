package service;

import dao.TreinoDAO;
import model.Treino;
import java.sql.SQLException;
import java.util.List;

public class TreinoService {

    private TreinoDAO treinoDAO;

    public TreinoService() {
        treinoDAO = new TreinoDAO();
    }

    public void cadastrar(Treino treino) throws SQLException {

        if (treino.getNome() == null || treino.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do treino.");
        }

        treinoDAO.inserir(treino);
    }

    public List<Treino> listar() throws SQLException {
        return treinoDAO.listar();
    }
}