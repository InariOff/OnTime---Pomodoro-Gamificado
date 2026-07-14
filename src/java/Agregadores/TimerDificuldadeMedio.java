package Agregadores;

import Decorator.TimerDecorator;
import Decorator.ITimerPomodoro;
import Decorator.ITimerPomodoro;
import Decorator.TimerDecorator;
import Model.Tarefas;
import Model.User;

public class TimerDificuldadeMedio extends TimerDecorator {

    public TimerDificuldadeMedio(ITimerPomodoro timerWrappado) {
        super(timerWrappado);
    }
    @Override
    public void iniciarTimerTarefa(Tarefas tarefa, User usuario) {
        int tempoBase = tarefa.getTempoM() * 60;
        int tempoModificado = (int) (tempoBase * 1);
        int recompensaCalculada = tarefa.getMoedas() + 2; 
        int punicaoCalculada = 1;
        super.configurar_Rodar(tempoModificado, recompensaCalculada, punicaoCalculada, usuario);
    }
}