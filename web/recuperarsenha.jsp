<%-- 
    Document   : esqueciSenha
    Created on : 20 de mar. de 2026, 13:07:02
    Author     : Vivian
--%>

<%@page import="Model.User"%>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-br">
<head>
    <link rel="stylesheet" href="style/cadastrar.css">
    <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;700&display=swap" rel="stylesheet">
    <title>Recuperar Senha - onTime</title>
</head>

    <body>
    <nav class="nav-voltar">
        <a href="login.jsp" class="link-imagem">
            <img src="img/back.png" alt="Voltar à página inicial.">
        </a>
    </nav>

    <main class="login-container">
        <h1 class="title">Nova senha</h1>
            <section id="usu">
                
                <%User usuariorecuperarsenha = (User) session.getAttribute("usuariotrocasenha"); %>
                <form action="ManterUsuario"  method="POST">
                    
                    <%String msg = (String) request.getAttribute("msg");%>
                    <div>
                        <small style="font-size:10px;color: red;"><%= msg != null ? msg : "" %></small>
                    </div>
                    
                    <div>
                        <label>Digite sua nova senha: </label>
                        <input type="text" name="senhaTxt" class="input" minlength="8" required >
                        <input type="hidden" name="cpfTxt" value="<%=usuariorecuperarsenha.getCpf()%>" >
                    </div>
                    
                    <div style="margin-top: 10px">
                        <small style="font-size:10px;color: gray;">Pelo menos 8 caracteres.</small>
                    </div>
                    <div>
                        <small style="font-size:10px;color: gray;">Pelo menos 1 letra MAIÚSCULA.</small>
                    </div>
                    <div>
                        <small style="font-size:10px;color: gray;">Pelo menos 1 caracter especial.</small>
                    </div>
                    
                    <div class="single-input">
                        <button type="submit" class="btn-submit" name="btnuser" value="RecuperarSenha">Salvar</button>
                    </div>
                        
                </form>
            </section>
    </body>
</html>
