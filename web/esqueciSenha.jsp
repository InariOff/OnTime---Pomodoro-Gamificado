<%-- 
    Document   : esqueciSenha
    Created on : 20 de mar. de 2026, 13:07:02
    Author     : Vivian
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <link rel="stylesheet" href="style/cadastrar.css">
    <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;700&display=swap" rel="stylesheet">
</head>

    <body>
    <nav class="nav-voltar">
        <a href="login.jsp" class="link-imagem">
            <img src="img/back.png" alt="Voltar à página inicial.">
        </a>
    </nav>
    

    <main class="login-container">
        <h1 class="title">Recuperar senha</h1>
            <section id="usu">
                
                <form action="ManterUsuario"  method="POST">
                    <div class="single-input">
                        <label>CPF:</label>
                        <input type="text" name="cpfTxt" class="input" id="usuinp1" dirname="cpfTxt.dir" minlength="11" maxlength="11">
                    </div>
                    
                    <div class="single-input">
                        <label>Pin:</label>
                        <input type="text" name="nmbPin" class="input" id="usuinp2">
                    </div>
                    
                    <div class="msg" id="msg">
                        <%String erro = (String) request.getAttribute("mensagemErro");%>
                        <div>
                            <small style="font-size:10px;color: red;"><%= erro != null ? erro : "" %></small>
                        </div>
                    </div>
                    
                    <div class="single-input">
                        <button type="submit" class="btn-submit" name="btnuser" value="ValidarTrocaSenha">RECUPERAR</button>
                    </div>
                        
                </form>
            </section>
    </body>
</html>