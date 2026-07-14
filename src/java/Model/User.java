/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author Owari
 */
public class User {
    
    private String cpf;
    private String nome;
    private String email;
    private String senha;
    private String celular;
    private int pin;
    private Integer moedas;
    
    
    public User (){
    }
    
    public static UserBuilder getBuilder() {
        return new UserBuilder();
    }
    
    public static class UserBuilder{
        
        private User Us = new User();
        
        public UserBuilder comCpf(String cpf) {
            Us.cpf = cpf;
            return this;
        }
        
        public UserBuilder comNome(String nome) {
            Us.nome = nome;
            return this;
        }
        
        public UserBuilder comEmail(String email) {
            Us.email = email;
            return this;
        }
        
        public UserBuilder comSenha(String senha) {
            Us.senha = senha;
            return this;
        }
        
        public UserBuilder comCelular(String celular) {
            Us.celular = celular;
            return this;
        }
        
        public UserBuilder comPin(int pin) {
            Us.pin = pin;
            return this;
        }
        
        public UserBuilder comMoedas(Integer moedas) {
            Us.moedas = moedas;
            return this;
        }
        
        public User constroi() {
        return Us;
    }

    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

    public String getCelular() {
        return celular;
    }

    public int getPin() {
        return pin;
    }

    public Integer getMoedas() {
        return moedas;
    }
    
    public void setMoedas(Integer moedas) {
        this.moedas = moedas;
    }
    
    public void adicionarMoedas(int quantidade) {
        this.moedas += quantidade;
    }
        
}
