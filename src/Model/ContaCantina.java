package Model;

import Enums.TipoContaEnum;

public class ContaCantina {
    private TipoContaEnum tipoConta;
    private double saldo;
    private double limite;
    private double saldoMinimo;

    public ContaCantina(double saldo) {
        this.saldo = saldo;
        this.tipoConta = TipoContaEnum.ALUNO;
        this.saldoMinimo = 10.00;
    }

    public ContaCantina(TipoContaEnum tipoConta, double saldo) {
        this.tipoConta = tipoConta;
        this.saldo = saldo;

        if (this.tipoConta == TipoContaEnum.PROFESSOR) {
            this.limite = 100.00;
        }
    }

    public void emitirAlertaSaldoBaixo(){
        if (this.saldo <= this.saldoMinimo) {
            System.out.println("ALERTA DE SALDO BAIXO: R$" + this.saldo);
        }
        else {
            System.out.println("Saldo: R$" + this.saldo);
        }
    }

    public void debitar(double valor) {
        boolean debitado = false;

        if(this.tipoConta == TipoContaEnum.DIRETOR) {
            debitado = true;
        }
        else if (this.tipoConta == TipoContaEnum.PROFESSOR) {
            if(this.saldo > valor && valor < (this.saldo + this.limite))
             debitado = true;
        }
        else if (this.tipoConta == TipoContaEnum.ALUNO) {
            if (this.saldo > valor)
                debitado = true;
        }

        if (debitado) {
            this.saldo -= valor;
            this.emitirAlertaSaldoBaixo();
        }
        else {
            System.out.println("Conta sem saldo suficiente");
        }
    }

    public void creditar(double valor) {
        this.saldo += valor;
        if(this.tipoConta == TipoContaEnum.ALUNO && valor > 100.00) {
            this.saldo += 5.00;
        }
        this.emitirAlertaSaldoBaixo();
    }

    public void setSaldoMinimo(double saldoMinimo){
        this.saldoMinimo = saldoMinimo;
        this.emitirAlertaSaldoBaixo();
    }

}