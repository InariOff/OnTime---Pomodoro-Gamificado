/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;

import DAO.DAO_user;
import Model.User;
import java.sql.SQLException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author Vivian
 */
public class CadastrarUsuarioAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        String msg = "";
        String msg2 = "";
        String pagina = "";
        DAO_user daouser = new DAO_user();
        
        try{
            
            String nome = request.getParameter("nomeTxt");
            String cpf = request.getParameter("cpfTxt");
            String email = request.getParameter("emailTxt");
            String celular = request.getParameter("celTxt");
            String senha = request.getParameter("senhaTxt");
            int pin = Integer.parseInt(request.getParameter("nmbPin"));
            
            User u = User.getBuilder()
                    .comNome(nome)
                    .comCpf(cpf)
                    .comEmail(email)
                    .comCelular(celular)
                    .comSenha(senha)
                    .comPin(pin)
                    .constroi();
            
            daouser.cadastrarUser(u);
                
            msg2 = "Faça login para começar!";
            pagina = "login.jsp";
            
        }catch(ClassNotFoundException | SQLException | NumberFormatException ex){
            
            msg = "Erro ao cadastrar. Revise os campos preenchido.";
            pagina = "cadastrar.jsp";
        }
        
        request.setAttribute("msg2", msg2);
        request.setAttribute("msg", msg);
        return pagina;
    }
}
