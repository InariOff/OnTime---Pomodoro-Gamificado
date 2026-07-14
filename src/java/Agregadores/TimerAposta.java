package Agregadores;

import Decorator.TimerDecorator;
import Decorator.ITimerPomodoro;
import Decorator.ITimerPomodoro;
import Decorator.TimerDecorator;
import Model.User;

public class TimerAposta extends TimerDecorator {
    
    private int valorAposta;

    public TimerAposta(ITimerPomodoro timerWrappado, int valorAposta) {
        super(timerWrappado);
        this.valorAposta = valorAposta;
    }

    @Override
    public void configurar_Rodar(int tempoSegundos, int recompensa, int punicao, User usuario) {
        
        int recompensaComAposta = recompensa + ((this.valorAposta * 2)- this.valorAposta);
        int punicaoComAposta = punicao + this.valorAposta;
        
        System.out.println("Aposta registrada: " + this.valorAposta + " moedas.");
        
        super.configurar_Rodar(tempoSegundos, recompensaComAposta, punicaoComAposta, usuario);
    }
}