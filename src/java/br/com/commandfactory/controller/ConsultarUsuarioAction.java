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
public class ConsultarUsuarioAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        DAO_user daouser = new DAO_user();
        
        
        try{
            
            String usercpf = request.getParameter("cpfTxt");
            
            User ucpf = User.getBuilder()
                    .comCpf(usercpf)
                    .constroi();            
            
            User usuarioLogado = (User) daouser.consultarUserPorCpf(ucpf);
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioLogado);
            
            HttpSession sessionmsg = request.getSession();
            sessionmsg.setAttribute("msg", "Atualizado com sucesso!");
            
            return "atualizarUsuario.jsp";
        
        }catch(ClassNotFoundException | SQLException | NumberFormatException ex){
            
            HttpSession sessionmsg = request.getSession();
            sessionmsg.setAttribute("msg", "Erro na consulta.");
        }
        
        return "atualizarUsuario.jsp";
    }
}
