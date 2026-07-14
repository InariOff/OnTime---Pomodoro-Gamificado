package Agregadores;

import Decorator.TimerDecorator;
import Decorator.ITimerPomodoro;
import Decorator.ITimerPomodoro;
import Decorator.TimerDecorator;
import Model.Tarefas;
import Model.User;

public class TimerDificuldadeDificil extends TimerDecorator {

    public TimerDificuldadeDificil(ITimerPomodoro timerWrappado) {
        super(timerWrappado);
    }
    @Override
    public void iniciarTimerTarefa(Tarefas tarefa, User usuario) {
        int tempoBase = tarefa.getTempoM() * 60;
        int tempoModificado = (int) (tempoBase * 0.5);
        int recompensaCalculada = tarefa.getMoedas() + 4; 
        int punicaoCalculada = 3;
        super.configurar_Rodar(tempoModificado, recompensaCalculada, punicaoCalculada, usuario);
    }
}