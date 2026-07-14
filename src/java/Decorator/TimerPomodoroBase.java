package Decorator;

import Decorator.ITimerPomodoro;
import DAO.DAO_user;
import Model.Tarefas;
import Model.User;
import java.util.Timer;
import java.util.TimerTask;

public class TimerPomodoroBase implements ITimerPomodoro {

    private Timer timer;
    private User usuarioAtual;
    private int tempoRestanteSegundos;
    private boolean rodando;

    private int recompensaAtual;
    private int punicaoAtual;

    DAO_user L_r = new DAO_user();

    public TimerPomodoroBase() {
        this.rodando = false;
    }

    @Override
    public void iniciarTimerTarefa(Tarefas tarefa, User usuario) {
        int tempoBase = tarefa.getTempoM() * 60;
        configurar_Rodar(tempoBase, tarefa.getMoedas(), 1, usuario);
    }

    @Override
    public void configurar_Rodar(int tempoSegundos, int recompensa, int punicao, User usuario) {
        if (this.rodando) {
            System.out.println("Ja existe um timer rodando!");
            return;
        }

        this.usuarioAtual = usuario;
        this.recompensaAtual = recompensa;
        this.punicaoAtual = punicao;
        this.tempoRestanteSegundos = tempoSegundos;
        this.rodando = true;

        this.timer = new Timer();
        this.timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                tempoRestanteSegundos--;
                System.out.println("Tempo restante: " + tempoRestanteSegundos + "s");

                if (tempoRestanteSegundos <= 0) {
                    try {
                        finalizarNaturalmente();
                    } catch (Exception ex) {
                        System.getLogger(TimerPomodoroBase.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
                    }
                }
            }
        }, 1000, 1000);
    }

    @Override
    public void terminarAntecipadamente() throws Exception {
        if (this.rodando && this.timer != null) {
            this.timer.cancel();
            this.rodando = false;

            System.out.println("Timer finalizado! Voce ganhou " + this.recompensaAtual + " moedas.");
            atualizarBD(this.recompensaAtual);
        }
    }

    @Override
    public void pausar() {
        if (this.rodando && this.timer != null) {
            this.timer.cancel(); // Congela o cronômetro
            this.rodando = false;
            System.out.println("\n[TIMER PAUSADO]");
        }
    }

    @Override
    public void retomar() {
        if (!this.rodando && this.tempoRestanteSegundos > 0) {
            this.rodando = true;
            this.timer = new Timer();

            System.out.println("\n[TIMER RETOMADO]");

            this.timer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    tempoRestanteSegundos--;
                    System.out.println("Tempo restante: " + tempoRestanteSegundos + "s");

                    if (tempoRestanteSegundos <= 0) {
                        try {
                            finalizarNaturalmente();
                        } catch (Exception ex) {
                            System.out.println("Erro ao finalizar: " + ex.getMessage());
                        }
                    }
                }
            }, 1000, 1000);
        }
    }

    private void finalizarNaturalmente() throws Exception {
        this.timer.cancel();
        this.rodando = false;

        System.out.println("O tempo esgotou! Voce perdeu " + this.punicaoAtual + " moedas.");
        atualizarBD(-this.punicaoAtual);
    }

    private void atualizarBD(int alteracaoMoedas) throws Exception {
        int novoSaldo = Math.max(0, usuarioAtual.getMoedas() + alteracaoMoedas);

        User usuarioAtualizado = User.getBuilder()
                .comCpf(usuarioAtual.getCpf())
                .comNome(usuarioAtual.getNome())
                .comEmail(usuarioAtual.getEmail())
                .comCelular(usuarioAtual.getCelular())
                .comPin(usuarioAtual.getPin())
                .comMoedas(novoSaldo)
                .constroi();

        L_r.atualizarUser(usuarioAtualizado);
        this.usuarioAtual = usuarioAtualizado;
        System.out.println("Saldo atual: " + usuarioAtualizado.getMoedas() + " moedas.");
    }

    @Override
    public int getTempoRestanteSegundos() {
        return tempoRestanteSegundos;
    }

    @Override
    public boolean isRodando() {
        return rodando;
    }
    
    @Override
    public void desistir() throws Exception {
        if (this.rodando && this.timer != null) {
            this.timer.cancel();
            this.rodando = false;
            System.out.println("\n[TIMER CANCELADO] Você pediu pinico! Nenhuma moeda foi ganha ou retirada.");
        }
    }
}
