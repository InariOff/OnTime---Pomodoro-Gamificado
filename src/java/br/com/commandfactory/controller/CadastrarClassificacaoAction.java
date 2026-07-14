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

public class CadastrarClassificacaoAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        String msg = "";
        String pagina = "";
        DAO_classificacao daoclass = new DAO_classificacao();
        DAO_user daouser = new DAO_user();
        DAO_tarefa daotarefa = new DAO_tarefa();
        
        try{
        
            String nomeclassicacao = request.getParameter("nomeTxt");
            String usercpf = request.getParameter("usercpf");
            
            User ucpf = User.getBuilder()
                                .comCpf(usercpf)
                                .constroi();

            Classificacao classif = new Classificacao(0, nomeclassicacao, ucpf);

            daoclass.cadastrarClassificacao(classif);
                    
            User usuarioLogado = (User) daouser.consultarUserPorCpf(ucpf);
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioLogado);

            List<Classificacao> classificacaouser = daoclass.consultarClassificacoesPorCpf(usuarioLogado);
            request.setAttribute("classificacaouser", classificacaouser);

            List<Tarefas> tarefauser = daotarefa.consultarTarefasPorCpf(usuarioLogado);
            request.setAttribute("tarefauser", tarefauser);
            
            pagina = "home.jsp";
            
        }catch (ClassNotFoundException | SQLException | NumberFormatException ex){
            
            msg = "Erro ao cadatrar.";
            System.out.println("Erro: " + ex.getMessage());
        }
        
        request.setAttribute("msg", msg);
        return pagina;
    }
    
    
}
