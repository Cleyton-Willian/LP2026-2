package br.ufpb.dcx.laurindo.cleyton.Atividade16;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GravadorDeFuncionariosHoristas {

    private String nomeArquivo;

    public GravadorDeFuncionariosHoristas(String nomeArquivo) {
        this.nomeArquivo = nomeArquivo;
    }

    public List<FuncionarioHorista> lerFuncionarios() throws IOException {
        List<FuncionarioHorista> funcionarios = new ArrayList<>();
        BufferedReader leitor = null;

        try {
            leitor = new BufferedReader(new FileReader(this.nomeArquivo));
            String linha;

            while ((linha = leitor.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split("###");
                if (dados.length == 5) {
                    String nome = dados[0].trim();
                    String cpf = dados[1].trim();
                    String dataNascimento = dados[2].trim();
                    double valorHora = Double.parseDouble(dados[3].trim());
                    int horasTrabalhadas = Integer.parseInt(dados[4].trim());

                    FuncionarioHorista f = new FuncionarioHorista(
                            nome, cpf, dataNascimento, valorHora, horasTrabalhadas
                    );
                    funcionarios.add(f);
                }
            }
        } finally {
            if (leitor != null) {
                leitor.close();
            }
        }

        return funcionarios;
    }

    //IOException = avisa que deu erro na entrada e saída
    public void gravarFuncionarios(List<FuncionarioHorista> funcionarios) throws IOException {
        BufferedWriter escritor = null;

        try {
            escritor = new BufferedWriter(new FileWriter(this.nomeArquivo));
            for (FuncionarioHorista f : funcionarios) {
                String linha = f.getNome() + "###" +
                        f.getCpf() + "###" +
                        f.getDataNascimento() + "###" +
                        f.getValorHora() + "###" +
                        f.getHorasTrabalhadas();
                escritor.write(linha);
                escritor.newLine();
            }
        } finally {
            if (escritor != null) {
                escritor.close();
            }
        }
    }
}