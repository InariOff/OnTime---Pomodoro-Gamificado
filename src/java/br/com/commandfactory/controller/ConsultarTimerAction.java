/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;

import Decorator.ITimerPomodoro;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Vivian
 */


public class ConsultarTimerAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response)
            throws Exception {

        HttpSession session = request.getSession();
        ITimerPomodoro timer = (ITimerPomodoro) session.getAttribute("timerativo");
        
        int tempo = 0;
        
        if(timer != null){
            tempo = timer.getTempoRestanteSegundos();
        }
        
        response.setContentType("text/plain");
        
        response.getWriter().write(String.valueOf(tempo));
        
        return null;

    }
    
}
