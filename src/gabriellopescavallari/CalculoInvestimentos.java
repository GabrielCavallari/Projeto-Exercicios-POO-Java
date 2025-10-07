package gabriellopescavallari;

public class CalculoInvestimentos {
    // Atributos da classe
    public double valor;
    public int meses;
    public double taxa;

    public CalculoInvestimentos(double valor, int meses, double taxa) {
        // Construtor inicializado
        this.valor = valor;
        this.meses = meses;
        this.taxa = taxa;
    }

    // Método que calcula e imprime o rendimento mês a mês (juros compostos)
    public void retornoInvestimento() {
        double valorAtualizado = this.valor;
        double taxaDecimal = this.taxa / 100.0; // Converte a taxa de % para decimal (ex: 1% -> 0.01)

        System.out.println("--- Simulação de Investimento ---");
        System.out.printf("Valor Inicial: R$ %.2f | Meses: %d | Taxa: %.2f%%\n", this.valor, this.meses, this.taxa);
        
        for (int i = 1; i <= this.meses; i++) {
            valorAtualizado = valorAtualizado * (1 + taxaDecimal);
            System.out.printf("Mês %d: %.2f\n", i, valorAtualizado);
        }
    }
}