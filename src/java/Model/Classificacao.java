package Model;

public class Classificacao {
    
    private int id;
    private String nome;
    private User usuario; 
    
    public Classificacao() {}

    public Classificacao(int id, String nome, User usuario) {
        this.id = id;
        this.nome = nome;
        this.usuario = usuario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public User getUsuario() {
        return usuario;
    }

    public void setUsuario(User usuario) {
        this.usuario = usuario;
    }
}