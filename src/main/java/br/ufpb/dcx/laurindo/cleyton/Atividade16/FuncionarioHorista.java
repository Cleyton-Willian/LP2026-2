package br.ufpb.dcx.laurindo.cleyton.Atividade16;

public class FuncionarioHorista extends Funcionario{

    private double valorHora;
    private int horasTrabalhadas;

    public FuncionarioHorista(String nome, String cpf,String dataNascimento,double valorHora, int horasTrabalhadas){
        super(nome, cpf, dataNascimento);
        this.valorHora = valorHora;
        this.horasTrabalhadas = horasTrabalhadas;
    }

    @Override
    public double calcularSalario(){return this.valorHora * this.horasTrabalhadas;}


    public double getValorHora() { return this.valorHora; }
    public int getHorasTrabalhadas() { return this.horasTrabalhadas; }

    public void setValorHora(double valorHora) { this.valorHora = valorHora; }
    public void setHorasTrabalhadas(int horasTrabalhadas) { this.horasTrabalhadas = horasTrabalhadas; }

    @Override
    public String toString() {
        return "FuncionarioHorista{" +
                "nome='" + getNome() + '\'' +
                ", cpf='" + getCpf() + '\'' +
                ", valorHora=" + valorHora +
                ", horasTrabalhadas=" + horasTrabalhadas +
                ", salarioCalculado=" + String.format("%.2f", calcularSalario()) +
                '}';
    }

}