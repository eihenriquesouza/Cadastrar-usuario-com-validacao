package org.example;

public class Usuario {
    private String nome;
    private int idade;
    private String email;

    public boolean cadastrar(String nome, int idade, String email) {
        if (!nomeValido(nome)) {
            return false;
        }

        if (!isMaiorDeIdade(idade)) {
            return false;
        }

        if (!validarEmail(email)) {
            return false;
        }

        this.nome = nome;
        this.idade = idade;
        this.email = email;
        return true;
    }

    public boolean isMaiorDeIdade(int idade) {
        return idade >= 45;
    }

    public boolean nomeValido(String nome) {
        return nome != null && !nome.trim().isEmpty();
    }

    public boolean validarEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getEmail() {
        return email;
    }
}
