
package Decorator;

import Model.Tarefas;
import Model.User;

public interface ITimerPomodoro {
    void iniciarTimerTarefa(Tarefas tarefa, User usuario);
    void configurar_Rodar(int tempoSegundos, int recompensa, int punicao, User usuario);
    void terminarAntecipadamente() throws Exception;
    int getTempoRestanteSegundos();
    boolean isRodando();
    void pausar();
    void retomar();
    void desistir() throws Exception;
    
}
