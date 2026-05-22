package br.com.etechoracio.model;

import br.com.etechoracio.enums.TipoContaEnum;

public class ContaCantina {

    private TipoContaEnum tipoConta;
    private double saldo;
    private double limite;
    private double saldoMinimo;

    public ContaCantina(double saldo) {
        this.saldo = saldo;
        this.tipoConta = TipoContaEnum.Aluno;
        this.saldoMinimo = 10.0;
        this.limite = 0.0;
    }

    public ContaCantina(TipoContaEnum tipoConta, double saldo) {
        this.tipoConta = tipoConta;
        this.saldo = saldo;
        this.saldoMinimo = 10.0;

        if (this.tipoConta == TipoContaEnum.Professor) {
            this.limite = 100.0;
        } else {
            this.limite = 0.0;
        }
    }

    public void emitirAlertaSaldoBaixo() {
        if (this.saldo <= this.saldoMinimo) {
            System.out.printf("ALERTA DE SALDO BAIXO: R$ %.2f%n", this.saldo);
        } else {
            System.out.printf("Saldo: R$ %.2f%n", this.saldo);
        }
    }

    public void debitar(double valor) {
        boolean podeDebitar = false;

        if (this.tipoConta == TipoContaEnum.Diretor) {
            podeDebitar = true;
        }
        else if (this.tipoConta == TipoContaEnum.Professor) {
            if (this.saldo > valor || valor < (this.saldo + this.limite)) {
                podeDebitar = true;
            }
        }
        else if (this.tipoConta == TipoContaEnum.Aluno) {
            if (this.saldo > valor) {
                podeDebitar = true;
            }
        }

        if (podeDebitar) {
            this.saldo -= valor;
            this.emitirAlertaSaldoBaixo();
        } else {
            System.out.println("Conta sem saldo suficiente");
        }
    }

    public void creditar(double valor) {
        this.saldo += valor;

        if (this.tipoConta == TipoContaEnum.Aluno && valor > 100.0) {
            this.saldo += 5.0;
        }

        this.emitirAlertaSaldoBaixo();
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
        this.emitirAlertaSaldoBaixo();
    }
}