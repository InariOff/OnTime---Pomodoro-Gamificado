<%-- 
    Document   : resultadodeletarconta
    Created on : 7 de abr. de 2026, 00:12:22
    Author     : Vivian
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="style/resultadoDeletarUsuario.css">
        <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;700&display=swap" rel="stylesheet">
        <title>Deletar - onTime</title>
    </head>
    
    <body>
        
        <%String msg = (String) request.getAttribute("msg");%>
        
        <main class="container">
            
        <img src="img/pokemon-memes-ditto-gif.gif" class="gif-center">
    
        <section class="content">
            
            <p style="font-size:15px;"><%= msg != null ? msg : "" %></p>
            
            <div class="button-group">
                <a href="index.html" class="btn">Sair</a>
            </div>
            
        </section>

        </main>
        
    </body>
</html>
