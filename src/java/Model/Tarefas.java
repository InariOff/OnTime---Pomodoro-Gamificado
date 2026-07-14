package Model;

public class Tarefas {
    
    private int id_tarefa;
    private String titulo_tarefa;
    private int tempoM;
    private int moedas; 
    private Classificacao classificacao; 
    private User usuarioAtual;
    
    public Tarefas() {}
    
    public static TarefasBuilder getBuilder() {
        return new TarefasBuilder();
    }
    
    public static class TarefasBuilder {
        private int id_tarefa;
        private String titulo_tarefa;
        private int tempoM;
        private final int moedas = 1;
        private User usuarioAtual;
        private Classificacao classificacao; 
        
        public TarefasBuilder comId_tarefa(int id_tarefa) {
            this.id_tarefa = id_tarefa;
            return this;
        }

        public TarefasBuilder comTitulo(String titulo) {
            this.titulo_tarefa = titulo;
            return this;
        }

        public TarefasBuilder comTempoM(int tempoM) {
            this.tempoM = tempoM;
            return this;
        }
        
        // APAGUEI O MÉTODO comMoedas() DAQUI! Ninguém mais pode alterar.
        
        public TarefasBuilder comClassificacao(Classificacao classificacao) {
            this.classificacao = classificacao;
            return this;
        }
        
        public TarefasBuilder comUsuario(User usuarioAtual) {
            this.usuarioAtual = usuarioAtual;
            return this;
        }

        public Tarefas constroi() {
            Tarefas trf = new Tarefas();
            trf.id_tarefa = this.id_tarefa;
            trf.titulo_tarefa = this.titulo_tarefa;
            trf.tempoM = this.tempoM;
            trf.moedas = this.moedas;
            trf.usuarioAtual = this.usuarioAtual;
            trf.classificacao = this.classificacao; 
            return trf;
        }
    }
    
    public int getId_tarefa() { return id_tarefa; }
    public String getTitulo_tarefa() { return titulo_tarefa; }
    public int getTempoM() { return tempoM; }
    public int getMoedas() { return moedas; } 
    public User getUsuarioAtual() { return usuarioAtual; }
    public Classificacao getClassificacao() { return classificacao; }
}