public class ContaCantina {
    private TipoContaEnum tipoConta;
    private double saldo;
    private double limite;
    private double saldoMinimo;

    public ContaCantina(double saldoInicial) {
        this.saldo = saldoInicial;
        this.saldoMinimo = 10.0;
        this.tipoConta = TipoContaEnum.ALUNO;
    }

    public ContaCantina(double saldo, TipoContaEnum tipoConta) {
        this.saldo = saldo;
        this.tipoConta = tipoConta;
        if (tipoConta == TipoContaEnum.PROFESSOR) {
            this.limite = 100.0;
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
        if (this.tipoConta == TipoContaEnum.DIRETOR) {
            this.saldo = this.saldo - valor;
            this.emitirAlertaSaldoBaixo();
        } if (this.tipoConta == TipoContaEnum.PROFESSOR && this.saldo > valor && valor < (this.saldo + this.limite)) {
            this.saldo = this.saldo - valor;
            this.emitirAlertaSaldoBaixo();
        } if (this.tipoConta == TipoContaEnum.ALUNO && this.saldo > valor) {
            this.saldo = this.saldo - valor;
            this.emitirAlertaSaldoBaixo();
        } else {
            System.out.println("Conta sem saldo suficiente");
        }
    }

    public void creditar(double valor) {
        this.saldo = this.saldo + valor;
        if (this.tipoConta == TipoContaEnum.ALUNO && valor > 100.0) {
            this.saldo = this.saldo + 5.0;
        }
        this.emitirAlertaSaldoBaixo();
    }

    public void setSaldoMinimo(double saldoMinimo) {
        this.saldoMinimo = saldoMinimo;
        this.emitirAlertaSaldoBaixo();
    }
}
