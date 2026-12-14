import java.util.Date;

public class Reserva {

    private Exemplar exemplar;
    private Membro membro;
    private Date dataReserva;

    public Reserva(Exemplar exemplar, Membro membro, Date dataReserva ){
        this.exemplar = exemplar;
        this.membro = membro;
        this.dataReserva = dataReserva;
    }

    public Exemplar getExemplar() {
        return exemplar;
    }

    public Membro getMembro() {
        return membro;
    }

    public Date getDataReserva() {
        return dataReserva;
    }
}
