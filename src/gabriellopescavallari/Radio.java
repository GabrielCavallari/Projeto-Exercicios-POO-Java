package gabriellopescavallari;

public class Radio {
    private boolean ligado;
    private int volumeAtual;

    public Radio() {
        this.ligado = false; // Rádio começa desligado
        this.volumeAtual = 5;  // Volume inicial é 5
    }

    // Métodos para interagir com o rádio
    public void ligar() {
        this.ligado = true;
        System.out.println("Rádio ligado.");
    }

    public void desligar() {
        this.ligado = false;
        System.out.println("Rádio desligado.");
    }

    public void aumentarVolume() {
        if (this.ligado) { // Só funciona se o rádio estiver ligado
            if (this.volumeAtual < 10) { // Verifica se não está no máximo
                this.volumeAtual++; // Aumenta o volume
                System.out.println("Volume: " + this.volumeAtual);
            } else {
                System.out.println("Volume já está no máximo (10).");
            }
        } else {
            System.out.println("Não é possível alterar o volume, o rádio está desligado.");
        }
    }

    public void diminuirVolume() {
        if (this.ligado) { // Só funciona se o rádio estiver ligado
            if (this.volumeAtual > 0) { // Verifica se não está no mínimo
                this.volumeAtual--; // Diminui o volume
                System.out.println("Volume: " + this.volumeAtual);
            } else {
                System.out.println("Volume já está no mínimo (0).");
            }
        } else {
            System.out.println("Não é possível alterar o volume, o rádio está desligado.");
        }
    }

    // Método que retorna o volume atual
    public int exibirVolume() {
        return this.volumeAtual;
    }
}