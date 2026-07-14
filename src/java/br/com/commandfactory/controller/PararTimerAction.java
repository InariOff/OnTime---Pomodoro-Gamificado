/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;

import DAO.DAO_classificacao;
import DAO.DAO_tarefa;
import DAO.DAO_user;
import Decorator.ITimerPomodoro;
import Model.Classificacao;
import Model.User;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
/**
 *
 * @author Vivian
 */
public class PararTimerAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception{
    
        DAO_user daouser = new DAO_user();
        DAO_classificacao daoclass = new DAO_classificacao();
        DAO_tarefa daotarefa = new DAO_tarefa();
        Classificacao classif = new Classificacao();
        
        try{
            
            HttpSession session = request.getSession();
            ITimerPomodoro timer = (ITimerPomodoro) session.getAttribute("timerativo");
            User ucpf = (User) request.getSession().getAttribute("usuarioLogado");
            int saldoAntes = ucpf.getMoedas();
            
            if(timer != null && timer.isRodando()){
                timer.terminarAntecipadamente();
            }
            
            session.removeAttribute("timerativo");
            
            int idclass = Integer.parseInt(request.getParameter("idListaTxt"));
            classif.setId(idclass);
            
            User usuarioatualizado = (User) daouser.consultarUserPorCpf(ucpf);
            
            int saldoDepois = usuarioatualizado.getMoedas();
            int moedasGanhas = saldoDepois - saldoAntes;
            
            session.setAttribute("usuarioLogado", usuarioatualizado);
            
            List<Classificacao> classificacaouser = daoclass.consultarClassificacoesPorCpf(usuarioatualizado);
            request.setAttribute("classificacaouser", classificacaouser);
            
            Classificacao consultarnomeclassif = daoclass.consultarClassificacoesPorId(classif);
            request.setAttribute("consultarnomeclassif", consultarnomeclassif);
            
            List<Object[]> tarefauser = daotarefa.consultarTarefasPorClassificacao(idclass);
            request.setAttribute("tarefauser", tarefauser);
            
            request.setAttribute("msg", "Timer finalizado com sucesso!");
            
            request.setAttribute("mostrarVitoria", true);
            request.setAttribute("moedasGanhas", moedasGanhas);
            request.setAttribute("saldoAntes", saldoAntes);
            request.setAttribute("saldoDepois", saldoDepois);

            return "tarefa.jsp";
        
        }catch(Exception e){
            
            e.printStackTrace();
            request.setAttribute("msg", "Erro ao parar timer: " + e.getMessage());
            return "timer.jsp";
        }
    }
}
