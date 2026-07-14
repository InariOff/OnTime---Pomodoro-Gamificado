package Decorator;

import Decorator.ITimerPomodoro;
import Model.Tarefas;
import Model.User;

public abstract class TimerDecorator implements ITimerPomodoro {
    protected ITimerPomodoro timerWrappado;

    public TimerDecorator(ITimerPomodoro timerWrappado) {
        this.timerWrappado = timerWrappado;
    }

    @Override
    public void iniciarTimerTarefa(Tarefas tarefa, User usuario) {
        timerWrappado.iniciarTimerTarefa(tarefa, usuario);
    }

    @Override
    public void configurar_Rodar(int tempoSegundos, int recompensa, int punicao, User usuario) {
        timerWrappado.configurar_Rodar(tempoSegundos, recompensa, punicao, usuario);
    }

    @Override
    public void terminarAntecipadamente() throws Exception {
        timerWrappado.terminarAntecipadamente();
    }

    @Override public int getTempoRestanteSegundos() { 
        return timerWrappado.getTempoRestanteSegundos(); 
    }
    
    @Override public boolean isRodando() { 
        return timerWrappado.isRodando(); 
    }
    
    @Override public void pausar() { 
        timerWrappado.pausar(); 
    }
    
    @Override public void retomar() { 
        timerWrappado.retomar(); 
    }
    
    @Override
    public void desistir() throws Exception {
        timerWrappado.desistir();
    }
    
    
}