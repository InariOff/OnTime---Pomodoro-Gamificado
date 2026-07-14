<%-- 
    Document   : editarPerfil
    Created on : 22 de mar. de 2026, 20:52:01
    Author     : Vivian
--%>

<%@page import="Model.User"%>
<%@page import="Util.Criptografia"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Atualizar dados - onTime</title>
    <link rel="stylesheet" href="style/cadastrar.css">
    <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;700&display=swap" rel="stylesheet">
</head>
<body>
    
    <%User usuarioLogado = (User) session.getAttribute("usuarioLogado");%>
    <% String msg = (String) session.getAttribute("msg");%>
    <nav class="nav-volta"> 
        <form action="ManterClassificacao" method="POST">
             <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf() %>">
             <button type="submit" class="btn-submit_lista" name="btnlista" value="Consultar">
                 <img src="img/back.png" width= "20px" height= "20px" alt="Voltar à página inicial.">
             </button>
         </form>
    </nav>
             
    <main class="login-container">
        <h1 class="title">ATUALIZAR DADOS</h1>
        
            <%if (msg != null && !msg.trim().isEmpty()) {%>
                <div class="empty-state">
                    <p><%= msg %></p>
                </div>
                <%session.removeAttribute("msg");%>
            <%}%>
            
            <section id="cadcs">
            <form action="ManterUsuario" method="POST">
                <fieldset>
                    <div class="input-group">
                        <label>Nome completo: </label>
                        <input type="text" name="nomeTxt" class="input" value="<%=usuarioLogado.getNome() %>"required>
                    </div>
                    <div class="input-group">
                        <label>CPF: </label>
                        <input type="text" name="usercpf" class="input" minlength="11" maxlength="11" value="<%=usuarioLogado.getCpf() %>" required>
                        <label>Celular: </label>
                        <input type="text" name="celTxt" class="input" minlength="11" maxlength="11" value="<%=usuarioLogado.getCelular() %>" required>
                    </div>
                    <div class="input-group">
                        <label>E-mail: </label>
                        <input type="text" name="emailTxt" class="input" value="<%=usuarioLogado.getEmail() %>" required>
                        <label>Pin: </label>
                        <input type="number" name="nmbPin" class="input" minlength="6" maxlength="6" value="<%=usuarioLogado.getPin() %>" required>
                    </div>
                    <div class="input-group">
                        <button type="submit" class="btn-submit" name="btnuser" value="Atualizar">ATUALIZAR</button>
                        
                    </div>
                    <div class="input-group">
                        <button type="submit" class="btn-submit" name="btnuser" value="Deletar">Deletar conta</button>
                    </div>
                </fieldset>
            </form>           
        </section>
    </main>
</body>
</html>
