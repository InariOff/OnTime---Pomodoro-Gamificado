<%-- 
    Document   : pokedex
    Created on : 5 de jun. de 2026, 15:35:29
    Author     : Vivian
--%>

<%@page import="java.util.List"%>
<%@page import="Model.Pkm"%>
<%@page import="Model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <link rel="stylesheet" href="style/pkm.css">
        <link href="https://fonts.googleapis.com/css2?family=Quicksand:wght@500;700&display=swap" rel="stylesheet">
        <title>Pokedex - onTime</title>
    </head>
    <body>
        <%User usuarioLogado = (User) session.getAttribute("usuarioLogado");%>
        <%List<Pkm> pokemon = (List<Pkm>) request.getAttribute("listapkm"); %>
        <%Pkm pokemonSorteado = (Pkm) request.getAttribute("pokemonSorteado");%>

        <nav>
            <form action="ManterClassificacao" method="POST" class="link-imagem">
                <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf()%>">
                <button type="submit" class="btn-submit_lista" name="btnlista" value="Consultar">
                    <img src="img/back.png" width= "20px" height= "20px" alt="Voltar à página inicial.">
                </button>
            </form>
        </nav>

        <div class="top-bar">
            <div class="help-counter">
                <span class="menu-link" id="btnAbrirGacha"> Gacha </span>
            </div>  
            <div class="coin-counter">
                <span class="coin-value"><%=usuarioLogado.getMoedas()%></span>
                <img src="img/dollar.png" alt="Moedas" class="icon-coin" width= "20px" height= "20px">
            </div>
        </div>

        <div class="container">
            <% if (pokemon != null && !pokemon.isEmpty()) { %>
            <div class="listapokemon">
                <%for (Pkm pkm : pokemon) {%>

                <%String tipos = pkm.getTipo1();
                    if (pkm.getTipo2() != null) {
                        tipos += " e " + pkm.getTipo2();
                    }%>

                <button type="button" class="slotPokemon" 
                        t                            onclick="mostrarPokemon('<%=pkm.getSpriteUrl()%>', '<%=pkm.getName()%>',
                                        'Tipo: <%=tipos%>',
                                        'Altura: <%=pkm.getHeight()%> m',
                                        'Peso: <%=pkm.getWeight()%> kg',
                                        '<%=pkm.getDescricao()%>')">


                    <img src="<%=pkm.getIconUrl()%>">
                </button>
                <%}%>

                <% for (int i = pokemon.size(); i < 30; i++) { %>

                <div class="slotVazio"></div>

                <% } %>

                <%} else {%>
                <h2> </h2>
                <%}%>
            </div>

            <!-- visualizar pokemon -->
            <div class="detalhepokemon" >
                <h2 id="nomePokemon"></h2>

                <div class="areaImagem">
                    <img id="imagemPokemon" src="">
                </div>

                <div class="infoPokemon" id="infoPokemon" style="display:none; max-width:400px; width:auto; height:auto; border-radius: 20px; font-size: 12px">
                    <p id="tipoPokemon"></p>
                    <p id="alturaPokemon"></p>
                    <p id="pesoPokemon"></p>
                    <p id="descricaoPokemon"></p>
                </div>
            </div>

        </div>


        <!-- janela Gacha -->
        <div id="modalGacha" class="modal-overlay">

            <div class="modal-box">

                <h2 class="modal-title">Gacha</h2>

                <%int moedas = usuarioLogado.getMoedas();
                    int comprar = 3;
                    int saldocompra = moedas - comprar;%>

                <div id="resultadoGacha" style="display:none;">
                    <h3>Pokémon sorteado!</h3>
                </div>

                <form id="formGacha" action="ManterPkm" method="POST">

                    <input type="hidden" name="cpfTxt" value="<%=usuarioLogado.getCpf()%>">
                    <input type="hidden" name="btnpkm" value="Comprar">

                    <div id="conteudoGacha">

                        <img id="gifInicial" src="img/roll.gif" style="width:80px">

                        <p>Saldo atual: <%= moedas%></p>
                        <p>Valor da compra: <%= comprar%> moedas</p>


                        <div style="justify-items: center; margin-top: 20px">
                            <%if(saldocompra <= 0){%>
                            <a>Você não possui moedas suficiente no momento!</a>
                            <%} else {%>
                            <p>Saldo após compra: <%= saldocompra%> moedas</p>

                            <button type="button" class="btn-modal btn-adicionar" onclick="rodarGacha()">
                                Comprar
                            </button><%}%>
                        </div>

                        <button type="button" class="btn-modal btn-cancelar" id="btnFecharGacha">
                            VOLTAR
                        </button>
                    </div>

                    <div id="animacaoCompra" style="display:none;">
                        <img id="gifGacha" src="img/pokemon-pokeball-opening.gif" style="width:250px;">
                    </div>

                </form>
                <audio id="somPokebola" src="img/pkmsound.mp3" preload="auto"></audio>
            </div>
        </div>

        <!-- janela compra feita -->
        <% if (pokemonSorteado != null) {%>

        <div class="modal-overlay" style="display:flex;">
            <div class="modal-box">

                <h2>Você tirou:</h2>

                <h3><%=pokemonSorteado.getName()%></h3>

                <img src="<%=pokemonSorteado.getSpriteUrl()%>"
                     style="width:250px; margin-top: 30px">

                <button type="button"
                        class="btn-modal btn-adicionar"
                        onclick="this.closest('.modal-overlay').style.display = 'none'">
                    OK
                </button>

            </div>
        </div>

        <% } %>            

        <% String msg = (String) request.getAttribute("msg"); %>

        <% if (msg != null && !msg.isEmpty()) {%>
        <div class="modal-overlay" style="display:flex;">
            <div class="modal-box">
                <h2>Aviso</h2>
                <p><%=msg%></p>
                <button type="button" onclick="this.closest('.modal-overlay').style.display = 'none'">
                    OK
                </button>
            </div>
        </div>
        <% }%>    

        <script>
            function mostrarPokemon(imagem, nome, tipo, altura, peso, descricao) {

                document.getElementById("nomePokemon").innerText = nome;

                const img = document.getElementById("imagemPokemon");
                img.src = imagem;
                img.style.display = "block";

                document.getElementById("tipoPokemon").innerText = tipo;
                document.getElementById("alturaPokemon").innerText = altura;
                document.getElementById("pesoPokemon").innerText = peso;
                document.getElementById("descricaoPokemon").innerText = descricao;
                document.getElementById("infoPokemon").style.display = "block";
            }
        </script>

        <script>
            const modalGacha = document.getElementById('modalGacha');
            const btnAbrirGacha = document.getElementById('btnAbrirGacha');
            const btnFecharGacha = document.getElementById('btnFecharGacha');

            btnAbrirGacha.addEventListener('click', function (e) {
                e.preventDefault();
                modalGacha.style.display = 'flex';
            });

            btnFecharGacha.addEventListener('click', function () {
                modalGacha.style.display = 'none';
            });
        </script>

        <script>
            function rodarGacha() {

                document.getElementById("conteudoGacha").style.display = "none";

                document.getElementById("animacaoCompra").style.display = "block";

                setTimeout(function () {
                    var som = document.getElementById("somPokebola");
                    som.play();
                }, 965);
                setTimeout(function () {

                    document.getElementById("formGacha").submit();

                }, 2500);
            }
        </script>
    </body>
</html>
