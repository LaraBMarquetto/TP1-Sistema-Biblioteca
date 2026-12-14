import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CoordenadorReservas {

    private List<Reserva> reservas = new ArrayList<>();

    public CoordenadorReservas(List<Exemplar> exemplares, List<Membro> membros) {

        reservas.add(new Reserva(exemplares.get(1), membros.get(0), diasAtras(5)));
        reservas.add(new Reserva(exemplares.get(137), membros.get(3), diasAtras(4)));
        reservas.add(new Reserva(exemplares.get(43), membros.get(2), diasAtras(3)));

        reservas.add(new Reserva(exemplares.get(185), membros.get(1), diasAtras(2)));
        reservas.add(new Reserva(exemplares.get(68), membros.get(6), diasAtras(1)));
        reservas.add(new Reserva(exemplares.get(127), membros.get(4), new Date()));
    }

    private Date diasAtras(int dias) {
        return new Date(System.currentTimeMillis() - dias * 24L * 60 * 60 * 1000);
    }

    public List<Reserva> getReservas() {
        return reservas;
    }

    public void registrarReserva(Exemplar exemplar, Membro membro) {
        Reserva reserva = new Reserva(exemplar, membro, new Date());
        reservas.add(reserva);
    }
}