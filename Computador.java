public class Computador {
    String nomedousuario;
    boolean estaLigado;
    String cor;
    int temperatura;
    float memoria;

    void status(){
        System.out.println("Nome do usuário: " + this.nomedousuario);
        System.out.println("Está ligado? " + this.estaLigado);
        System.out.println("Cor: " + this.cor);
        System.out.println("Temperatura: " + this.temperatura);
        System.out.println("Memoria: " + this.memoria);
    }

    void desligar(){
        if (estaLigado) {
            this.estaLigado = false;
            System.out.println("Desligou.");
        } else {
            System.out.println("Já está desligado.");
        }
    }

    void esquentou(){
        this.temperatura += 10;
    }

    void memoriaconsumida() {
        this.memoria -= 10.0f;
    }
}
