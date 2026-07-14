<%-- 
    Document   : timer
    Created on : 4 de jun. de 2026, 22:48:35
    Author     : Vivian
--%>

<%@page import="Model.Tarefas"%>
<%@page import="Model.User"%>
<%@page import="Model.Classificacao"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;700&display=swap" rel="stylesheet">
        <link rel="stylesheet" href="style/timer.css">
        <title>Timer - onTime</title>
    </head>
    <body>
        <%User usuarioLogado = (User) session.getAttribute("usuarioLogado"); %>
        <%List<Object[]> tarefa = (List<Object[]>) request.getAttribute("tarefauser") ; %>    
        <%Classificacao idclassif = (Classificacao) request.getAttribute("consultarnomeclassif"); %>
        <%String dificuldade =(String) request.getAttribute("dificuldade");%>
        <%boolean descanso = (Boolean) request.getAttribute("descanso");%>
        <%int aposta = (Integer) request.getAttribute("aposta");%>
        <%int idTarefa = (Integer) request.getAttribute("idTarefa");%>
        <%int tempoFinal = (Integer) request.getAttribute("tempofinal"); %>
        <%int punicao = (Integer) request.getAttribute("punicao");%>
        
        <div class="timer-card">
            <%for(Object[] obj : tarefa){ 
                Tarefas tf = (Tarefas) obj[0]; 
            
                 if (tf.getId_tarefa() == idTarefa){%>
                 
            <h1><%=tf.getTitulo_tarefa() %></h1><%}}%>
            
            <div id="timer-display" class="timer-display">
                00:00:00
            </div>
        </div>
            
        <div class="timer-info">
            <p>
                Dificuldade:
                <strong><%=dificuldade%></strong>
            </p>
            <p>
                Descanso:
                <strong><%=descanso ? "Sim" : "Não"%></strong>
            </p>
            <p>
                Aposta:
                <strong><%=aposta%> moedas</strong>
            </p>
        </div>
        
        <div class="timer-controls">

            <form action="ManterTimer" method="POST">
                <input type="hidden" name="btntimer" value="Parar">
                <input type="hidden" name="idTarefaTxt" value="<%=idTarefa%>">
                <input type="hidden" name="idListaTxt" value="<%=idclassif.getId() %>">
                <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf()%>">
                <button type="submit"> Finalizar </button>
            </form>
            <form action="ManterTimer" method="POST">
                <input type="hidden" name="btntimer" value="Desistir">
                <input type="hidden" name="idTarefaTxt" value="<%=idTarefa%>">
                <input type="hidden" name="idListaTxt" value="<%=idclassif.getId() %>">
                <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf()%>">
                <button type="submit"> Desistir </button>
            </form>

        </div>
                
                
        <div id="modalDescanso" style=" display:none;  position:fixed; top:0; left:0; width:100%; height:100%; background:rgba(0,0,0,0.6); justify-content:center; align-items:center; z-index:9999;">

           <div style="background:white; padding:30px; border-radius:10px; text-align:center; ">

               <h2 style="margin-bottom: 30px">Hora do descanso!</h2>

               <p>Você merece uma pausa!</p>

               <p>Retornando em <span id="contadorDescanso" style="font-weight: bold">10</span> segundos...</p>
               
           </div>  
            
        </div>
                
        <%  int saldoAtual = usuarioLogado.getMoedas();
            int saldoPerda = saldoAtual - punicao;

            if(saldoPerda < 0){
                saldoPerda = 0;}%>        
                
        <div id="modalDerrota" style="display:none; position:fixed; top:0; left:0; width:100%; height:100%; background:rgba(0,0,0,0.6); justify-content:center; align-items:center; z-index:9999;">
            
            <div style="background:white; padding:30px; border-radius:10px; text-align:center;">
                
                <h2 style="margin-bottom: 30px">Tempo Esgotado!</h2>
                
                <p style="margin-bottom: 20px"> Você perdeu <strong id="moedasPerdidas"> <%=punicao%> </strong> moedas. </p>
                
                <div style="margin-bottom:20px;">
                    <p>Saldo Anterior: <%=usuarioLogado.getMoedas()%> moedas</p>
                    <p>Novo saldo: <%=saldoPerda%> moedas</p>
                </div>
                
                <div class="timer-controls" style="margin-bottom: -10px">    
                    <button type="button" onclick="fecharDerrota()" style="">
                        Entendi
                    </button>
                </div>
                
           </div>
        </div>        
                   
        <script>
           let tempoInicial = <%=tempoFinal%>;
           let tempoAtual = tempoInicial;  
        </script>
        
        <script>
            let relogio;

            let descansoAtivado = <%=descanso%>;
            let descansoExecutado = false;
        </script>
        
        <script>
            function atualizarTela(){

                let horas = Math.floor(tempoAtual / 3600);
                let minutos = Math.floor((tempoAtual % 3600) / 60);
                let segundos = tempoAtual % 60;

                document.getElementById("timer-display").innerText = 
                        String(horas).padStart(2,"0") + ":" + String(minutos).padStart(2,"0") + ":" + String(segundos).padStart(2,"0");
            }
        </script>
        
        <script>
            function verificarDescanso(){

                if(descansoAtivado && !descansoExecutado && tempoAtual <= tempoInicial / 2){

                    descansoExecutado = true;

                    clearInterval(relogio);

                    document.getElementById("modalDescanso").style.display = "flex";

                    // CONTADOR DO DESCANSO
                    let segundosDescanso = 10;
                    document.getElementById("contadorDescanso").innerText = segundosDescanso;

                    let contador = setInterval(function(){

                        segundosDescanso--;
                        document.getElementById("contadorDescanso").innerText = segundosDescanso;

                        if(segundosDescanso <= 0){
                            clearInterval(contador);
                        }

                    },1000);

                    setTimeout(function(){

                        document.getElementById("modalDescanso").style.display = "none";

                        play();

                    },10000); // 10 segundos
                }
            }
    
            function play(){

                console.log("PLAY");
                clearInterval(relogio);
                
                relogio = setInterval(function(){
                    console.log("tempo:", tempoAtual);

                    if(tempoAtual > 0){
                        tempoAtual--;
                        atualizarTela();
                        verificarDescanso();

                    }else{
                        clearInterval(relogio);
                        document.getElementById("modalDerrota").style.display = "flex";
                    }

                },1000);
            }
        </script>
        
        <script>
            function pause(){
                clearInterval(relogio);
            }
        </script>
        
        <script>
            window.onload = function(){
                atualizarTela();
                play();
            };
        </script>
        
        <script>
            function fecharDerrota(){
                window.location.href =
                    "ManterTarefa?btntarefa=Consultar&idListaTxt=<%=idclassif.getId()%>&cpfTxt=<%=usuarioLogado.getCpf()%>";
            }
        </script>
        
    </body>
</html>
