/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;

import DAO.DAO_tarefa;
import DAO.DAO_user;
import Model.Tarefas;
import Model.Classificacao;
import Model.User;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Vivian
 */
public class CadastrarTarefaAction implements ICommand {
    
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        String msg = "";
        String pagina = "";
        DAO_tarefa daotarefa = new DAO_tarefa();
        DAO_user daouser = new DAO_user();
        
        try{
            
            String nomeTarefa = request.getParameter("nomeTxt");
            int tempoM = Integer.parseInt(request.getParameter("tempoM"));
            String usercpf = request.getParameter("usercpf");
            int idClassificacao = Integer.parseInt(request.getParameter("idListaTxt"));
            
            Classificacao id_c = new Classificacao();
            id_c.setId(idClassificacao);
            
            User ucpf = User.getBuilder()
                    .comCpf(usercpf)
                    .constroi();
            
            Tarefas tarefa = Tarefas.getBuilder()
                    .comTitulo(nomeTarefa)
                    .comTempoM(tempoM)
                    .comClassificacao(id_c)
                    .comUsuario(ucpf)
                    .constroi();
            
            daotarefa.cadastrarTarefas(tarefa);
            
            User usuarioLogado = (User) daouser.consultarUserPorCpf(ucpf);
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioLogado);            
            
            pagina = "tarefa.jsp";
            
        }catch (ClassNotFoundException | SQLException | NumberFormatException ex){
            
            msg = "Erro na consulta.";
        }
        
        return pagina;
    }
    
}
