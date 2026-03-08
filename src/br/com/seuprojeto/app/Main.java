package br.com.seuprojeto.app;

import br.com.seuprojeto.model.Transacao;
import br.com.seuprojeto.service.LeitorCSV;
import br.com.seuprojeto.service.ProcessadorTransacoes;
import br.com.seuprojeto.service.CalculadoraSaldo;

import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // 1. Ler o arquivo CSV
        List<Transacao> transacoes = LeitorCSV.lerArquivo("operacoes.csv");

        // 2. Organizar transações por titular
        Map<String, List<Transacao>> mapaOrganizado = ProcessadorTransacoes.organizarPorTitular(transacoes);

        // 3. Calcular saldo final de cada titular
        Map<String, Double> saldos = CalculadoraSaldo.calcular(mapaOrganizado);

        // 4. Exibir resultado no console
        System.out.println("=== Saldo Final por Titular ===");
        for (String titular : saldos.keySet()) {
            System.out.printf("Titular: %-10s | Saldo: R$ %.2f%n", titular, saldos.get(titular));
        }
    }
}
