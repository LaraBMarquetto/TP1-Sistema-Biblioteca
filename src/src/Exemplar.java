public class Exemplar {

    private String codigoPatrimonio;
    private String estadoConcervacao;
    private Livro livro;

    public Exemplar(String codigoPatrimonio,String estadoConcervacao, Livro livro ){
        this.codigoPatrimonio = codigoPatrimonio;
        this.estadoConcervacao = estadoConcervacao;
        this.livro = livro;
    }

    public String getCodigoPatrimonio() {
        return codigoPatrimonio;
    }

    public String getEstadoConcervacao() {
        return estadoConcervacao;
    }

    public Livro getLivro() {
        return livro;
    }
}
