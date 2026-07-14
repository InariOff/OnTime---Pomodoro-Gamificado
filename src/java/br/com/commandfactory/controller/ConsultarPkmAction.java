/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.commandfactory.controller;

import DAO.DAO_pkm;
import DAO.DAO_user;
import Model.Pkm;
import Model.User;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 *
 * @author Vivian
 */
public class ConsultarPkmAction implements ICommand {

    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        DAO_user daouser = new DAO_user();
        DAO_pkm daopkm = new DAO_pkm();
        String msg = "";
        String pagina = "";
        
        try{
        
            String usercpf = request.getParameter("cpfTxt");
            
            User ucpf = User.getBuilder()
                    .comCpf(usercpf)
                    .constroi();
            
            User usuarioLogado = (User) daouser.consultarUserPorCpf(ucpf);
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioLogado);
            
            List<Pkm> listapkm = daopkm.consultarPkmPorCpf(usercpf);
            request.setAttribute("listapkm", listapkm);
            
            Pkm pokemonSorteado = (Pkm) session.getAttribute("pokemonSorteado");
            request.setAttribute("pokemonSorteado", pokemonSorteado);
            
            session.removeAttribute("pokemonSorteado");
            
            pagina = "pokedex.jsp";
            
        }catch (ClassNotFoundException | SQLException | NumberFormatException ex){
            
            msg = "Erro na consulta.";
        }
        
        return pagina;
        
        
    }
    
}
