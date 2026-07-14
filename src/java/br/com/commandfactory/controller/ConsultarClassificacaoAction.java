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
public class ConsultarClassificacaoAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        DAO_classificacao daoclass = new DAO_classificacao();
        DAO_user daouser = new DAO_user();
        DAO_tarefa daotarefa = new DAO_tarefa();
        String msg = "";
        
        try{
            
            String usercpf = request.getParameter("cpfTxt");
            
            User ucpf = User.getBuilder()
                    .comCpf(usercpf)
                    .constroi();
            
            User usuarioLogado = (User) daouser.consultarUserPorCpf(ucpf);
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioLogado);
            
            List<Classificacao> classificacaouser = daoclass.consultarClassificacoesPorCpf(usuarioLogado);
             request.setAttribute("classificacaouser", classificacaouser);

            List<Tarefas> tarefauser = daotarefa.consultarTarefasPorCpf(usuarioLogado);
            request.setAttribute("tarefauser", tarefauser);
            
            return "home.jsp";
        
        }catch(ClassNotFoundException | SQLException | NumberFormatException ex){
            
            msg = "Erro na consulta.";
        }
        
        return "home.jsp";
    }
    
    
    
}
