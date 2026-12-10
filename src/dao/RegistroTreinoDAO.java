package dao;

import config.Conexao;
import model.RegistroTreino;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RegistroTreinoDAO {

    public void inserir(RegistroTreino registro) throws SQLException {

        String sql = "INSERT INTO registro_treino "
                + "(usuario_id, treino_id, data, observacao) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, registro.getUsuarioId());
            stmt.setInt(2, registro.getTreinoId());
            stmt.setString(3, registro.getData());
            stmt.setString(4, registro.getObservacao());

            stmt.executeUpdate();
        }
    }

    public List<RegistroTreino> listar() throws SQLException {

        List<RegistroTreino> lista = new ArrayList<>();

        String sql = "SELECT * FROM registro_treino";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                RegistroTreino registro = new RegistroTreino();

                registro.setId(rs.getInt("id"));
                registro.setUsuarioId(rs.getInt("usuario_id"));
                registro.setTreinoId(rs.getInt("treino_id"));
                registro.setData(rs.getString("data"));
                registro.setObservacao(rs.getString("observacao"));

                lista.add(registro);
            }
        }

        return lista;
    }
}