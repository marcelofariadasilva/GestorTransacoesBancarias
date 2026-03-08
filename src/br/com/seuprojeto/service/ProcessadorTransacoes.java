package br.com.seuprojeto.service;

import br.com.seuprojeto.model.Transacao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProcessadorTransacoes {

    // Método para agrupar transações por titular
    public static Map<String, List<Transacao>> organizarPorTitular(List<Transacao> transacoes) {
        Map<String, List<Transacao>> mapa = new HashMap<>();

        for (Transacao t : transacoes) {
            // Se o titular ainda não existe no mapa, cria uma nova lista
            mapa.computeIfAbsent(t.getTitular(), k -> new ArrayList<>()).add(t);
        }

        return mapa;
    }
}
