package src.model;

import src.enums.TipoContaEnum;

public class ContaCantina {
    private TipoContaEnum tipoConta;
    private double saldo;
    private double limite;
    private double saldoMinimo;


    public ContaCantina(double saldo) {
        this.saldo = saldo;
        this.tipoConta = TipoContaEnum.ALUNO;
        this.saldoMinimo = 10.0;
    }

    public ContaCantina(double saldo, TipoContaEnum tipoConta) {
        this.saldo = saldo;
        this.tipoConta = tipoConta;

        if(this.tipoConta == TipoContaEnum.PROFESSOR){
            this.limite = 100.0;
            this.saldoMinimo = 0.0;
        }
        else{
            this.limite = 0.0;
        }
    }

    public void emitirAlertaSaldoBaixo() {
        if (this.saldo <= this.saldoMinimo) {
            System.out.println("ALERTA DE SALDO BAIXO: R$ " + this.saldo);
        } else {
            System.out.println("Saldo: R$ " + this.saldo);
        }
    }

    public void debitar(double valor) {
        boolean podeDebitar = false;

        if (this.tipoConta == TipoContaEnum.DIRETOR) {
            podeDebitar = true;
        }

        else if (this.tipoConta == TipoContaEnum.PROFESSOR && saldo > valor && valor < saldo + limite) {
            podeDebitar = true;
        }

        else if (this.tipoConta == TipoContaEnum.ALUNO && saldo > valor) {
            podeDebitar = true;
        }

        if (podeDebitar) {
            this.saldo -= valor;
            this.emitirAlertaSaldoBaixo();
        }

        else{
            System.out.println("Conta sem saldo suficiente.");
        }
    }

    public void creditar(double valor) {
        this.saldo += valor;

        if (this.tipoConta == TipoContaEnum.ALUNO && valor > 100.0) {
            this.saldo += 5.0;
        }

        this.emitirAlertaSaldoBaixo();
    }

    public void setSaldoMinimo(double saldoMinimo) {
        this.saldoMinimo = saldoMinimo;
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
}



