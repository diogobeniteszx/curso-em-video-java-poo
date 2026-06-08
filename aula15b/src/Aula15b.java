public class Aula15b {
    public static void main(String[] args) {
        Video[] v = new Video[3];
        v[0] = new Video("Aula 1 de POO");
        v[1] = new Video("Aula 12 de PHP");
        v[2] = new Video("Aula 10 de HTML 5");

        Gafanhoto[] g = new Gafanhoto[2];
        g[0] = new Gafanhoto("Jubileu", 22, "M", "juba");
        g[1] = new Gafanhoto("Creuza", 12, "F", "creuzita");

        Vizualizacao[] vis = new Vizualizacao[2];
        vis[0] = new Vizualizacao(g[0], v[2]);
        vis[0].avaliar();
        System.out.println(vis[0]);

        vis[1] = new Vizualizacao(g[0], v[1]);
        vis[0].avaliar(87);
        System.out.println(vis[1]);
    }
}
