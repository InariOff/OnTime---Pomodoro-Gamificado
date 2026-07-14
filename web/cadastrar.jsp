
<!DOCTYPE html>
<!--
Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Html.html to edit this template
-->
<!DOCTYPE html>
<html lang="pt-br">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cadastrar - onTime</title>
    <link rel="stylesheet" href="style/cadastrar.css">
    <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;700&display=swap" rel="stylesheet">
</head>
<body>
    
    <a href="login.jsp" class="btn-top-right">LOGIN</a>
    
    <nav class="nav-voltar">
        <a href="index.html" class="link-imagem">
            <img src="img/back.png" alt="Voltar à página inicial.">
        </a>
    </nav>
    
    <main class="login-container">
        <h1 class="title">CRIE UMA CONTA</h1>
        
            <%String msg = (String) request.getAttribute("msg");%>
            <div>
                <small style="font-size:15px;color: red;"><%= msg != null ? msg : "" %></small>
            </div>
                
            <section id="cadcs">
            <form action="ManterUsuario" method="POST">
                <fieldset>
                    <div class="input-group">
                        <label>Nome completo: </label>
                        <input type="text" name="nomeTxt" class="input" required>
                    </div>
                    <div class="input-group">
                        <label>CPF: </label>
                        <input placeholder="11 digitos" type="text" name="cpfTxt" class="input" minlength="11" maxlength="11" required>
                        <label>Celular: </label>
                        <input placeholder="11 digitos" type="text" name="celTxt" class="input" minlength="11" maxlength="11" required>
                    </div>
                    <div class="input-group">
                        <label>E-mail: </label>
                        <input type="text" name="emailTxt" class="input" required>
                        <label>Pin: </label>
                        <input placeholder="6 digitos" type="number" name="nmbPin" class="input" minlength="6" maxlength="6" required>
                    </div>
                    <div>
                        <label>Senha: </label>
                        <input type="password" name="senhaTxt" class="input" minlength="8" required>
                    </div>
                    <div>
                        <small style="font-size:10px;color: #737373;">Pelo menos 8 caracteres.</small>
                    </div>
                    <div>
                        <small style="font-size:10px;color: #737373;">Pelo menos 1 letra MAIÚSCULA.</small>
                    </div>
                    <div>
                        <small style="font-size:10px;color: #737373;">Pelo menos 1 caracter especial.</small>
                    </div>
                    <div class="input-group">
                        <button type="submit" class="btn-submit" name="btnuser" value="Cadastrar">CADASTRAR</button>
                        
                    </div>
                </fieldset>
            </form>
        </section>
    </main>
</body>
</html>