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
public class AtualizarClassificacaoAction implements ICommand{
    
    
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        String msg = "";
        String pagina = "";
        DAO_classificacao daoclass = new DAO_classificacao();
        DAO_user daouser = new DAO_user();
        DAO_tarefa daotarefa = new DAO_tarefa();
        
        try {
            String novoNome = request.getParameter("nomelistaTxt");
            String usercpf = request.getParameter("usercpf");
            int idClass = Integer.parseInt(request.getParameter("idListaTxt"));
                        
            User ucpf = User.getBuilder()
                    .comCpf(usercpf)
                    .constroi();
            
            Classificacao classif = new Classificacao(idClass, novoNome, ucpf);
            daoclass.atualizarClassificacao(classif);
            
            User usuarioLogado = (User) daouser.consultarUserPorCpf(ucpf);
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioLogado);

            List<User> dadosuser = daouser.consultarUserCpf(usuarioLogado);
            request.setAttribute("dadosuser", dadosuser);
                
            List<Classificacao> classificacaouser = daoclass.consultarClassificacoesPorCpf(usuarioLogado);
            request.setAttribute("classificacaouser", classificacaouser);
            
            Classificacao consultarnomeclassif = daoclass.consultarClassificacoesPorId(classif);
            request.setAttribute("consultarnomeclassif", consultarnomeclassif);

            List<Tarefas> tarefauser = daotarefa.consultarTarefasPorCpf(usuarioLogado);
            request.setAttribute("tarefauser", tarefauser);
            
            pagina = "tarefa.jsp";
            
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            msg = "Erro ao Atualizar.";
        }
        
        request.setAttribute("msg", msg);
        return pagina;
    }
    
}
