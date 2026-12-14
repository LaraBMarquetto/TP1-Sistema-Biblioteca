import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CoordenadorEmprestimos {

    private List<Emprestimo> emprestimos = new ArrayList<>();
    public CoordenadorEmprestimos(List<Exemplar> exemplares, List<Membro> membros) {

        // Empréstimos finalizados
        emprestimos.add(new Emprestimo(exemplares.get(37), membros.get(6), diasAtras(40), diasAtras(33)));
        emprestimos.add(new Emprestimo(exemplares.get(1), membros.get(0), diasAtras(30), diasAtras(25)));

        emprestimos.add(new Emprestimo(exemplares.get(95), membros.get(1), diasAtras(28), diasAtras(20)));
        emprestimos.add(new Emprestimo(exemplares.get(153), membros.get(3), diasAtras(18), diasAtras(12)));

        emprestimos.add(new Emprestimo(exemplares.get(183), membros.get(7), diasAtras(15), diasAtras(10)));
        emprestimos.add(new Emprestimo(exemplares.get(55), membros.get(2), diasAtras(9), diasAtras(5)));

        // Empréstimos ativos
        emprestimos.add(new Emprestimo(exemplares.get(62), membros.get(0), diasAtras(8), null));
        emprestimos.add(new Emprestimo(exemplares.get(111), membros.get(4), diasAtras(3), null));

        emprestimos.add(new Emprestimo(exemplares.get(88), membros.get(8), diasAtras(6), null));
        emprestimos.add(new Emprestimo(exemplares.get(100), membros.get(1), diasAtras(2), null));

        emprestimos.add(new Emprestimo(exemplares.get(10), membros.get(4), diasAtras(7), null));
        emprestimos.add(new Emprestimo(exemplares.get(22), membros.get(2), diasAtras(1), null));
    }

    private Date diasAtras(int dias) {
        return new Date(System.currentTimeMillis() - dias * 24L * 60 * 60 * 1000);
    }

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void registrarEmprestimo(Exemplar exemplar, Membro membro) {
        emprestimos.add(new Emprestimo(exemplar, membro, new Date(), null));
    }
    public int contarEmprestimosAtivos(Membro membro) {
        int quantidade = 0;

        for (Emprestimo emprestimo : emprestimos) {
            if (emprestimo.getMembro() == membro &&
                    emprestimo.getDataDevolucao() == null) {
                quantidade++;
            }
        }

        return quantidade;
    }

}