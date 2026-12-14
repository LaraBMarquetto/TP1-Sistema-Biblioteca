import java.util.ArrayList;
import java.util.List;

public class CoordenadorLivros {

    List<Livro> livros = new ArrayList<>();

    public List<Livro> getLivros() {
        return livros;
    }

    public CoordenadorLivros() {

        livros.add(new Livro("Fundação", "Isaac Asimov", "9870000000001"));
        livros.add(new Livro("Fundação e Império", "Isaac Asimov", "9870000000002"));
        livros.add(new Livro("Eu, Robô", "Isaac Asimov", "9870000000003"));
        livros.add(new Livro("O Fim da Eternidade", "Isaac Asimov", "9870000000004"));
        livros.add(new Livro("O Homem Bicentenário", "Isaac Asimov", "9870000000005"));

        livros.add(new Livro("Maze Runner: Correr ou Morrer", "James Dashner", "9870000000006"));
        livros.add(new Livro("Maze Runner: Prova de Fogo", "James Dashner", "9870000000007"));
        livros.add(new Livro("Divergente", "Veronica Roth", "9870000000008"));
        livros.add(new Livro("Insurgente", "Veronica Roth", "9870000000009"));
        livros.add(new Livro("Convergente", "Veronica Roth", "9870000000010"));

        livros.add(new Livro("Jogos Vorazes", "Suzanne Collins", "9870000000011"));
        livros.add(new Livro("Em Chamas", "Suzanne Collins", "9870000000012"));
        livros.add(new Livro("A Esperança", "Suzanne Collins", "9870000000013"));
        livros.add(new Livro("A Quinta Onda", "Rick Yancey", "9870000000014"));
        livros.add(new Livro("O Guia do Mochileiro das Galáxias", "Douglas Adams", "9870000000015"));

        livros.add(new Livro("Duna", "Frank Herbert", "9870000000016"));
        livros.add(new Livro("O Conto da Aia", "Margaret Atwood", "9870000000017"));
        livros.add(new Livro("Admirável Mundo Novo", "Aldous Huxley", "9870000000018"));
        livros.add(new Livro("Fahrenheit 451", "Ray Bradbury", "9870000000019"));
        livros.add(new Livro("O Senhor das Moscas", "William Golding", "9870000000020"));

        livros.add(new Livro("O avesso da pele", "Jeferson Tenório", "9870000000021"));
        livros.add(new Livro("Eles eram muitos cavalos", "Luiz Ruffato", "9870000000022"));
        livros.add(new Livro("Um defeito de cor", "Ana Maria Gonçalves", "9870000000023"));
        livros.add(new Livro("Ponciá Vicêncio", "Conceição Evaristo", "9870000000024"));
        livros.add(new Livro("A paixão segundo G.H.", "Clarice Lispector", "9870000000025"));

        livros.add(new Livro("O povo brasileiro", "Darcy Ribeiro", "9870000000026"));
        livros.add(new Livro("Pedagogia do oprimido", "Paulo Freire", "9870000000027"));
        livros.add(new Livro("Raízes do Brasil", "Sérgio Buarque de Holanda", "9870000000028"));
        livros.add(new Livro("A queda do céu", "Davi Kopenawa e Bruce Albert", "9870000000029"));
        livros.add(new Livro("Jorge Amado: uma biografia", "Joselia Aguiar", "9870000000030"));

        livros.add(new Livro("ABC dos abraços", "Sérgio Canparelli", "9870000000031"));
        livros.add(new Livro("Acerto de contas", "Thiago de Mello", "9870000000032"));
        livros.add(new Livro("Acordei em Woodstock", "Ignácio de Loyola Brandão", "9870000000033"));
        livros.add(new Livro("Açúcar: uma sociologia do doce", "Gilberto Freyre", "9870000000034"));
        livros.add(new Livro("O aeronauta", "Cecília Meireles", "9870000000035"));

        livros.add(new Livro("Crônicas para jovens", "Affonso Romano de Sant'Anna", "9870000000036"));
        livros.add(new Livro("Dom Casmurro", "Machado de Assis", "9870000000037"));
        livros.add(new Livro("A Hora da Estrela", "Clarice Lispector", "9870000000038"));
        livros.add(new Livro("1984", "George Orwell", "9870000000039"));
        livros.add(new Livro("A Revolução dos Bichos", "George Orwell", "9870000000040"));

        livros.add(new Livro("Harry Potter e a Pedra Filosofal", "J. K. Rowling", "9870000000041"));
        livros.add(new Livro("O Hobbit", "J. R. R. Tolkien", "9870000000042"));
        livros.add(new Livro("A Biblioteca da Meia-Noite", "Matt Haig", "9870000000043"));
        livros.add(new Livro("O Circo da Noite", "Erin Morgenstern", "9870000000044"));
        livros.add(new Livro("Misery", "Stephen King", "9870000000045"));

        livros.add(new Livro("Um Homem Chamado Ove", "Fredrik Backman", "9870000000046"));
        livros.add(new Livro("O Nome do Vento", "Patrick Rothfuss", "9870000000047"));
        livros.add(new Livro("A Bússola de Ouro", "Philip Pullman", "9870000000048"));
        livros.add(new Livro("Coraline", "Neil Gaiman", "9870000000049"));
        livros.add(new Livro("O Oceano no Fim do Caminho", "Neil Gaiman", "9870000000050"));

        livros.add(new Livro("A Guerra dos Mundos", "H. G. Wells", "9870000000051"));
        livros.add(new Livro("Neuromancer", "William Gibson", "9870000000052"));
        livros.add(new Livro("A Culpa é das Estrelas", "John Green", "9870000000053"));
        livros.add(new Livro("Extraordinário", "R. J. Palacio", "9870000000054"));
        livros.add(new Livro("A Menina que Roubava Livros", "Markus Zusak", "9870000000055"));

        livros.add(new Livro("O Código Da Vinci", "Dan Brown", "9870000000056"));
        livros.add(new Livro("Anjos e Demônios", "Dan Brown", "9870000000057"));
        livros.add(new Livro("O Iluminado", "Stephen King", "9870000000058"));
        livros.add(new Livro("A Vida Invisível de Addie LaRue", "V. E. Schwab", "9870000000059"));
        livros.add(new Livro("A Rainha Vermelha", "Victoria Aveyard", "9870000000060"));
    }

}
