package br.ufpb.dcx.laurindo.cleyton.Atividade12;

import java.util.LinkedList;
import java.util.List;

public class ProgramaBanco {
    public static void main(String[] args) {
        SistemaBanco meuBanco = new BancoList("Ayla's Bank", "123/321",
                new LinkedList<Conta>());
        Conta contaAyla = new ContaSimples("233.333.345-44", "111-1",
                "222-2", 200.00);
        meuBanco.abrirConta(contaAyla);
        System.out.println(meuBanco.consultarSaldoDisponivelDeConta(
                "111-1", "222-2"));
        meuBanco.sacarDeConta(
                "111-1", "222-2", 200);
        System.out.println(meuBanco.consultarSaldoDisponivelDeConta(
                "111-1", "222-2"));

        //Q4/1
        Conta contaEspecial = new ContaEspecial("434454-74", "333-9", "44-3", 0.0, 300.0);
        meuBanco.abrirConta(contaEspecial);
        //Q4/2
        if (meuBanco.consultarSaldoDisponivelDeConta("333-9", "44-3") == 300.0) {
            System.out.println("O saldo disponível é 300!");
        } else {
            System.out.println("O saldo disponível não é 300.");
        }
        //Q4/3
        Conta contaNovaEspecial = new ContaEspecial("434454-74", "444-5", "44-3", 0.0, 1000.0);
        meuBanco.abrirConta(contaNovaEspecial);
        //Q4/4
        meuBanco.sacarDeConta("444-5", "44-3", 10.0);
        System.out.println("Saldo disponível da conta 444-5: " + meuBanco.consultarSaldoDisponivelDeConta("444-5", "44-3"));
        //Q4/5
        List<Conta> contasDoCliente = meuBanco.pesquisarContasDoCliente("434454-74");
        System.out.println("Quantidade de contas do cliente: " + contasDoCliente.size());
    }
}
// https://www.udemy.com/course/java-curso-completo/?couponCode=CP261128G1
// https://www.udemy.com/course/curso-de-javascript-moderno-do-basico-ao-avancado/?couponCode=CP261128G1