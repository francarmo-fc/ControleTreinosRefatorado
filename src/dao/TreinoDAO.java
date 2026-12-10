package dao;

import config.Conexao;
import model.Treino;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TreinoDAO {

    public void inserir(Treino treino) throws SQLException {

        String sql = "INSERT INTO treino (nome, descricao, duracao) VALUES (?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, treino.getNome());
            stmt.setString(2, treino.getDescricao());
            stmt.setInt(3, treino.getDuracao());

            stmt.executeUpdate();
        }
    }

    public List<Treino> listar() throws SQLException {

        List<Treino> lista = new ArrayList<>();

        String sql = "SELECT * FROM treino";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Treino treino = new Treino();

                treino.setId(rs.getInt("id"));
                treino.setNome(rs.getString("nome"));
                treino.setDescricao(rs.getString("descricao"));
                treino.setDuracao(rs.getInt("duracao"));

                lista.add(treino);
            }
        }

        return lista;
    }
}