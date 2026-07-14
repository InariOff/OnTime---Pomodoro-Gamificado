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

/**
 *
 * @author Vivian
 */
public class DeletarUsuarioAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        String msg = "";
        String pagina = "";
        DAO_user daouser = new DAO_user();
        
        try {
            
            String cpf = request.getParameter("usercpf");
            
            User u = User.getBuilder()
                    .comCpf(cpf)
                    .constroi();
            
            daouser.DeletarUser(u);
            
            msg = "É uma pena que esteja indo embora. Sentiremos sua falta!";
            pagina = "resultadostatusconta.jsp";
            
        } catch (ClassNotFoundException | SQLException | NumberFormatException ex) {
            msg = "Erro ao deletar.";
            pagina = "atualizarUsuario.jsp";
        }
        request.setAttribute("msg", msg);
        return pagina;
    }
}
