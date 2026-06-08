public class Grampeador {
    String cor;
    String tamanho;
    String marca;
    boolean grampo;

    void status() {
        System.out.println("Cor: " + this.cor);
        System.out.println("Tamanho: " + this.tamanho);
        System.out.println("Marca: " + this.marca);
        System.out.println("Tem grampo? " + this.grampo);
    }

    void grampear() {
        if (!this.grampo) {
            System.out.println("Erro! Está sem grampos");
        } else {
            System.out.println("Grampeando...");
        }
    }

    void porGrampo() {
        this.grampo = true;
    }
}
