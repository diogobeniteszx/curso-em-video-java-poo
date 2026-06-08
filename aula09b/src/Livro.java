public class Livro implements Publicacao {
    private String titulo;
    private String autor;
    private int totPaginas;
    private int pagAtual;
    private boolean aberto;
    private Pessoa leitor;

    public void detalhes() {
        System.out.println("Livro{" + "titulo=" + titulo + ", autor="
                + autor + ",\ntotPaginas=" + totPaginas
                + ", pagAtual=" + pagAtual + ", aberto="
                + aberto + ",\nleitor=" + leitor.getNome() +
                ", idade=" + leitor.getIdade() +
                ", sexo=" + leitor.getSexo() + '}');
    }

    public Livro(String titulo, String autor, int totPaginas, Pessoa leitor) {
        this.titulo = titulo;
        this.autor = autor;
        this.totPaginas = totPaginas;
        this.leitor = leitor;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public int getTotPaginas() {
        return totPaginas;
    }

    public void setTotPaginas(int totPaginas) {
        this.totPaginas = totPaginas;
    }

    public boolean isAberto() {
        return aberto;
    }

    public void setAberto(boolean aberto) {
        this.aberto = aberto;
    }

    public Pessoa getLeitor() {
        return leitor;
    }

    public void setLeitor(Pessoa leitor) {
        this.leitor = leitor;
    }

    public int getPagAtual() {
        return pagAtual;
    }

    public void setPagAtual(int pagAtual) {
        this.pagAtual = pagAtual;
    }

    @Override
    public void abrir() {
        if (this.isAberto()) {
            System.out.println("Impossível abrir um livro já aberto");
        } else {
            this.setAberto(true);
            System.out.println("Abriu o livro");
        }
    }

    @Override
    public void fechar() {
        if (!this.isAberto()) {
            System.out.println("Impossível fechar um livro já fechado");
        } else {
            this.setAberto(false);
            System.out.println("Fechou o livro");
        }
    }

    @Override
    public void folhear(int p) {
        if (this.isAberto() && p <= this.getTotPaginas()) {
            this.setPagAtual(p);
            System.out.println("Folheando...");
        } else {
            System.out.println("Impossível folhear");
        }
    }

    @Override
    public void avancarPag() {
        if (this.isAberto() && this.getPagAtual() < this.getTotPaginas()) {
            this.setPagAtual(this.getPagAtual() + 1);
            System.out.println("Avançou uma pagina");
        } else {
            System.out.println("Impossível avançar");
        }
    }

    @Override
    public void voltarPag() {
        if (this.isAberto() && this.getPagAtual() > 0) {
            this.setPagAtual(this.getPagAtual() - 1);
            System.out.println("Voltou uma pagina");
        } else {
            System.out.println("Impossível voltar");
        }
    }
}
