public class SistemaPrincipal {
    public static void main(String[] args) {
        Computador Imac = new Computador();
        Imac.cor = "Preto";
        Imac.estaLigado = true;
        Imac.memoria = 200.50f;
        Imac.nomedousuario = "Isabella";
        Imac.temperatura = 30;

        Imac.desligar();
        Imac.esquentou();
        Imac.memoriaconsumida();
        Imac.status();

    }
}
