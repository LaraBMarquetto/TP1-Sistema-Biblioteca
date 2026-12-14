import java.util.Date;

public class Emprestimo {
    private Exemplar exemplar;
    private Membro membro;
    private Date dataRetirada;
    private Date dataDevolucao;

    public Emprestimo (Exemplar exemplar, Membro membro,Date dataRetirada,Date dataDevolucao ){
        this.exemplar = exemplar;
        this.membro = membro;
        this.dataRetirada = dataRetirada;
        this.dataDevolucao = dataDevolucao;
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public Membro getMembro() {
        return membro;
    }

    public Date getDataRetirada() {
        return dataRetirada;
    }

    public Date getDataDevolucao() {return dataDevolucao;}

    public void setDataDevolucao(Date dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }

}
