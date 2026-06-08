public class ExeAula02b {
    public static void main(String[] args) {
        Grampeador g1 = new Grampeador();
        g1.cor = "Preto";
        g1.marca = "Jocar";
        g1.tamanho = "Pp";

        g1.porGrampo();
        g1.status();
        g1.grampear();

        System.out.println();

        OuvirMusica om = new OuvirMusica();
        om.playMusica();
        om.desmutarSom();
        om.escutar();
        om.status();
    }
}
