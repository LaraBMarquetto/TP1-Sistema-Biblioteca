import java.util.Scanner;
public class MainInformações {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Instanciando os coordenadores
        CoordenadorLivros coordenadorLivros = new CoordenadorLivros();

        CoordenadorExemplares coordenadorExemplares =
                new CoordenadorExemplares(coordenadorLivros.getLivros());

        CoordenadorMembros coordenadorMembros = new CoordenadorMembros();

        CoordenadorEmprestimos coordenadorEmprestimos =
                new CoordenadorEmprestimos(
                        coordenadorExemplares.getExemplares(),
                        coordenadorMembros.getMembros()
                );
        CoordenadorReservas coordenadorReservas =
                new CoordenadorReservas(
                        coordenadorExemplares.getExemplares(),
                        coordenadorMembros.getMembros()
                );


        System.out.println("==================================");
        System.out.println("      INSPEÇÃO DA BIBLIOTECA");
        System.out.println("==================================");


        String printarClasse;
        System.out.println("Qual classe vc quer printar?");
        printarClasse = scanner.nextLine();

        if (printarClasse.equalsIgnoreCase("livros") || printarClasse.equalsIgnoreCase("livro"))  {

            // Aqui vamos imprimir o conteúdo de cada coordenador.

            System.out.println("\n========== LIVROS ==========\n");
            System.out.println("Total de livros: " + coordenadorLivros.getLivros().size() + "\n");

            for (Livro livro : coordenadorLivros.getLivros()) {
                System.out.println("Título: " + livro.getTitulo());
                System.out.println("Autor: " + livro.getAutor());
                System.out.println("ISBN: " + livro.getISBN());
                System.out.println("----------------------------");
            }


        }else if (printarClasse.equalsIgnoreCase("exemplar") || printarClasse.equalsIgnoreCase("exemplares"))  {

        System.out.println("\n========== EXEMPLARES ==========\n");
            System.out.println("Total de exemplares: " + coordenadorExemplares.getExemplares().size() + "\n");

        for (Exemplar exemplar : coordenadorExemplares.getExemplares()) {
            System.out.println("Patrimônio: " + exemplar.getCodigoPatrimonio());
            System.out.println("Conservação: " + exemplar.getEstadoConcervacao());
            System.out.println("Livro: " + exemplar.getLivro().getTitulo());
            System.out.println("----------------------------");

        }

        }else if (printarClasse.equalsIgnoreCase("emprestimo") || printarClasse.equalsIgnoreCase("emprestimos"))  {
            System.out.println("\n========== EMPRÉSTIMOS ==========\n");
            System.out.println("Total de empréstimos: " + coordenadorEmprestimos.getEmprestimos().size() + "\n");

            for (Emprestimo emprestimo : coordenadorEmprestimos.getEmprestimos()) {

                System.out.println("Livro: " +
                        emprestimo.getExemplar().getLivro().getTitulo());

                System.out.println("Patrimônio: " +
                        emprestimo.getExemplar().getCodigoPatrimonio());

                System.out.println("Data de retirada: " +
                        emprestimo.getDataRetirada());

                if (emprestimo.getDataDevolucao() == null) {
                    System.out.println("Situação: ATIVO");
                } else {
                    System.out.println("Situação: FINALIZADO");
                    System.out.println("Data de devolução: " +
                            emprestimo.getDataDevolucao());
                }

                System.out.println("----------------------------");
            }
        }else if (printarClasse.equalsIgnoreCase("membro") || printarClasse.equalsIgnoreCase("membros"))  {
                System.out.println("\n========== MEMBROS ==========\n");
                System.out.println("Total de membros: " + coordenadorMembros.getMembros().size() + "\n");

                for (Membro membro : coordenadorMembros.getMembros()) {
                    System.out.println("Nome: " + membro.getNome());
                    System.out.println("Matrícula: " + membro.getMatricula());
                    System.out.println("Tipo: " + membro.getTipo());
                    System.out.println("----------------------------");
                }

        }else if (printarClasse.equalsIgnoreCase("reserva") || printarClasse.equalsIgnoreCase("reservas")) {

            System.out.println("\n========== RESERVAS ==========\n");

            System.out.println("Total de reservas: " +
                    coordenadorReservas.getReservas().size() + "\n");

            for (Reserva reserva : coordenadorReservas.getReservas()) {

                System.out.println("Livro: " +
                        reserva.getExemplar().getLivro().getTitulo());

                System.out.println("Patrimônio: " +
                        reserva.getExemplar().getCodigoPatrimonio());

                System.out.println("Membro: " +
                        reserva.getMembro().getNome());

                System.out.println("Data da reserva: " +
                        reserva.getDataReserva());

                System.out.println("----------------------------");
            }
        }else{System.out.println("Classe não existe!");}











    }
}
