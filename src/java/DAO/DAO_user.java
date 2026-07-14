
package DAO;
import Model.User;
import Model.Tarefas;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import Util.Conexao;
import Util.Criptografia;


public class DAO_user {
    
    public boolean cadastrarUser(User Us) throws ClassNotFoundException, SQLException, Exception {
        Connection con = Conexao.getConexao();
        String SQL = "insert into usuario (cpf, nome, email, celular, senha, pin) "
                + "values(?, ?, ?, ?, ?, ?)      ";
        PreparedStatement comando = con.prepareStatement(SQL);
        if (Us.getCpf().matches("[0-9]{11}")) {
            comando.setString(1, Us.getCpf());
        }
        comando.setString(2, Us.getNome());
        comando.setString(3, Us.getEmail());
        if (Us.getCelular().matches("[0-9]+")) {
            comando.setString(4, Us.getCelular());
        }
        if (Us.getSenha().matches("^(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$")){
        comando.setString(5, Criptografia.criptografar(Us.getSenha()));
        }
        comando.setInt(6, Us.getPin());
        boolean verificar = comando.execute();
        con.close();
        return verificar;
    }
    
    public boolean atualizarUser(User Us) throws Exception {
        Connection con = Conexao.getConexao();

        String sql = "update usuario set ";
        List<String> set = new ArrayList<>();
        List<Object> valores = new ArrayList<>();

        if (Us.getNome() != null && !Us.getNome().isEmpty()) {
            set.add("nome = ?");
            valores.add(Us.getNome());
        }
        if (Us.getEmail() != null && !Us.getEmail().isEmpty()) {
            set.add("email = ?");
            valores.add(Us.getEmail());
        }
        if (Us.getCelular() != null && !Us.getCelular().isEmpty() && Us.getCelular().matches("[0-9]+")) {
            set.add("celular = ?");
            valores.add(Us.getCelular());
        }
        if (Us.getSenha() != null && !Us.getSenha().isEmpty() && Us.getSenha().matches("^(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$")) {
            set.add("senha = ?");
            valores.add(Criptografia.criptografar(Us.getSenha()));
        }
        
        if (Us.getPin() >0) {
            set.add("pin = ?");
            valores.add(Us.getPin());
        }
        
        if (Us.getMoedas() != null) { 
            set.add("moedas = ?");
            valores.add(Us.getMoedas());
        }
        
        if (set.isEmpty()) {
            con.close();
            throw new Exception("Nenhum campo para atualizar.");
        }

        sql += String.join(", ", set) + " WHERE cpf = ?";
        valores.add(Us.getCpf());

        PreparedStatement comando = con.prepareStatement(sql);

        for (int i = 0; i < valores.size(); i++) {
            Object valor = valores.get(i);
            if (valor instanceof String) {
                comando.setString(i + 1, (String) valor);
            } else if (valor instanceof Long) {
                comando.setLong(i + 1, (Long) valor);
            } else {
                comando.setObject(i + 1, valor);
            }
        }
        
        boolean verificacao = comando.execute();
        con.close();
        return verificacao;
    }
    
    public void DeletarUser(User Us) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        String SQL = "Delete from usuario Where cpf = ?";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setString(1, Us.getCpf());
        comando.execute();
        con.close();
    }
    
    public List<User> consultarUser() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        String SQL = "select * from usuario";
        PreparedStatement comando = con.prepareStatement(SQL);
        ResultSet rs = comando.executeQuery();
        List<User> l_user = new ArrayList<User>();
        int cont = 0;
        while (rs.next()) {
            User u = User.getBuilder()
            .comCpf(rs.getString("cpf"))
            .comNome(rs.getString("nome"))
            .comEmail(rs.getString("email"))
            .comCelular(rs.getString("celular"))
            .comPin(rs.getInt("pin"))
            .comMoedas(rs.getInt("moedas"))
            .comSenha(rs.getString("senha"))
            .constroi();

            l_user.add(u);
        }
        con.close();
        return l_user;
    }
    
    public List<User> consultarUserCpf(User Us1) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        String SQL = "select * from usuario where cpf =?";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setString(1, Us1.getCpf());
        ResultSet rs = comando.executeQuery();
        List<User> l_user = new ArrayList<User>();
        int cont = 0;
        if (rs.next()) {
            User u = User.getBuilder()
            .comCpf(rs.getString("cpf"))
            .comNome(rs.getString("nome"))
            .comEmail(rs.getString("email"))
            .comCelular(rs.getString("celular"))
            .comPin(rs.getInt("pin"))
            .comMoedas(rs.getInt("moedas"))
            .comSenha(rs.getString("senha"))
            .constroi();

            l_user.add(u);
        }
        con.close();
        return l_user;
    }
    
    public List<User> DescripografarUsuario() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        String SQL = "select cpf_l, senha from login where cpf_l is not null";
        PreparedStatement comando = con.prepareStatement(SQL);
        ResultSet rs = comando.executeQuery();
        List<User> l_user = new ArrayList<User>();
        int cont = 0;
        while (rs.next()) {
            User u = User.getBuilder()
            .comCpf(rs.getString("cpf_l"))
            .comSenha(rs.getString("senha"))
            .constroi();
            l_user.add(u);
        }
        con.close();
        return l_user;
    }
    
    public boolean autenticarUser(User Us) throws ClassNotFoundException, SQLException, Exception {
        boolean aux = false;
        Connection con = Conexao.getConexao();
        String SQL = "select * from login"
                + " where cpf_l = ? and senha = ? and cpf_l is not null";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setString(1, Us.getCpf());
        comando.setString(2, Criptografia.criptografar(Us.getSenha()));
        ResultSet rs = comando.executeQuery();

        if (rs.next()) {
            aux = true;
        }
        con.close();
        return aux;
    }
    
    public User consultarUserPorCpf(User Us1) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        String SQL = "select * from usuario where cpf =?";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setString(1, Us1.getCpf());
        
        ResultSet rs = comando.executeQuery();
        
        User u = null;
        
        if (rs.next()) {
            u = User.getBuilder()
            .comCpf(rs.getString("cpf"))
            .comNome(rs.getString("nome"))
            .comEmail(rs.getString("email"))
            .comCelular(rs.getString("celular"))
            .comPin(rs.getInt("pin"))
            .comMoedas(rs.getInt("moedas"))
            .comSenha(rs.getString("senha"))
            .constroi();
        }
        
        return u;
    }
    
    public boolean autenticarUserPin(User Us) throws ClassNotFoundException, SQLException, Exception {
        boolean aux = false;
        Connection con = Conexao.getConexao();
        String SQL = "select * from usuario"
                + " where cpf = ? and Pin = ? and cpf is not null";
        PreparedStatement comando = con.prepareStatement(SQL);
        comando.setString(1, Us.getCpf());
        comando.setInt(2, Us.getPin());
        ResultSet rs = comando.executeQuery();

        if (rs.next()) {
            aux = true;
        }
        con.close();
        return aux;
    }


}
