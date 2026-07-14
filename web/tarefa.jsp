<%-- 
    Document   : tarefa3
    Created on : 31 de mar. de 2026, 01:32:11
    Author     : Vivian
--%>


<%@page import="Model.Tarefas"%>
<%@page import="Model.User"%>
<%@page import="Model.Classificacao"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List" %>

<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <link rel="stylesheet" href="style/tarefaStyle.css">
    <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;700&display=swap" rel="stylesheet">
    <title>Tarefas - onTime</title>
</head>
<body>
    <%List<Object[]> tarefa = (List<Object[]>) request.getAttribute("tarefauser") ; %>    
    <%Classificacao idclassif = (Classificacao) request.getAttribute("consultarnomeclassif"); %>
    <%User usuarioLogado = (User) session.getAttribute("usuarioLogado"); %>
    <nav>
        
        <form action="ManterClassificacao" method="POST" class="link-imagem">
            <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf() %>">
            <button type="submit" class="btn-submit_lista" name="btnlista" value="Consultar">
                <img src="img/back.png" width= "20px" height= "20px" alt="Voltar à página inicial.">
            </button>
        </form>
            
    </nav>
            
            <div class="top-bar">
                <div class="coin-counter">
                    <span class="coin-value"><%=usuarioLogado.getMoedas() %></span>
                    <img src="img/dollar.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px">
                </div>
                <div class="help-counter">
                    <span class="help-value" id="btnAbrirGuia">Guia</span>
                </div>
            </div>
        
    
    <div class="nome-lista">
        <h1><%=idclassif.getNome() %></h1>
        <form action="ManterClassificacao" method="POST">
            <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf()%>">
            <input type="hidden" name="idListaTxt" value="<%=idclassif.getId() %>">
            <button type="submit" class="btn-submit_tempolista" id="btnAbrirModalLista">
                <img src="img/write.png" width= "20px" height= "20px">
            </button>           
        </form>
    </div>
    
        <nav>
            <ul>
                <li class="item-menu">
                    <a>
                        <span class="menu-link" id="btnAbrirModal"> + CRIAR TAREFA</span>
                    </a>
                </li>
            </ul>
        </nav>        
            
            
    <section class="body-listas"> 
        <fieldset class="lista">
            
            <%if(tarefa == null || tarefa.isEmpty()){%>
                    
                <div class="empty-state">
                    <p>Você ainda não possui tarefas.</p>
                    <p>Clique em <strong>CRIAR TAREFA</strong> para começar a se organizar!</p>
                </div>
            
            <%}else{%>
            
            <table name="idLista" class="modal-input-box">
                    <tbody>
                    <%for (Object[] obj : tarefa) {
                        Tarefas tf = (Tarefas) obj[0];
                    %>
                        <tr>
                            <td>
                                <button type="button" 
                                        class="btnAbrirTimer" 
                                        onclick="abrirTimer(
                                                '<%=tf.getId_tarefa()%>',
                                                '<%=tf.getTempoM()%>',
                                                '<%=tf.getTitulo_tarefa()%>'
                                            )">
                                    <span class="nome-tarefa">
                                        <%=tf.getTitulo_tarefa() %>
                                    </span>

                                    <span class="tempo-tarefa">
                                        <%=tf.getTempoM() %> min.
                                    </span>
                                </button>
                            </td> 
                            <td>
                                <form action="ManterTarefa" method="POST" style="display:inline;">
                                    <input type="hidden" name="idTarefaTxt" value="<%=tf.getId_tarefa() %>">
                                    <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf()%>">
                                    <input type="hidden" name="idListaTxt" value="<%=idclassif.getId() %>">
                                    <button type="submit" class="btn-submit_tarefa" name="btntarefa" value="Deletar">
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
        
        
            
    <!-- janela suspensa - criar tarefa -->    
        <div id="modalNovaTarefa" class="modal-overlay">
            <div class="modal-box">
                <h2 class="modal-title">CRIAR TAREFA</h2>

                <form action="ManterTarefa" method="POST">

                    <input type="text" name="nomeTxt" class="modal-input-nome" placeholder="Nome da tarefa..." required >
                    
                    <div class="modal-row">
                        <div class="modal-col">
                            <label style="font-size: 15px; letter-spacing: 1px;">TEMPO ESTIMADO:</label>
                            <input type="text" id="tempo-input" placeholder="Tempo em minutos..." name="tempoM" maxlength="5" class="modal-input-linha" oninput="formatarTempo(this)" required>
                        </div> 
                    </div>
                    
                    <input type="hidden" name="usercpf" value="<%=usuarioLogado.getCpf() %>">    
                    <input type="hidden" name="idListaTxt" value="<%=idclassif.getId() %>">
                    
                    <div class="modal-buttons">
                        <button type="button" class="btn-modal btn-cancelar" id="btnFecharModal">CANCELAR</button>
                        <button type="submit" class="btn-modal btn-adicionar" name="btntarefa" value="Cadastrar">ADICIONAR</button>
                    </div>
                </form>
            </div>
        </div>
                    
        <!-- janela suspensa - editar classificação -->                  
        <div id="modalNovaLista" class="modal-overlay">
            <div class="modal-box">
                <h2 class="modal-title">EDITAR NOME</h2>

                <form action="ManterClassificacao" method="POST">

                    <input type="text" name="nomelistaTxt" class="modal-input-nome" value="<%=idclassif.getNome() %>" required>
                    <input type="hidden" name="idListaTxt" value="<%=idclassif.getId() %>">
                    
                    <input type="hidden" name="usercpf" value="<%=usuarioLogado.getCpf()%>">
                    
                    <div class="modal-buttons">
                        <button type="button" class="btn-modal btn-cancelar" id="btnFecharModalLista">CANCELAR</button>
                        <button type="submit" name="btnlista" value="Atualizar" class="btn-modal btn-adicionar">SALVAR</button>
                    </div>
                </form>
            </div>
        </div>
                    
        <!-- janela suspensa - Guia -->                  
        <div id="modalGuia" class="modal-overlay">
            <div class="modal-box">
                <h2 class="modal-title">Guia para sua jornada!</h2>
                <span >Dificuldade:</span>
                <div class="legenda-dificuldade">  
                    <div class="legenda">
                        <span>Fácil 2x<img src="img/timer.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px" style="vertical-align: middle;"> |
                            +1<img src="img/dollar.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px" style="vertical-align: middle;"> | 
                            -3<img src="img/dollar.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px" style="vertical-align: middle;"></span>
                    </div>
                    <div class="legenda">
                        <span>Normal <img src="img/timer.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px" style="vertical-align: middle;"> |
                            +3<img src="img/dollar.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px" style="vertical-align: middle;"> | 
                            -1<img src="img/dollar.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px" style="vertical-align: middle;"></span>
                    </div>
                    <div class="legenda">
                        <span>Difícil 2/<img src="img/timer.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px" style="vertical-align: middle;"> |
                            +5<img src="img/dollar.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px" style="vertical-align: middle;"> | 
                            -3<img src="img/dollar.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px" style="vertical-align: middle;"></span>
                    </div>
                </div>
                <hr>
                <div style="vertical-align: middle;margin-top: 10px;margin-bottom: 10px; justify-items: baseline">
                    <label>Descanso:</label>
                    <label style="font-size: 14px"> 10s.</label>
                </div>
                <hr>
                <div style="vertical-align: middle; margin-top: 10px; margin-bottom: 30px; justify-items: baseline">
                    <label>Aposta:</label>
                    <label style="font-size: 14px">Aposte moedas e ganhe mais!</label>
                </div>
                <div class="modal-buttons">
                    <button type="button" class="btn-modal btn-cancelar" id="btnFecharGuia">Fechar</button>
                </div>
            </div>
        </div>
        
           <!-- janela suspensa - setar Timer -->    
        <div id="modalTimer" class="modal-overlay">
            <div class="modal-box" style="justify-items: center">
                <div class="timer-card">
                    <div class="timer-controls" > 
                            
                        <form action="ManterTimer" method="POST" style="justify-items: center">
                                                        
                            <input type="hidden" name="idTarefaTxt" id="idTarefaModal">
                            <input type="hidden" name="tempoTarefaTxt" id="tempoTarefa">
                            <input type="hidden" name="idListaTxt" value="<%=idclassif.getId()%>">
                            <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf()%>">
                            
                            <h2 id="mostrarNome" style="margin-bottom: 20px"></h2>
                            
                            <div class="tempo-original" style="margin-bottom: 20px">
                                Tempo da tarefa:
                                <span id="tempoOriginal">0 min.</span>
                            </div>

                            <!-- dificuldade -->
                            <hr>

                            <h4>Dificuldade</h4>

                            <div class="grupo-dificuldade">
                                <label>Fácil
                                    <input type="radio" name="dificuldade" value="Facil" required>
                                </label>

                                <label>Normal
                                    <input type="radio" name="dificuldade" value="Normal">
                                </label>

                                <label>Difícil
                                    <input type="radio" name="dificuldade" value="Dificil">
                                </label>
                            </div>
                            
                            <hr>
                                
                            <!-- descanso -->
                            <label class="linha-opcao">
                                <h4>Fazer pausa automática</h4>
                                <input type="checkbox" id="descanso" name="descanso">
                            </label>
                            
                            <hr>
                            
                            <!-- aposta -->
                            <div class="linha-aposta">
                                <h4>Aposta</h4>
                                <input type="number" min="0" max="<%=usuarioLogado.getMoedas()%>" value="0" name="nmbAposta">
                                <small>Saldo: <%=usuarioLogado.getMoedas()%></small>
                            </div>
                            
                            <button type="submit" class="btntimer" value="Iniciar"  name="btntimer"> Iniciar </button>
                            <button type="button" class="cancelar" id="btnFecharTimer" style=" font-size: 12px">CANCELAR</button>
                        </form>
                    </div>
                </div>
            </div>
        </div>
                                
        <!-- janela suspensa moedas ganhas -->                        
        <%  Boolean mostrarVitoria = (Boolean) request.getAttribute("mostrarVitoria"); 
            Integer moedasGanhas = (Integer) request.getAttribute("moedasGanhas");
            Integer saldoAntes = (Integer) request.getAttribute("saldoAntes");
            Integer saldoDepois = (Integer) request.getAttribute("saldoDepois"); %>

        <% if(Boolean.TRUE.equals(mostrarVitoria) && mostrarVitoria){ %>

        <div class="modal-overlay" style="display:flex;">
            <div class="modal-box">

                <h2 style="margin-bottom: 30px">Parabéns!</h2>

                <p style="margin-bottom: 20px">Você concluiu a tarefa antes do tempo.</p>

                <p> Moedas recebidas: <strong>+<%=moedasGanhas%></strong> </p>

                <p> Saldo anterior: <strong><%=saldoAntes%></strong> </p>

                <p style="margin-bottom: 30px"> Novo saldo: <strong><%=saldoDepois%></strong> </p>

                <button type="button" class="btn-modal btn-adicionar" onclick="this.closest('.modal-overlay').style.display='none'"> OK </button>
            </div>
        </div>

        <% } %>                        
                                
                                
                            
    <!-- script para abrir tempo -->            
        <script>       
            function abrirTimer(id, tempo, nome){

                document.getElementById("idTarefaModal").value = id;

                document.getElementById("tempoTarefa").value = tempo;

                document.getElementById("mostrarNome").innerText = nome;

                document.getElementById("tempoOriginal").innerText =
                    tempo + " min.";

                document.getElementById("modalTimer").style.display = "flex";
            }
        </script>
   
    
    <script>
            // Nova tarefa
            const modalTarefa = document.getElementById('modalNovaTarefa');
            const btnAbrirTarefa = document.getElementById('btnAbrirModal');
            const btnFecharTarefa = document.getElementById('btnFecharModal');

            btnAbrirTarefa.addEventListener('click', function(e) {
                e.preventDefault();
                modalTarefa.style.display = 'flex';
            });

            btnFecharTarefa.addEventListener('click', function() {
                modalTarefa.style.display = 'none';
            });
            
            // Editar lista
            const modalLista = document.getElementById('modalNovaLista');
            const btnAbrirLista = document.getElementById('btnAbrirModalLista');
            const btnFecharLista = document.getElementById('btnFecharModalLista');

            btnAbrirLista.addEventListener('click', function(e) {
                e.preventDefault();
                modalLista.style.display = 'flex';
            });

            btnFecharLista.addEventListener('click', function() {
                modalLista.style.display = 'none'; 
            });
            
            // Abrir Guia
            const modalGuia = document.getElementById('modalGuia');
            const btnAbrirGuia = document.getElementById('btnAbrirGuia');
            const btnFecharGuia = document.getElementById('btnFecharGuia');

            btnAbrirGuia.addEventListener('click', function(e) {
                e.preventDefault();
                modalGuia.style.display = 'flex';
            });

            btnFecharGuia.addEventListener('click', function() {
                modalGuia.style.display = 'none'; 
            });
            
            // Fechar Timer
            const modalTimer = document.getElementById('modalTimer');
            const btnFecharTimer = document.getElementById('btnFecharTimer');

            btnFecharTimer.addEventListener('click', function() {
                modalTimer.style.display = 'none'; 
            });
             
    </script>
</body>
</html>
