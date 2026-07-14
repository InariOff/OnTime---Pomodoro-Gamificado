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
public class RecuperarSenhaUsuarioAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        String msg = "";
        String msg2 = "";
        String pagina = "";
        DAO_user daouser = new DAO_user();
        
        try {
            
            String novasenha = (String) request.getParameter("senhaTxt");
            String usercpf = (String) request.getParameter("cpfTxt");
                
            User usenha = User.getBuilder()
                    .comSenha(novasenha)
                    .comCpf(usercpf)
                    .constroi();
            
            if(daouser.atualizarUser(usenha) != true){
                
                msg2 = "Senha alterada com sucesso!";
                pagina = "login.jsp";
                
            }else{
                
                msg = "Ops! Algo deu errado, tente novamente!";
                pagina = "recuperarsenha.jsp";
            }
            
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            msg = "Erro ao Atualizar.";
        }
        
        request.setAttribute("msg2", msg2);
        request.setAttribute("msg", msg);
        return pagina;
    
    }
    
}
