/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;

import DAO.DAO_classificacao;
import DAO.DAO_tarefa;
import DAO.DAO_user;
import Model.Classificacao;
import Model.Tarefas;
import Model.User;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
/**
 *
 * @author Vivian
 */
public class AutenticarUsuarioAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        String msg = "";
        String pagina = "";
        DAO_user daouser = new DAO_user();
        DAO_classificacao daoclass = new DAO_classificacao();
        DAO_tarefa daotarefa = new DAO_tarefa();
        
        try {
            
            String cpf = request.getParameter("cpfTxt");
            String senha = request.getParameter("senhaTxt");
            
            User u = User.getBuilder()
                    .comCpf(cpf)
                    .comSenha(senha)
                    .constroi();
            
            if(daouser.autenticarUser(u)){
            
                pagina = "home.jsp";
                
                User usuarioLogado = (User) daouser.consultarUserPorCpf(u);
                HttpSession session = request.getSession();
                session.setAttribute("usuarioLogado", usuarioLogado);

                List<User> dadosuser = daouser.consultarUserCpf(usuarioLogado);
                request.setAttribute("dadosuser", dadosuser);
                
                List<Classificacao> classificacaouser = daoclass.consultarClassificacoesPorCpf(usuarioLogado);
                request.setAttribute("classificacaouser", classificacaouser);

                List<Tarefas> tarefauser = daotarefa.consultarTarefasPorCpf(usuarioLogado);
                request.setAttribute("tarefauser", tarefauser);
            }else{
                
                msg = "CPF ou senha inválida!";
                pagina = "login.jsp";
            }
            
        }catch (ClassNotFoundException | SQLException | NumberFormatException ex){
            ex.printStackTrace();
        }
        
        request.setAttribute("msg", msg);
        return pagina;
        
    }
}
