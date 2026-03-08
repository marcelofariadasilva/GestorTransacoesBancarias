package br.com.seuprojeto.service;

import br.com.seuprojeto.model.Transacao;

import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class LeitorCSV {

    public static List<Transacao> lerArquivo(String caminho) {
        List<Transacao> transacoes = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ISO_DATE_TIME;

        try (BufferedReader br = new BufferedReader(new FileReader(caminho))) {
            String linha;
            br.readLine(); // pula cabeçalho

            while ((linha = br.readLine()) != null) {
                String[] dados = linha.split(",");

                String agencia = dados[0];
                String conta = dados[1];
                String banco = dados[2];
                String titular = dados[3];
                String operacao = dados[4];
                double valor = Double.parseDouble(dados[5]); // assumindo que o CSV terá valor
                LocalDateTime dataHora = LocalDateTime.parse(dados[6], formatter);

                Transacao t = new Transacao(agencia, conta, banco, titular, operacao, valor, dataHora);
                transacoes.add(t);
            }
        } catch (Exception e) {
            System.err.println("Erro ao ler arquivo: " + e.getMessage());
        }

        return transacoes;
    }
}
