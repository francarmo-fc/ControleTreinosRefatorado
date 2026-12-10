package dao;

import config.Conexao;
import model.Exercicio;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ExercicioDAO {

    public void inserir(Exercicio exercicio) throws SQLException {

        String sql = "INSERT INTO exercicio (nome, descricao) VALUES (?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, exercicio.getNome());
            stmt.setString(2, exercicio.getDescricao());

            stmt.executeUpdate();
        }
    }

    public List<Exercicio> listar() throws SQLException {

        List<Exercicio> lista = new ArrayList<>();

        String sql = "SELECT * FROM exercicio";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Exercicio exercicio = new Exercicio();

                exercicio.setId(rs.getInt("id"));
                exercicio.setNome(rs.getString("nome"));
                exercicio.setDescricao(rs.getString("descricao"));

                lista.add(exercicio);
            }
        }

        return lista;
    }
}