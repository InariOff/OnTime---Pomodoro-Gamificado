/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;

import Agregadores.TimerAposta;
import Agregadores.TimerDescanso;
import DAO.DAO_tarefa;
import DAO.DAO_user;
import Model.User;
import Decorator.ITimerPomodoro;
import Decorator.TimerPomodoroBase;
import Agregadores.TimerDificuldadeDificil;
import Agregadores.TimerDificuldadeFacil;
import Agregadores.TimerDificuldadeMedio;
import DAO.DAO_classificacao;
import Model.Classificacao;
import Model.Tarefas;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Vivian
 */
public class IniciarTimerAction implements ICommand{

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        String msg = "";
        String pagina = "";
        DAO_tarefa daotarefa = new DAO_tarefa();
        DAO_user daouser = new DAO_user();
        DAO_classificacao daoclass = new DAO_classificacao();
        ITimerPomodoro timer = new TimerPomodoroBase();
        Classificacao classif = new Classificacao();
        Tarefas t = new Tarefas();
        
        try{
        
            User ucpf = (User) request.getSession().getAttribute("usuarioLogado");
            int idTarefa = Integer.parseInt(request.getParameter("idTarefaTxt"));
            int idclass = Integer.parseInt(request.getParameter("idListaTxt"));
            String df = request.getParameter("dificuldade");
            boolean descanso = request.getParameter("descanso") != null;
            int aposta = 0;
            String valorAposta = request.getParameter("nmbAposta");
            int punicao = 1;
            
            if(valorAposta != null && !valorAposta.isEmpty()){
                aposta = Integer.parseInt(valorAposta);
            }
            
            /*Descanso*/
            if(descanso){
                timer = new TimerDescanso(timer);
            }
            
            /*Aposta*/
            if(aposta > 0){
                timer = new TimerAposta(timer, aposta);
            }
            
            /*Dificuldade*/
            if("Facil".equalsIgnoreCase(df)){
                timer = new TimerDificuldadeFacil(timer);
            }else if("Dificil".equalsIgnoreCase(df)){
                timer = new TimerDificuldadeDificil(timer);
            }else{
                timer = new TimerDificuldadeMedio(timer);
            }
          
            /*Punição*/
            if("Facil".equalsIgnoreCase(df)){
                punicao = 3;
            }else if("Dificil".equalsIgnoreCase(df)){
                punicao = 3;
            }else{
                punicao = 1;
            }

            
            List<Tarefas> listaT = daotarefa.consultarTarefasPorCpf(ucpf);
            
            Tarefas tarefaSelecionada = null;
            
            for (Tarefas tf1 : listaT) {
                
                if(tf1.getId_tarefa() == idTarefa){
                    tarefaSelecionada = tf1;
                    break;
                }
            }
            
            timer.iniciarTimerTarefa(tarefaSelecionada, ucpf);
            
            Thread.sleep(50);
            
            int tempofinal = timer.getTempoRestanteSegundos();
            
            classif.setId(idclass);
            
            User usuarioLogado = (User) daouser.consultarUserPorCpf(ucpf);
            
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioLogado);
            
            List<Classificacao> classificacaouser = daoclass.consultarClassificacoesPorCpf(usuarioLogado);
            request.setAttribute("classificacaouser", classificacaouser);
            
            Classificacao consultarnomeclassif = daoclass.consultarClassificacoesPorId(classif);
            request.setAttribute("consultarnomeclassif", consultarnomeclassif);
            
            List<Object[]> tarefauser = daotarefa.consultarTarefasPorClassificacao(idclass);
            request.setAttribute("tarefauser", tarefauser);
            
            request.setAttribute("dificuldade", df);
            request.setAttribute("descanso", descanso);
            request.setAttribute("aposta", aposta);
            request.setAttribute("idTarefa", idTarefa);
            request.setAttribute("tempofinal",tempofinal);
            request.setAttribute("punicao", punicao);
            
            HttpSession sessiontimer = request.getSession();
            sessiontimer.setAttribute("timerativo", timer);
            
            return "timer.jsp";
            
        }catch(Exception e){
        
            e.printStackTrace();
            request.setAttribute(msg, e);
        }
        
        return "timer.jsp";
    }
    
}

