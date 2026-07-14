package Agregadores;

import Decorator.TimerDecorator;
import Decorator.ITimerPomodoro;
import Decorator.ITimerPomodoro;
import Decorator.TimerDecorator;
import Model.Tarefas;
import Model.User;

public class TimerDificuldadeFacil extends TimerDecorator {

    public TimerDificuldadeFacil(ITimerPomodoro timerWrappado) {
        super(timerWrappado);
    }
    @Override
    public void iniciarTimerTarefa(Tarefas tarefa, User usuario) {
        int tempoBase = tarefa.getTempoM() * 60;
        int tempoModificado = (int) (tempoBase * 2);
        int recompensaCalculada = 1; 
        int punicaoCalculada = 3;
        super.configurar_Rodar(tempoModificado, recompensaCalculada, punicaoCalculada, usuario);
    }
}