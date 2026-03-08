package br.com.seuprojeto.service;

import br.com.seuprojeto.model.Transacao;  // ajuste aqui

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CalculadoraSaldo {

    public static Map<String, Double> calcular(Map<String, List<Transacao>> mapaTransacoes) {
        Map<String, Double> saldos = new HashMap<>();

        for (String titular : mapaTransacoes.keySet()) {
            double saldo = 0.0;

            for (Transacao t : mapaTransacoes.get(titular)) {
                String operacao = t.getOperacao().trim().toUpperCase();
                if (operacao.equals("DEPOSITO")) {
                    saldo += t.getValor();
                } else if (operacao.equals("SAQUE")) {
                    saldo -= t.getValor();
                }
            }

            saldos.put(titular, saldo);
        }

        return saldos;  // faltava esta linha
    }
}
