public class OuvirMusica {
    boolean musica;
    boolean som;
    String escuta;

    void status() {
        System.out.println("A música está tocando? " + this.musica);
        System.out.println("Tem som? " + this.som);
        System.out.println("Tá escutando? " + escuta);
    }

    void desmutarSom() {
        this.som = true;
    }

    void mutarSom() {
        this.som = false;
    }

    void pararMusica() {
        this.musica = false;
    }

    void playMusica() {
        this.musica = true;
    }

    void escutar() {
        if (this.musica && this.som) {
            this.escuta = "Sim, estou escutando";
        } else {
            this.escuta = "Não, não estou escutando";
        }
    }
}
