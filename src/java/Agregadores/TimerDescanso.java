package Agregadores;

import Decorator.TimerDecorator;
import Decorator.ITimerPomodoro;
import Decorator.ITimerPomodoro;
import Decorator.TimerDecorator;
import Model.User;
import java.util.Timer;
import java.util.TimerTask;

public class TimerDescanso extends TimerDecorator {
    
    // Tempo da pausa (coloquei 10 segundos aqui apenas para você poder testar rápido, 
    // depois mude a linha comentada para os 5 minutos reais)
    private final int tempoDescansoMilissegundos = 10 * 1000; 
    // private final int tempoDescansoMilissegundos = 5 * 60 * 1000; // <--- 5 MINUTOS REAIS

    public TimerDescanso(ITimerPomodoro timerWrappado) {
        super(timerWrappado);
    }

    @Override
    public void configurar_Rodar(int tempoSegundos, int recompensa, int punicao, User usuario) {
        
        int metadeDoTempo = tempoSegundos / 2;
        
        System.out.println("\n[SISTEMA DE DESCANSO] Ativado! O timer fará uma pausa quando faltar " + metadeDoTempo + "s.");
        
        super.configurar_Rodar(tempoSegundos, recompensa, punicao, usuario);
        
        Timer vigia = new Timer();
        vigia.scheduleAtFixedRate(new TimerTask() {
            boolean jaDescansou = false;

            @Override
            public void run() {
                if (!isRodando() && !jaDescansou) {
                    vigia.cancel();
                    return;
                }

                if (getTempoRestanteSegundos() == metadeDoTempo && !jaDescansou) {
                    jaDescansou = true; 
                    
                    System.out.println("\n[HORA DO DESCANSO] Metade do tempo atingida! Você tem 5 minutos de pausa...");
                    timerWrappado.pausar();

                    Timer timerPausa = new Timer();
                    timerPausa.schedule(new TimerTask() {
                        @Override
                        public void run() {
                            System.out.println("\n[FIM DO DESCANSO] De volta ao foco! Retomando o timer principal...");
                            timerWrappado.retomar();
                            vigia.cancel();
                        }
                    }, tempoDescansoMilissegundos); 
                }
            }
        }, 1000, 1000); 
    }
}