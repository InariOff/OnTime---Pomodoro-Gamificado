<%-- 
    Document   : login
    Created on : 22 de mar. de 2026, 23:48:50
    Author     : Vivian
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Login - onTime</title>
    <link rel="stylesheet" href="style/login.css">
    <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;700&display=swap" rel="stylesheet">
</head>
<body>
    <%String msg2 = (String) request.getAttribute("msg2");%>
    <%String msg = (String) request.getAttribute("msg");%>
    
    <a href="cadastrar.jsp" class="btn-top-right">CADASTRAR</a>
    
    <nav class="nav-voltar">
        <a href="index.html" class="link-imagem">
            <img src="img/back.png" alt="Voltar à página inicial.">
        </a>
    </nav>

    <main class="login-container">
        <h1 class="title">LOGIN</h1>
            <section id="usu">
                <form action="ManterUsuario"  method="POST">
                        <div>
                            <small style="font-size:15px;color: black;"><%= msg2 != null ? msg2 : "" %></small>
                        </div>
                        
                        <div class="single-input">
                            <label>CPF:</label>
                            <input type="text" name="cpfTxt" class="input" id="usuinp1" dirname="cpfTxt.dir" minlength="11" maxlength="11">
                        </div>    
                        <div class="single-input">
                            <label>Senha:</label>
                            <input type="password" name="senhaTxt" class="input" id="usuinp2">
                        </div>
                    
                        <div>
                            <small style="font-size:10px;color: red;"><%= msg != null ? msg : "" %></small>
                        </div>
                        
                        <div class="single-input">
                            <a href="esqueciSenha.jsp" class="forgot-link">Esqueci a senha</a>
                        </div>
                        <div class="single-input">
                            <button type="submit" class="btn-submit" name="btnuser" value="Autenticar">ENTRAR</button>
                        </div>
                </form>
            </section>        
    </main>

</body>
</html>

