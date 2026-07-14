<%-- 
    Document   : Home
    Created on : 21 de mar. de 2026, 00:29:58
    Author     : Vivian
--%>

<%@page import="Model.User"%>
<%@page import="Model.Classificacao"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="style/home2.css">
        <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;700&display=swap" rel="stylesheet">
        <title>Home - onTime</title>
    </head> 
    <body>
        <%List<Classificacao> classificacao = (List<Classificacao>) request.getAttribute("classificacaouser"); %>
        <%User usuarioLogado = (User) session.getAttribute("usuarioLogado"); %>
        <nav class="menu-lateral">
            <ul>
                    <li class="item-menu">
                        <a>
                            <span class="menu-link" id="btnAbrirModalClassificacao">+ NOVA CATEGORIA</span>
                        </a>
                    </li>
            </ul>
            <ul>
                <li class="pok">
                    <form action="ManterPkm" method="POST">
                        <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf()%>">
                        <input type="hidden" name="senhaTxt" value="<%=usuarioLogado.getSenha() %>">
                        <button type="submit" class="menu-link-pok" name="btnpkm" value="Consultar" style="color:#a6a6a6; text-decoration: none; font-size: 16px; padding: 4%; display: flex; letter-spacing: 2px; border: none; background: transparent;cursor: pointer; transition: 0.2s; ">
                            POKÉDEX
                        </button>
                    </form>
                </li>        
            </ul>
            <ul>
                <li class="item-menu">
                    <a href="atualizarUsuario.jsp">
                        <span class="txt-link">Editar Dados</span>
                    </a>
                </li>
                <li class="item-menu">
                    <a href="index.html">
                        <span class="txt-link">Log Out</span>
                    </a>
                </li>
            </ul>
        </nav>
        
        <section class="body-listas">
            
            <div class="top-bar">
                <div class="coin-counter">
                    <span class="coin-value"><%=usuarioLogado.getMoedas() %></span>
                    <img src="img/dollar.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px">
                </div>
            </div>
            
            <h1>Bem vindo(a) <%=usuarioLogado.getNome() %>!</h1>
            
            <fieldset class="lista">
                
            <%if(classificacao == null || classificacao.isEmpty()){%>
                    
                <div class="empty-state">
                    <p>Você ainda não possui listas de tarefas.</p>
                    <p>Clique em <strong>+ NOVA CATEGORIA</strong> para começar a se organizar!</p>
                </div>
            
            <%}else{%>
            
                <table name="idLista" class="modal-input-box">
                    <tbody>
                    <%for (Classificacao classif : classificacao) {%>
                        <tr>
                            <td>
                                <form action="ManterTarefa" method="POST" style="display:inline;">
                                    <input type="hidden" name="idListaTxt" value="<%=classif.getId() %>">
                                    <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf()%>">
                                    <input type="hidden" name="senhaTxt" value="<%=usuarioLogado.getSenha() %>">
                                    <button type="submit" class="btn-lista_tarefa" name="btntarefa" value="Consultar">
                                        <%=classif.getNome() %>
                                    </button>
                                </form>
                            </td>
                            <td>
                                <form action="ManterClassificacao" method="POST" style="display:inline;">
                                    <input type="hidden" name="idClassificacaoTxt" value="<%=classif.getId() %>">
                                    <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf()%>">
                                    <button type="submit" class="btn-submit_lista" name="btnlista" value="Deletar">
                                        <img src="img/delete.png" width= "20px" height= "20px">
                                    </button>
                                </form>
                            </td>
                        </tr>
                    <%}%>   
                    </tbody> 
                </table>
                        
            <%}%>
            </fieldset>
        </section>
            
            
<!-- -------------------------------------------------------------------------------------------------------------------------------------------------------- -->            
            
        <!-- janela suspensa - nova Classificacao -->  
        <div id="modalNovaClassificacao" class="modal-overlay">
            <div class="modal-box">
                <h2 class="modal-title">NOVA CATEGORIA</h2>

                <form action="ManterClassificacao" method="POST">

                    <input type="text" name="nomeTxt" class="modal-input-nome" placeholder="NOME DA CATEGORIA..." required>
                    <input type="hidden" name="usercpf" value="<%=usuarioLogado.getCpf()%>">
                    
                    <div class="modal-buttons">
                        <button type="button" class="btn-modal btn-cancelar" id="btnFecharModalClassificacao">CANCELAR</button>
                        <button type="submit" name="btnlista" value="Cadastrar" class="btn-modal btn-adicionar">CRIAR CATEGORIA</button>
                    </div>
                </form>
            </div>
        </div>  
                          
        <!-- script para janela suspensa(adicionar Classificacao) -->
        <script>

            // Nova Lista/Classificacao
            const modalClassificacao = document.getElementById('modalNovaClassificacao');
            const btnAbrirClassificacao = document.getElementById('btnAbrirModalClassificacao');
            const btnFecharClassificacao = document.getElementById('btnFecharModalClassificacao');

            btnAbrirClassificacao.addEventListener('click', function(e) {
                e.preventDefault();
                modalClassificacao.style.display = 'flex'; 
            });

            btnFecharClassificacao.addEventListener('click', function() {
                modalClassificacao.style.display = 'none'; 
            });
        </script>
    </body>
</html>
