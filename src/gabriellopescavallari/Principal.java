package gabriellopescavallari;

public class Principal {

 
    public static void main(String[] args) {
        System.out.println("### INICIANDO TESTES DO PROJETO ###\n");

        // --- 1. Testando a classe Funcionario ---
        System.out.println("--- Teste Funcionario ---");
        // Criando um objeto (instância) da classe Funcionario
        Funcionario func1 = new Funcionario("Gabriel Cavallari");
        func1.cargo = "Desenvolvedor Java";
        func1.salarioBruto = 3500.00;
        
        // Chamando o método para calcular o salário e guardando o resultado
        double liquido = func1.calcularSalarioLiquido();
        System.out.printf("O salário líquido de %s é R$ %.2f\n\n", func1.nome, liquido);

        // --- 2. Testando a classe ContaBancaria ---
        System.out.println("--- Teste Conta Bancária ---");
        ContaBancaria minhaConta = new ContaBancaria("001", "12345-6");
        minhaConta.imprimirConta(); // Mostra o estado inicial
        minhaConta.depositar(1500.00);
        minhaConta.sacar(500.00);
        minhaConta.sacar(2000.00); // Deve falhar (saldo insuficiente)
        minhaConta.imprimirConta(); // Mostra o estado final
        System.out.println();
        
        // --- 3. Testando a classe CalculoInvestimentos ---
        System.out.println("--- Teste Investimentos ---");
        CalculoInvestimentos invest = new CalculoInvestimentos(100.00, 6, 1);
        invest.retornoInvestimento();
        System.out.println();

        // --- 4. Testando a classe Radio ---
        System.out.println("--- Teste Rádio ---");
        Radio meuRadio = new Radio();
        meuRadio.aumentarVolume(); // Deve falhar, pois o rádio está desligado
        meuRadio.ligar();
        meuRadio.aumentarVolume(); // Agora funciona (Volume: 6)
        meuRadio.aumentarVolume(); // Volume: 7
        // Loop para tentar aumentar até o máximo e passar do limite
        for(int i = 0; i < 5; i++) { 
            meuRadio.aumentarVolume();
        }
        meuRadio.diminuirVolume(); // Volume: 9
        meuRadio.desligar();
        meuRadio.diminuirVolume(); // Deve falhar, pois o rádio está desligado
        
        System.out.println("\n### FIM DOS TESTES ###");
    }
}