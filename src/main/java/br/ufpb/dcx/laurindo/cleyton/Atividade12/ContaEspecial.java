package br.ufpb.dcx.laurindo.cleyton.Atividade12;

public class ContaEspecial extends Conta {
    //Sabendo que a classe Conta é abstrata, implemente a classe ContaEspecial
    // e que é um  tipo especial de conta cujo saldo disponível é dado pela soma do saldo com o crédito  da  conta.
    // A  classe  ContaEspecial tem  um  construtor  que  recebe  o  cpf  do  titular,  o  número da conta, o número da agência, o saldo inicial
    // e também o crédito inicial da  conta.
    //Questão 3:

    private double credito;

    public ContaEspecial(String cpfTitular, String numeroConta, String numeroAgencia, double saldo, double credito){
        super(cpfTitular, numeroConta, numeroAgencia, saldo);
        this.credito = credito;
    }

    public double getSaldoDisponivel(){
        return this.credito + super.getSaldo();
    }

    public double getCredito(){
        return this.credito;
    }

    public void setCredito(double credito){
        this.credito = credito;
    }

}
