/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;

import DAO.DAO_user;
import Model.User;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Vivian
 */
public class ValidarTrocaSenhaUsuarioAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        DAO_user daouser = new DAO_user();
        String mensagemErro = "";
        String pagina = "";
        
        try{
            
            String usercpf = (String) request.getParameter("cpfTxt");
            int pin = Integer.parseInt(request.getParameter("nmbPin"));
            
            User u = User.getBuilder()
                    .comCpf(usercpf)
                    .comPin(pin)
                    .constroi();
            
            if(daouser.autenticarUserPin(u)){
                
                pagina = "recuperarsenha.jsp";
                
                User usuariotrocasenha = (User) daouser.consultarUserPorCpf(u);
                HttpSession session = request.getSession();
                session.setAttribute("usuariotrocasenha", usuariotrocasenha);
                
            }else{
                
                mensagemErro = "CPF ou Pin inválida!";
                pagina = "esqueciSenha.jsp";
            
            }    
            
        }catch (ClassNotFoundException | SQLException | NumberFormatException ex){
            mensagemErro = "CPF ou Pin inválida!";
            pagina = "esqueciSenha.jsp";
        }
        
        request.setAttribute("mensagemErro", mensagemErro);
        return pagina;
    }
    
}
