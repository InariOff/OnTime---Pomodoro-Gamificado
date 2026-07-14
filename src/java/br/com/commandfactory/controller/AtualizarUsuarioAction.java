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
public class AtualizarUsuarioAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        String msg = "";
        DAO_user daouser = new DAO_user();
        
        try {
            String nome = request.getParameter("nomeTxt");
            String usercpf = request.getParameter("usercpf");
            String email = request.getParameter("emailTxt");
            String celular = request.getParameter("celTxt");
            int pin = Integer.parseInt(request.getParameter("nmbPin"));
            
            User ucpf = User.getBuilder()
                    .comNome(nome)
                    .comCpf(usercpf)
                    .comEmail(email)
                    .comCelular(celular)
                    .comPin(pin)
                    .constroi();
            
            daouser.atualizarUser(ucpf);
            
            User usuarioLogado = (User) daouser.consultarUserPorCpf(ucpf);
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioLogado);
            
            
            return "atualizarUsuario.jsp";
            
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            msg = "Erro ao Atualizar.";
        }
        
        request.setAttribute("msg", msg);
        return "atualizarUsuario.jsp";
    }
}
