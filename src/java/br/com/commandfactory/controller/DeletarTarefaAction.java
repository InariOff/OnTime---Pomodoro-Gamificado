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
public class DeletarTarefaAction implements ICommand {
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        
        String msg = "";
        String pagina = "";
        DAO_user daouser = new DAO_user();
        DAO_tarefa daotarefa = new DAO_tarefa();
        DAO_classificacao daoclass = new DAO_classificacao();
        
        try {
            
            int idTarefa = Integer.parseInt(request.getParameter("idTarefaTxt"));
            String usercpf = request.getParameter("cpfTxt");
            int idlista = Integer.parseInt(request.getParameter("idListaTxt"));
            
            Classificacao classif = new Classificacao();
            classif.setId(idlista);
            
            Tarefas tarefa = Tarefas.getBuilder()
                    .comId_tarefa(idTarefa)
                    .constroi();
            
            daotarefa.DeletarTarefas(tarefa);
            
            User ucpf = User.getBuilder()
                    .comCpf(usercpf)
                    .constroi();
                    
            User usuarioLogado = (User) daouser.consultarUserPorCpf(ucpf);
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioLogado);
            
            List<Classificacao> classificacaouser = daoclass.consultarClassificacoesPorCpf(usuarioLogado);
            request.setAttribute("classificacaouser", classificacaouser);
            
            Classificacao consultarnomeclassif = daoclass.consultarClassificacoesPorId(classif);
            request.setAttribute("consultarnomeclassif", consultarnomeclassif);
            
            List<Object[]> tarefauser = daotarefa.consultarTarefasPorClassificacao(idlista);
            request.setAttribute("tarefauser", tarefauser);
            
            pagina = "tarefa.jsp";
            
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            msg = "Erro ao deletar.";
            pagina = "tarefa.jsp";
        }
        request.setAttribute("msg", msg);
        return pagina;
    }
}
