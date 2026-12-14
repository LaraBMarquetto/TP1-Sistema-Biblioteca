import java.util.Scanner;
import java.util.Comparator;
import java.util.List;
import java.util.ArrayList;
import java.util.Date;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Instanciando os coordenadores
        CoordenadorLivros coordenadorLivros = new CoordenadorLivros();
        CoordenadorExemplares coordenadorExemplares = new CoordenadorExemplares(coordenadorLivros.getLivros());
        CoordenadorMembros coordenadorMembros = new CoordenadorMembros();
        CoordenadorEmprestimos coordenadorEmprestimos = new CoordenadorEmprestimos(coordenadorExemplares.getExemplares(), coordenadorMembros.getMembros());
        CoordenadorReservas coordenadorReservas = new CoordenadorReservas(coordenadorExemplares.getExemplares(), coordenadorMembros.getMembros());

        int exemplaresDisponiveis = coordenadorExemplares.getExemplares().size();
        int livrosDisponiveis = coordenadorLivros.getLivros().size();
        int limiteEmprestimo = 3;
        int livrosEmprestados;

        boolean continuar = true;

        System.out.println("Bem-vindo à Biblioteca!");
        System.out.println("Digite seu nome completo:");

        String nomeMembro = scanner.nextLine();

        Membro membroLogado = null;

        boolean encontrado = false;

        for (Membro membro : coordenadorMembros.getMembros()) {
            if (membro.getNome().equalsIgnoreCase(nomeMembro)) {
                membroLogado = membro;
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("Membro não encontrado! Acesso encerrado.");
            scanner.close();
            return;
        }

        livrosEmprestados = coordenadorEmprestimos.contarEmprestimosAtivos(membroLogado);

        System.out.println("Você possui " + livrosEmprestados + " livros emprestados.");


        if (livrosEmprestados < 0 || livrosEmprestados > limiteEmprestimo) {
            System.out.println("Quantidade inválida!");
            scanner.close();
            return;
        }

        while (continuar) {
            System.out.println("\nNo momento você possui " + livrosEmprestados + " livros emprestados.");
            System.out.println("O que deseja fazer?");
            System.out.println("1 - Consultar acervo");
            System.out.println("2 - Solicitar empréstimo");
            System.out.println("3 - Devolver livro");
            System.out.println("4 - Reservar um livro");
            System.out.println("5 - Sair");

            int opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.println("\n========== ACERVO ==========\n");
                System.out.println("Total de livros: " + coordenadorLivros.getLivros().size() + "\n");

                for (Livro livro : coordenadorLivros.getLivros().stream()
                        .sorted(Comparator.comparing(Livro::getTitulo))
                        .toList()) {
                    int numeroLivro = coordenadorLivros.getLivros().indexOf(livro) + 1;
                    System.out.println("Livro " + numeroLivro + " - " + livro.getTitulo() + " - " +
                            coordenadorExemplares.getExemplares().stream()
                                    .filter(exemplar -> exemplar.getLivro() == livro)
                                    .count() + " exemplares");
                    System.out.println("----------------------------");
                }

            } else if (opcao == 2) {

                if (livrosEmprestados < 0) {
                    System.out.println("Valor inválido!");

                } else if (livrosEmprestados < limiteEmprestimo) {
                    System.out.println("Livros disponíveis -- " + livrosDisponiveis);
                    System.out.println("Digite o título do livro que deseja emprestar:");
                    String tituloDigitado = scanner.nextLine();

                    Livro livroEncontrado = null;

                    for (Livro livro : coordenadorLivros.getLivros()) {
                        if (livro.getTitulo().trim().equalsIgnoreCase(tituloDigitado.trim())) {
                            livroEncontrado = livro;
                            break;
                        }
                    }


                    if (livroEncontrado == null) {
                        System.out.println("Livro não encontrado!");
                    } else {
                        System.out.println("Livro encontrado: " + livroEncontrado.getTitulo());

                        System.out.println("\n========== EXEMPLARES ==========");

                        int exemplaresEspecifico = 0;

                        List<Exemplar> exemplaresDisponiveisDoLivro = new ArrayList<>();

                        for (Exemplar exemplar : coordenadorExemplares.getExemplares()) {

                            if (exemplar.getLivro() == livroEncontrado) {

                                exemplaresEspecifico++;

                                boolean estaEmprestado = false;

                                for (Emprestimo emprestimo : coordenadorEmprestimos.getEmprestimos()) {

                                    if (emprestimo.getExemplar() == exemplar &&
                                            emprestimo.getDataDevolucao() == null) {

                                        estaEmprestado = true;
                                        break;
                                    }
                                }
                                System.out.println("Patrimônio: " + exemplar.getCodigoPatrimonio());
                                System.out.println("Conservação: " + exemplar.getEstadoConcervacao());

                                if (estaEmprestado) {
                                    System.out.println("Situação: EMPRESTADO");
                                } else {
                                    System.out.println("Situação: DISPONÍVEL");
                                    exemplaresDisponiveisDoLivro.add(exemplar);
                                }

                                System.out.println("----------------------------");
                            }
                        }

                        System.out.println("Total de exemplares: " + exemplaresEspecifico);
                        System.out.println("Exemplares disponíveis: " + exemplaresDisponiveisDoLivro.size());
                        System.out.println("Exemplares emprestados: " +
                                (exemplaresEspecifico - exemplaresDisponiveisDoLivro.size()));

                        if (exemplaresDisponiveisDoLivro.isEmpty()) {

                            System.out.println("Todos os exemplares estão emprestados!");
                            continue;

                        } else {

                            Exemplar exemplarEscolhido = null;

                            // Se houver somente um exemplar disponível

                            if (exemplaresDisponiveisDoLivro.size() == 1) {

                                exemplarEscolhido = exemplaresDisponiveisDoLivro.get(0);

                                System.out.println("Único exemplar disponível: " +
                                        exemplarEscolhido.getCodigoPatrimonio());

                            } else {

                                // Se houver mais de um, o membro escolhe qual ele quer
                                System.out.println("\nQual exemplar deseja emprestar?");

                                for (int i = 0; i < exemplaresDisponiveisDoLivro.size(); i++) {

                                    Exemplar exemplar = exemplaresDisponiveisDoLivro.get(i);

                                    System.out.println((i + 1) + " - Patrimônio: " +
                                            exemplar.getCodigoPatrimonio() +
                                            " | Conservação: " +
                                            exemplar.getEstadoConcervacao());
                                }

                                int escolha = scanner.nextInt();
                                scanner.nextLine();

                                if (escolha >= 1 && escolha <= exemplaresDisponiveisDoLivro.size()) {

                                    exemplarEscolhido = exemplaresDisponiveisDoLivro.get(escolha - 1);

                                } else {

                                    System.out.println("Opção inválida!");
                                }
                            }

                            // Registrando o empréstimo
                            if (exemplarEscolhido != null) {

                                coordenadorEmprestimos.registrarEmprestimo(
                                        exemplarEscolhido,
                                        membroLogado
                                );

                                livrosEmprestados++;
                                livrosEmprestados = livrosEmprestados++;
                                System.out.println("\n========== EMPRÉSTIMO ==========");
                                System.out.println("Membro: " + membroLogado.getNome());
                                System.out.println("Livro: " + livroEncontrado.getTitulo());
                                System.out.println("Patrimônio: " + exemplarEscolhido.getCodigoPatrimonio());
                                System.out.println("Data: " + new java.util.Date());
                                System.out.println("Empréstimo registrado com sucesso!");
                            }
                        }
                    }

                }else {System.out.println("Não é possivel emprestar mais livros.");}

            }else if (opcao == 3 ) {
                List<Emprestimo> emprestimosAtivos = new ArrayList<>();

                // Encontrar os empréstimos ativos do membro logado
                for (Emprestimo emprestimo : coordenadorEmprestimos.getEmprestimos()) {

                    if (emprestimo.getMembro() == membroLogado &&
                            emprestimo.getDataDevolucao() == null) {

                        emprestimosAtivos.add(emprestimo);
                    }
                }
                if (emprestimosAtivos.isEmpty()) {
                    System.out.println("Você não possui livros emprestados!");

                } else {
                    System.out.println("Você possui " + emprestimosAtivos.size()
                            + " livros emprestados.");

                    // Mostrar os livros numerados

                    for (int i = 0; i < emprestimosAtivos.size(); i++) {

                        Emprestimo emprestimo = emprestimosAtivos.get(i);

                        System.out.println((i + 1) + " - "
                                + emprestimo.getExemplar().getLivro().getTitulo());
                    }

                    System.out.println("Qual livro deseja devolver?");
                    int escolha = scanner.nextInt();

                    if (escolha < 1 || escolha > emprestimosAtivos.size()) {
                        System.out.println("Opção inválida!");
                    } else {

                        Emprestimo emprestimoEscolhido =
                                emprestimosAtivos.get(escolha - 1);

                        emprestimoEscolhido.setDataDevolucao(new Date());

                        livrosEmprestados = coordenadorEmprestimos
                                .contarEmprestimosAtivos(membroLogado);

                        System.out.println("Devolução registrada com sucesso!");
                    }
                }

            } else if (opcao == 4) { // Solicitar reserva

                System.out.println("Digite o título do livro que deseja reservar:");
                String tituloDigitado = scanner.nextLine();

                Livro livroEncontrado = null;

                // Procurar o livro no catálogo
                for (Livro livro : coordenadorLivros.getLivros()) {
                    if (livro.getTitulo().trim().equalsIgnoreCase(tituloDigitado.trim())) {
                        livroEncontrado = livro;
                        break;
                    }
                }

                if (livroEncontrado == null) {
                    System.out.println("Nome inválido! Livro não encontrado.");

                } else {
                    boolean existeExemplarDisponivel = false;

                    // Verificar os exemplares daquele livro
                    for (Exemplar exemplar : coordenadorExemplares.getExemplares()) {

                        if (exemplar.getLivro() == livroEncontrado) {

                            boolean emprestado = false;

                            // Verificar se o exemplar possui empréstimo ativo
                            for (Emprestimo emprestimo : coordenadorEmprestimos.getEmprestimos()) {

                                if (emprestimo.getExemplar() == exemplar &&
                                        emprestimo.getDataDevolucao() == null) {
                                    emprestado = true;
                                    break;
                                }
                            }

                            if (!emprestado) {
                                existeExemplarDisponivel = true;
                                break;
                            }
                        }
                    }

                    if (existeExemplarDisponivel) {
                        System.out.println("Há um exemplar disponível!");
                        System.out.println("Solicite um empréstimo.");

                    } else {
                        Exemplar exemplarParaReserva = null;

                        for (Exemplar exemplar : coordenadorExemplares.getExemplares()) {
                            if (exemplar.getLivro() == livroEncontrado) {
                                exemplarParaReserva = exemplar;
                                break;
                            }
                        }

                        if (exemplarParaReserva != null) {
                            coordenadorReservas.registrarReserva(
                                    exemplarParaReserva, membroLogado);

                            System.out.println("Reserva registrada com sucesso!");
                            System.out.println("Livro: " + livroEncontrado.getTitulo());
                        }
                    }
                }
            }else if (opcao == 5) {
                break;
            } else {
               System.out.println("Opção inválida!");
            }

        }
        System.out.println("No momento você possui já " + livrosEmprestados + " livros emprestados. Não é possivel emprestar mais livros.");
        System.out.println("Programa encerrado!");
        scanner.close();
    }
}