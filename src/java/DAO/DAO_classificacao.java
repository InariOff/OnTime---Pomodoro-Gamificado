package DAO;

import Model.User;
import Model.Classificacao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Util.Conexao;

public class DAO_classificacao {

    public boolean cadastrarClassificacao(Classificacao c) throws ClassNotFoundException, SQLException, Exception {
        Connection con = Conexao.getConexao();
        String SQL = "insert into classificacao (nome_class, cpf_criador) values(?, ?)";
        PreparedStatement comando = con.prepareStatement(SQL);

        comando.setString(1, c.getNome());
        
        if (c.getUsuario() != null) {
            comando.setString(2, c.getUsuario().getCpf());
        } else {
            comando.setNull(2, java.sql.Types.VARCHAR);
        }
        
        boolean verificar = comando.executeUpdate() > 0;
        con.close();
        return verificar;
    }

    public boolean atualizarClassificacao(Classificacao c) throws Exception {
        Connection con = Conexao.getConexao();

        String sql = "update classificacao set ";
        List<String> set = new ArrayList<>();
        List<Object> valores = new ArrayList<>();

        if (c.getNome() != null && !c.getNome().isEmpty()) {
            set.add("nome_class = ?");
            valores.add(c.getNome());
        }

        if (set.isEmpty()) {
            con.close();
            throw new Exception("Nenhum campo para atualizar.");
        }
        
        sql += String.join(", ", set) + " WHERE id_classificacao = ?";
        valores.add(c.getId());

        PreparedStatement comando = con.prepareStatement(sql);

        for (int i = 0; i < valores.size(); i++) {
            Object valor = valores.get(i);
            if (valor instanceof String) {
                comando.setString(i + 1, (String) valor);
            } else if (valor instanceof Integer) {
                comando.setInt(i + 1, (Integer) valor);
            } else {
                comando.setObject(i + 1, valor);
            }
        }

        boolean verificacao = comando.executeUpdate() > 0;
        con.close();
        return verificacao;
    }

    public void DeletarClassificacao(Classificacao c) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        String SQL = "Delete from classificacao Where id_classificacao = ?";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setInt(1, c.getId());
        comando.executeUpdate();
        con.close();
    }

    public List<Classificacao> consultarClassificacoes() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        String SQL = "select * from classificacao";
        PreparedStatement comando = con.prepareStatement(SQL);
        ResultSet rs = comando.executeQuery();
        List<Classificacao> l_classificacao = new ArrayList<Classificacao>();

        while (rs.next()) {
            User criador = User.getBuilder()
                    .comCpf(rs.getString("cpf_criador"))
                    .constroi();
            Classificacao c = new Classificacao(
                    rs.getInt("id_classificacao"),
                    rs.getString("nome_class"),
                    criador
            );

            l_classificacao.add(c);
        }

        con.close();
        return l_classificacao;
    }

    public List<Classificacao> consultarClassificacoesPorCpf(User cpf) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();

        String SQL = "select * from classificacao where cpf_criador = ?";

        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setString(1, cpf.getCpf());

        ResultSet rs = comando.executeQuery();
        List<Classificacao> l_classificacao = new ArrayList<Classificacao>();

        while (rs.next()) {
            User criador = User.getBuilder()
                    .comCpf(rs.getString("cpf_criador"))
                    .constroi();
            Classificacao c = new Classificacao(
                    rs.getInt("id_classificacao"),
                    rs.getString("nome_class"),
                    criador
            );

            l_classificacao.add(c);
        }

        con.close();
        return l_classificacao;
    }
    
    public Classificacao consultarClassificacoesPorId(Classificacao id_classif) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();

        String SQL = "select * from classificacao where id_classificacao = ?";

        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setInt(1, id_classif.getId());

        ResultSet rs = comando.executeQuery();
        
        Classificacao c = null;

        while (rs.next()) {
            User criador = User.getBuilder()
                    .comCpf(rs.getString("cpf_criador"))
                    .constroi();
            c = new Classificacao(
                    rs.getInt("id_classificacao"),
                    rs.getString("nome_class"),
                    criador
            );

        }

        con.close();
        return c;
    }
}