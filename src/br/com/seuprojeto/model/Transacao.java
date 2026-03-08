package br.com.seuprojeto.model;

import java.time.LocalDateTime;

public class Transacao {
    private String agencia;
    private String conta;
    private String banco;
    private String titular;
    private String operacao; // "SAQUE" ou "DEPOSITO"
    private double valor;    // valor da operação
    private LocalDateTime dataHora;

    public Transacao(String agencia, String conta, String banco, String titular,
                     String operacao, double valor, LocalDateTime dataHora) {
        this.agencia = agencia;
        this.conta = conta;
        this.banco = banco;
        this.titular = titular;
        this.operacao = operacao;
        this.valor = valor;
        this.dataHora = dataHora;
    }

    // Getters
    public String getAgencia() { return agencia; }
    public String getConta() { return conta; }
    public String getBanco() { return banco; }
    public String getTitular() { return titular; }
    public String getOperacao() { return operacao; }
    public double getValor() { return valor; }
    public LocalDateTime getDataHora() { return dataHora; }

    @Override
    public String toString() {
        return titular + " - " + operacao + " R$" + valor + " em " + dataHora;
    }

    // Para eliminar duplicados
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Transacao)) return false;
        Transacao outra = (Transacao) obj;
        return this.titular.equals(outra.titular) &&
                this.operacao.equals(outra.operacao) &&
                this.valor == outra.valor &&
                this.dataHora.equals(outra.dataHora);
    }

    @Override
    public int hashCode() {
        return titular.hashCode() + operacao.hashCode() +
                Double.valueOf(valor).hashCode() + dataHora.hashCode();
    }
}

