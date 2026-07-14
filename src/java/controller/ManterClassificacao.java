/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import br.com.commandfactory.controller.ICommand;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.Servlet;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Vivian
 */

@WebServlet(name = "ManterClassificacao", urlPatterns = {"/ManterClassificacao"})
public class ManterClassificacao extends HttpServlet{
    
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
        throws ServletException, IOException{
    response.setContentType("text/html;charset=UTF-8");
    try (PrintWriter out = response.getWriter()){
    
        
        try{
            
            String paramAction = request.getParameter("btnlista");
            String nomeDaClasse = "br.com.commandfactory.controller." + paramAction + "ClassificacaoAction";
            Class classAction = Class.forName(nomeDaClasse);
            ICommand commandAction = (ICommand) classAction.newInstance();

            String pageAction = commandAction.executar(request, response);
            
            if("Cadastrar".equals(paramAction)){
                
                response.sendRedirect("ManterClassificacao?btnlista=Consultar&cpfTxt=" + request.getParameter("usercpf"));
            }else{
                
                request.getRequestDispatcher(pageAction).forward(request, response);
            }
            
            } catch(Exception e){

                String msg = "";
                String pagina = "";
                request.setAttribute("msg", msg);
                request.getRequestDispatcher("/" + pagina).forward(request, response);

            }
        }
    }
    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods.">
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response); 
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response); 
    }
    
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>
}