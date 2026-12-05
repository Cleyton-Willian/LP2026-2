package br.ufpb.dcx.laurindo.cleyton.Atividade16;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProgramaFuncionarios {

    public static void main(String[] args) {
        String nomeArquivo = "funcionariosHoristas.txt";
        List<FuncionarioHorista> funcionarios = new ArrayList<>();

        try (BufferedReader leitor = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;

            while ((linha = leitor.readLine()) != null) {
                if (linha.trim().isEmpty()) {
                    continue;
                }

                String[] dados = linha.split(";");
                if (dados.length == 5) {
                    String nome = dados[0].trim();
                    String cpf = dados[1].trim();
                    String dataNascimento = dados[2].trim();
                    double valorHora = Double.parseDouble(dados[3].trim());
                    int horasTrabalhadas = Integer.parseInt(dados[4].trim());

                    funcionarios.add(new FuncionarioHorista(nome, cpf, dataNascimento, valorHora, horasTrabalhadas));
                }
            }

            System.out.println("=== Funcionários Horistas Lidos do Arquivo ===");
            for (FuncionarioHorista f : funcionarios) {
                System.out.println(f);
            }

        } catch (IOException e) {
            System.out.println("Aviso: Arquivo não encontrado ou vazio. Uma nova lista será iniciada.");
        } catch (NumberFormatException e) {
            System.err.println("Erro no formato numérico de algum dado no arquivo: " + e.getMessage());
        }

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("\n=== Cadastrar Novo Funcionário Horista ===");

            System.out.print("Nome: ");
            String nome = scanner.nextLine();

            System.out.print("CPF: ");
            String cpf = scanner.nextLine();

            System.out.print("Data de Nascimento (dd/MM/aaaa): ");
            String dataNascimento = scanner.nextLine();

            System.out.print("Valor da Hora (ex: 55.5): ");
            double valorHora = Double.parseDouble(scanner.nextLine());

            System.out.print("Horas Trabalhadas: ");
            int horasTrabalhadas = Integer.parseInt(scanner.nextLine());

            FuncionarioHorista novoFuncionario = new FuncionarioHorista(nome, cpf, dataNascimento, valorHora, horasTrabalhadas);
            funcionarios.add(novoFuncionario);

        } catch (NumberFormatException e) {
            System.err.println("Erro: Valor numérico inválido digitado. Operação cancelada.");
            return;
        }

        // 3. GRAVAÇÃO DA LISTA ATUALIZADA NO ARQUIVO
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(nomeArquivo))) {
            for (FuncionarioHorista f : funcionarios) {
                String linha = f.getNome() + ";" +
                        f.getCpf() + ";" +
                        f.getDataNascimento() + ";" +
                        f.getValorHora() + ";" +
                        f.getHorasTrabalhadas();
                escritor.write(linha);
                escritor.newLine();
            }
            System.out.println("\nLista atualizada gravada com sucesso em '" + nomeArquivo);

        } catch (IOException e) {
            System.err.println("Erro ao gravar no arquivo '" + nomeArquivo + "': " + e.getMessage());
        }
    }
}
