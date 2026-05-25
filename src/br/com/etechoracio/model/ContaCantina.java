package br.com.etechoracio.model;

import br.com.etechoracio.enums.TipoContaEnum;

public class ContaCantina {
    private TipoContaEnum tipoConta;
    private double saldo;
    private double limite;
    private double saldoMinimo;

    public ContaCantina(double saldo) {
        this.tipoConta = TipoContaEnum.ALUNO;
        this.saldo = saldo;
        this.saldoMinimo = 10;
    }

    public ContaCantina(TipoContaEnum tipoConta, double saldo) {
        this.tipoConta = tipoConta;
        this.saldo = saldo;
        this.saldoMinimo = 10;
        if (tipoConta == TipoContaEnum.PROFESSOR) {
            this.limite = 100;
        }
    }

    public void emitirAlertaSaldoBaixo() {
        if (saldo <= saldoMinimo) {
            System.out.println("ALERTA DE SALDO BAIXO: R$ " + saldo);
        } else {
            System.out.println("Saldo: R$ " + saldo);
        }
    }

    public void debitar(double valor) {
        if (tipoConta == TipoContaEnum.DIRETOR) {
            saldo -= valor;
            emitirAlertaSaldoBaixo();
        } else if (tipoConta == TipoContaEnum.PROFESSOR && saldo > valor && valor < (saldo + limite)) {
            saldo -= valor;
            emitirAlertaSaldoBaixo();
        } else if (tipoConta == TipoContaEnum.ALUNO && saldo > valor) {
            saldo -= valor;
            emitirAlertaSaldoBaixo();
        } else {
            System.out.println("Conta sem saldo suficiente.");
        }
    }

    public void creditar(double valor) {
        saldo += valor;
        emitirAlertaSaldoBaixo();
        if (tipoConta == TipoContaEnum.ALUNO && valor > 100) {
            saldo += 5;
        }
    }

    public TipoContaEnum getTipoConta() {
        return tipoConta;
    }

    public void setTipoConta(TipoContaEnum tipoConta) {
        this.tipoConta = tipoConta;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public double getLimite() {
        return limite;
    }

    public void setLimite(double limite) {
        this.limite = limite;
    }

    public double getSaldoMinimo() {
        return saldoMinimo;
    }

    public void setSaldoMinimo(double saldoMinimo) {
        this.saldoMinimo = saldoMinimo;
        emitirAlertaSaldoBaixo();
    }
}