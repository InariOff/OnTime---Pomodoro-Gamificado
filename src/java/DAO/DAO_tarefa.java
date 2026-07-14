package DAO;

import Model.User;
import Model.Tarefas;
import Model.Classificacao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import Util.Conexao;

public class DAO_tarefa {

    public boolean cadastrarTarefas(Tarefas tf) throws ClassNotFoundException, SQLException, Exception {
        Connection con = Conexao.getConexao();
        String SQL = "insert into tarefas (Titulo_tarefa, tempoM, moeda, id_class_tarefa, cpf_criador) "
                + "values(?, ?, ?, ?, ?)";
        PreparedStatement comando = con.prepareStatement(SQL);

        comando.setString(1, tf.getTitulo_tarefa());
        comando.setInt(2, tf.getTempoM());
        comando.setInt(3, tf.getMoedas());
        if (tf.getClassificacao() != null && tf.getClassificacao().getId() > 0) {
            comando.setInt(4, tf.getClassificacao().getId());
        }
        if (tf.getUsuarioAtual() != null) {
            comando.setString(5, tf.getUsuarioAtual().getCpf());
        }
        boolean verificar = comando.execute();
        con.close();
        return verificar;
    }

    public boolean atualizarTarefas(Tarefas tf) throws Exception {
        Connection con = Conexao.getConexao();

        String sql = "update tarefas set ";
        List<String> set = new ArrayList<>();
        List<Object> valores = new ArrayList<>();

        if (tf.getTitulo_tarefa() != null && !tf.getTitulo_tarefa().isEmpty()) {
            set.add("Titulo_tarefa = ?");
            valores.add(tf.getTitulo_tarefa());
        }
        if (tf.getTempoM() > 0) {
            set.add("tempoM = ?");
            valores.add(tf.getTempoM());
        }

        if (tf.getClassificacao() != null && tf.getClassificacao().getId() > 0) {
            set.add("id_class_tarefa = ?");
            valores.add(tf.getClassificacao().getId());
        }
        if (set.isEmpty()) {
            con.close();
            throw new Exception("Nenhum campo para atualizar.");
        }
        sql += String.join(", ", set) + " WHERE id_tarefa = ?";
        valores.add(tf.getId_tarefa());

        PreparedStatement comando = con.prepareStatement(sql);

        for (int i = 0; i < valores.size(); i++) {
            Object valor = valores.get(i);
            if (valor instanceof String) {
                comando.setString(i + 1, (String) valor);
            } else if (valor instanceof Integer) {
                comando.setLong(i + 1, (Integer) valor);
            } else {
                comando.setObject(i + 1, valor);
            }
        }

        boolean verificacao = comando.execute();
        con.close();
        return verificacao;
    }

    public void DeletarTarefas(Tarefas tf) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        String SQL = "Delete from tarefas Where id_tarefa = ?";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setInt(1, tf.getId_tarefa());
        comando.execute();
        con.close();
    }

    public List<Tarefas> consultarTarefas() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();

        String SQL = "select t.*, c.nome_class "
                + "from tarefas t "
                + "left join classificacao c on t.id_class_tarefa = c.id_classificacao";

        PreparedStatement comando = con.prepareStatement(SQL);
        ResultSet rs = comando.executeQuery();
        List<Tarefas> l_tarefas = new ArrayList<Tarefas>();

        while (rs.next()) {
            User criador = User.getBuilder()
                    .comCpf(rs.getString("cpf_criador"))
                    .constroi();

            Tarefas.TarefasBuilder builder = Tarefas.getBuilder()
                    .comId_tarefa(rs.getInt("id_tarefa"))
                    .comTitulo(rs.getString("Titulo_tarefa"))
                    .comTempoM(rs.getInt("tempoM"))
                    .comUsuario(criador);

            int idClassificacao = rs.getInt("id_class_tarefa");
            if (!rs.wasNull()) {
                String nomeReal = rs.getString("nome_class");
                Classificacao classif = new Classificacao(idClassificacao, nomeReal, criador);
                builder.comClassificacao(classif);
            }

            Tarefas tf = builder.constroi();
            l_tarefas.add(tf);
        }

        con.close();
        return l_tarefas;
    }

    public List<Tarefas> consultarTarefasPorCpf(User cpf) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();

        String SQL = "select t.*, c.nome_class "
                + "from tarefas t "
                + "left join classificacao c on t.id_class_tarefa = c.id_classificacao "
                + "where t.cpf_criador = ?";

        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setString(1, cpf.getCpf());

        ResultSet rs = comando.executeQuery();
        List<Tarefas> l_tarefas = new ArrayList<Tarefas>();

        while (rs.next()) {
            User criador = User.getBuilder()
                    .comCpf(rs.getString("cpf_criador"))
                    .constroi();

            Tarefas.TarefasBuilder builder = Tarefas.getBuilder()
                    .comId_tarefa(rs.getInt("id_tarefa"))
                    .comTitulo(rs.getString("Titulo_tarefa"))
                    .comTempoM(rs.getInt("tempoM"))
                    .comUsuario(criador);

            int idClassificacao = rs.getInt("id_class_tarefa");
            if (!rs.wasNull()) {
                String nomeReal = rs.getString("nome_class");
                Classificacao classif = new Classificacao(idClassificacao, nomeReal, criador);
                builder.comClassificacao(classif);
            }

            Tarefas tf = builder.constroi();
            l_tarefas.add(tf);
        }

        con.close();
        return l_tarefas;
    }
    
    public List<Object[]> consultarTarefasPorClassificacao(int idBusca) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();

        String SQL = "select t.*, c.nome_class "
                + "from tarefas t "
                + "left join classificacao c on t.id_class_tarefa = c.id_classificacao "
                + "where t.id_class_tarefa = ?"; 

        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setInt(1, idBusca);
        ResultSet rs = comando.executeQuery();
        List<Object[]> l_tarefas = new ArrayList<Object[]>();

        while (rs.next()) {
            User criador = User.getBuilder()
                    .comCpf(rs.getString("cpf_criador"))
                    .constroi();

            Tarefas.TarefasBuilder builder = Tarefas.getBuilder()
                    .comId_tarefa(rs.getInt("id_tarefa"))
                    .comTitulo(rs.getString("Titulo_tarefa"))
                    .comTempoM(rs.getInt("tempoM"))
                    .comUsuario(criador);

            int idClassificacao = rs.getInt("id_class_tarefa");
            if (!rs.wasNull()) {
                String nomeReal = rs.getString("nome_class");
                Classificacao classif = new Classificacao(idClassificacao, nomeReal, criador);
                builder.comClassificacao(classif);
            }

            Tarefas tf = builder.constroi();
            l_tarefas.add(new Object[]{tf});
        }

        con.close();
        return l_tarefas;
    }
    
    
    
}
