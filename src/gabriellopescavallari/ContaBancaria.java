package gabriellopescavallari;

public class ContaBancaria {
    // Atributos da classe
    public String agencia;
    public String numeroConta;
    private double saldo; // Atributo privado para garantir a integridade

    
    public ContaBancaria(String agencia, String numeroConta) {
        // Construtor inicializado
        this.agencia = agencia;
        this.numeroConta = numeroConta;
        this.saldo = 0; // Saldo sempre começa em zero
    }

    // Método para adicionar valor ao saldo
    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    // Método para retirar valor do saldo
    public void sacar(double valor) {
        if (valor > 0 && valor <= this.saldo) {
            this.saldo -= valor; // O mesmo que: this.saldo = this.saldo - valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Saque não realizado. Saldo insuficiente ou valor inválido.");
        }
    }

    // Método para imprimir os dados da conta
    public void imprimirConta() {
        System.out.println("-------------------------");
        System.out.println("Agência: " + this.agencia);
        System.out.println("Conta: " + this.numeroConta);
        System.out.printf("Saldo: R$ %.2f\n", this.saldo);
        System.out.println("-------------------------");
    }
}