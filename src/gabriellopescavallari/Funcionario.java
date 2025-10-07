package gabriellopescavallari;

public class Funcionario {
    // Atributos da classe
    public String nome;
    public String cargo;
    public double salarioBruto;

    public Funcionario(String nome) {
        this.nome = nome; // Construtor inicializado
    }

    // Método para calcular o salário líquido
    public double calcularSalarioLiquido() {
        double imposto = 0.0;

        if (this.salarioBruto > 4000) {
            imposto = this.salarioBruto * 0.275; // 27,5% de imposto
        } else if (this.salarioBruto >= 2000) {
            imposto = this.salarioBruto * 0.125; // 12,5% de imposto
        }
        // Se for menor que 2000, o imposto continua 0.0 (isento)

        double salarioLiquido = this.salarioBruto - imposto;
        return salarioLiquido; // Retorna o valor calculado
    }
}