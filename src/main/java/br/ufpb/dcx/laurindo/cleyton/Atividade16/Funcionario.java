package br.ufpb.dcx.laurindo.cleyton.Atividade16;

import java.util.Objects;

public class Funcionario {

    private String nome;
    private String cpf;
    private String dataNascimento;

    public Funcionario(String nome, String cpf, String dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {return this.nome;}
    public String getCpf() {return this.cpf;}
    public String getDataNascimento() {return this.dataNascimento;}

    public void setNome(String nome) {this.nome = nome;}
    public void setCpf(String cpf) {this.cpf = cpf;}
    public void setDataNascimento(String dataNascimento) {this.dataNascimento = dataNascimento;}

    public String toString(){return "Funcionário de nome: " + getNome() + "com o cpf: " + getCpf() + "com data de nascimento: "
            + getDataNascimento() + "Foi cadastrado com sucesso!";}



    public abstract double calcularSalario();


    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Funcionario that = (Funcionario) o;
        return Objects.equals(cpf, that.cpf);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(cpf);
    }
}
