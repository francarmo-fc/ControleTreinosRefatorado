package service;

import dao.ExercicioDAO;
import model.Exercicio;
import java.sql.SQLException;
import java.util.List;

public class ExercicioService {

    private ExercicioDAO exercicioDAO;

    public ExercicioService() {
        exercicioDAO = new ExercicioDAO();
    }

    public void cadastrar(Exercicio exercicio) throws SQLException {

        if (exercicio.getNome() == null || exercicio.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Informe o nome do exercício.");
        }

        exercicioDAO.inserir(exercicio);
    }

    public List<Exercicio> listar() throws SQLException {
        return exercicioDAO.listar();
    }
}