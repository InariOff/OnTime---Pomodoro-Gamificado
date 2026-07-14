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
public class ComprarPkmAction implements ICommand{
    
    @Override
    public String executar(HttpServletRequest request, HttpServletResponse response) throws Exception {
        
        DAO_user daouser = new DAO_user();
        DAO_pkm daopkm = new DAO_pkm();
        Pkm p = new Pkm();
        String msg = "";
        String pagina = "";
        
        try{
            
            String usercpf = request.getParameter("cpfTxt");
            
            if(usercpf == null || usercpf.isEmpty()){
                throw new Exception("CPF não recebido no ComprarPkmAction.");
            }
            
            User ucpf = User.getBuilder()
                    .comCpf(usercpf)
                    .constroi();
            
            User usuarioComprar = (User) daouser.consultarUserPorCpf(ucpf);
            
            p.setUsuarioAtual(usuarioComprar);
            
            Pkm pokemonSorteado = p.LootBox();
            
            if(pokemonSorteado != null){
                daopkm.inserirpkm(pokemonSorteado);
                request.setAttribute("pokemonSorteado", pokemonSorteado);
            }else{
                request.setAttribute("msg", "Você não tem moedas suficientes ou ocorreu erro no sorteio.");
            }
            
            User usuarioLogado = (User) daouser.consultarUserPorCpf(ucpf);
            HttpSession session = request.getSession();
            session.setAttribute("usuarioLogado", usuarioLogado);
            
            List<Pkm> listapkm = daopkm.consultarPkmPorCpf(usercpf);
            request.setAttribute("listapkm", listapkm);
            
            session.setAttribute("pokemonSorteado", pokemonSorteado);
            
            response.sendRedirect("ManterPkm?btnpkm=Consultar&cpfTxt=" + usercpf);
        
        }catch(Exception e){
            
            e.printStackTrace();
            request.setAttribute("msg", "Erro ao comprar Pokémon: " + e.getMessage());
        
        }
        
        return null;
    }
    
}
