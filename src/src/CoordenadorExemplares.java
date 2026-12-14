import java.util.ArrayList;
import java.util.List;

public class CoordenadorExemplares {

     List<Livro> livros;

     List<Exemplar> exemplares = new ArrayList<>();

    public List<Exemplar> getExemplares() {

        return exemplares;
    }

    public CoordenadorExemplares(List<Livro> livros) {
        this.livros = livros;



        // Livro 1 - Fundação (4 exemplares)
        exemplares.add(new Exemplar("PAT000001", "Muito bom", livros.get(0)));
        exemplares.add(new Exemplar("PAT000002", "Bom", livros.get(0)));
        exemplares.add(new Exemplar("PAT000003", "Perfeito", livros.get(0)));
        exemplares.add(new Exemplar("PAT000004", "Bom", livros.get(0)));

        // Livro 2 - Fundação e Império (3 exemplares)
        exemplares.add(new Exemplar("PAT000005", "Perfeito", livros.get(1)));
        exemplares.add(new Exemplar("PAT000006", "Bom", livros.get(1)));
        exemplares.add(new Exemplar("PAT000007", "Muito bom", livros.get(1)));

        // Livro 3 - Eu, Robô (4 exemplares)
        exemplares.add(new Exemplar("PAT000008", "Muito bom", livros.get(2)));
        exemplares.add(new Exemplar("PAT000009", "Bom", livros.get(2)));
        exemplares.add(new Exemplar("PAT000010", "Perfeito", livros.get(2)));
        exemplares.add(new Exemplar("PAT000011", "Bom", livros.get(2)));

        // Livro 4 - O Fim da Eternidade (2 exemplares)
        exemplares.add(new Exemplar("PAT000012", "Muito bom", livros.get(3)));
        exemplares.add(new Exemplar("PAT000013", "Perfeito", livros.get(3)));

        // Livro 5 - O Homem Bicentenário (3 exemplares)
        exemplares.add(new Exemplar("PAT000014", "Bom", livros.get(4)));
        exemplares.add(new Exemplar("PAT000015", "Muito bom", livros.get(4)));
        exemplares.add(new Exemplar("PAT000016", "Perfeito", livros.get(4)));

        // Livro 6 - Maze Runner: Correr ou Morrer (4 exemplares)
        exemplares.add(new Exemplar("PAT000017", "Bom", livros.get(5)));
        exemplares.add(new Exemplar("PAT000018", "Muito bom", livros.get(5)));
        exemplares.add(new Exemplar("PAT000019", "Bom", livros.get(5)));
        exemplares.add(new Exemplar("PAT000020", "Perfeito", livros.get(5)));

        // Livro 7 - Maze Runner: Prova de Fogo (3 exemplares)
        exemplares.add(new Exemplar("PAT000021", "Muito bom", livros.get(6)));
        exemplares.add(new Exemplar("PAT000022", "Bom", livros.get(6)));
        exemplares.add(new Exemplar("PAT000023", "Bom", livros.get(6)));

        // Livro 8 - Divergente (5 exemplares)
        exemplares.add(new Exemplar("PAT000024", "Ruim", livros.get(7)));
        exemplares.add(new Exemplar("PAT000025", "Bom", livros.get(7)));
        exemplares.add(new Exemplar("PAT000026", "Ruim", livros.get(7)));
        exemplares.add(new Exemplar("PAT000027", "Bom", livros.get(7)));
        exemplares.add(new Exemplar("PAT000028", "Muito bom", livros.get(7)));

        // Livro 9 - Insurgente (2 exemplares)
        exemplares.add(new Exemplar("PAT000029", "Bom", livros.get(8)));
        exemplares.add(new Exemplar("PAT000030", "Muito bom", livros.get(8)));

        // Livro 10 - Convergente (3 exemplares)
        exemplares.add(new Exemplar("PAT000031", "Perfeito", livros.get(9)));
        exemplares.add(new Exemplar("PAT000032", "Bom", livros.get(9)));
        exemplares.add(new Exemplar("PAT000033", "Muito bom", livros.get(9)));

        // Livro 11 - Jogos Vorazes (5 exemplares)
        exemplares.add(new Exemplar("PAT000034", "Ruim", livros.get(10)));
        exemplares.add(new Exemplar("PAT000035", "Bom", livros.get(10)));
        exemplares.add(new Exemplar("PAT000036", "Ruim", livros.get(10)));
        exemplares.add(new Exemplar("PAT000037", "Bom", livros.get(10)));
        exemplares.add(new Exemplar("PAT000038", "Muito bom", livros.get(10)));

        // Livro 12 - Em Chamas (4 exemplares)
        exemplares.add(new Exemplar("PAT000039", "Bom", livros.get(11)));
        exemplares.add(new Exemplar("PAT000040", "Muito bom", livros.get(11)));
        exemplares.add(new Exemplar("PAT000041", "Bom", livros.get(11)));
        exemplares.add(new Exemplar("PAT000042", "Perfeito", livros.get(11)));

        // Livro 13 - A Esperança (3 exemplares)
        exemplares.add(new Exemplar("PAT000043", "Bom", livros.get(12)));
        exemplares.add(new Exemplar("PAT000044", "Muito bom", livros.get(12)));
        exemplares.add(new Exemplar("PAT000045", "Perfeito", livros.get(12)));

        // Livro 14 - A Quinta Onda (2 exemplares)
        exemplares.add(new Exemplar("PAT000046", "Muito bom", livros.get(13)));
        exemplares.add(new Exemplar("PAT000047", "Perfeito", livros.get(13)));

        // Livro 15 - O Guia do Mochileiro das Galáxias (5 exemplares)
        exemplares.add(new Exemplar("PAT000048", "Ruim", livros.get(14)));
        exemplares.add(new Exemplar("PAT000049", "Bom", livros.get(14)));
        exemplares.add(new Exemplar("PAT000050", "Ruim", livros.get(14)));
        exemplares.add(new Exemplar("PAT000051", "Bom", livros.get(14)));
        exemplares.add(new Exemplar("PAT000052", "Muito bom", livros.get(14)));

        // Livro 16 - Duna (5 exemplares)
        exemplares.add(new Exemplar("PAT000053", "Ruim", livros.get(15)));
        exemplares.add(new Exemplar("PAT000054", "Bom", livros.get(15)));
        exemplares.add(new Exemplar("PAT000055", "Ruim", livros.get(15)));
        exemplares.add(new Exemplar("PAT000056", "Bom", livros.get(15)));
        exemplares.add(new Exemplar("PAT000057", "Muito bom", livros.get(15)));

        // Livro 17 - O Conto da Aia (4 exemplares)
        exemplares.add(new Exemplar("PAT000058", "Muito bom", livros.get(16)));
        exemplares.add(new Exemplar("PAT000059", "Bom", livros.get(16)));
        exemplares.add(new Exemplar("PAT000060", "Perfeito", livros.get(16)));
        exemplares.add(new Exemplar("PAT000061", "Bom", livros.get(16)));

        // Livro 18 - Admirável Mundo Novo (4 exemplares)
        exemplares.add(new Exemplar("PAT000062", "Muito bom", livros.get(17)));
        exemplares.add(new Exemplar("PAT000063", "Bom", livros.get(17)));
        exemplares.add(new Exemplar("PAT000064", "Perfeito", livros.get(17)));
        exemplares.add(new Exemplar("PAT000065", "Bom", livros.get(17)));

        // Livro 19 - Fahrenheit 451 (4 exemplares)
        exemplares.add(new Exemplar("PAT000066", "Muito bom", livros.get(18)));
        exemplares.add(new Exemplar("PAT000067", "Bom", livros.get(18)));
        exemplares.add(new Exemplar("PAT000068", "Perfeito", livros.get(18)));
        exemplares.add(new Exemplar("PAT000069", "Bom", livros.get(18)));

        // Livro 20 - O Senhor das Moscas (3 exemplares)
        exemplares.add(new Exemplar("PAT000070", "Muito bom", livros.get(19)));
        exemplares.add(new Exemplar("PAT000071", "Bom", livros.get(19)));
        exemplares.add(new Exemplar("PAT000072", "Perfeito", livros.get(19)));

        // Livro 21 - O avesso da pele (2 exemplares)
        exemplares.add(new Exemplar("PAT000073", "Muito bom", livros.get(20)));
        exemplares.add(new Exemplar("PAT000074", "Perfeito", livros.get(20)));

        // Livro 22 - Eles eram muitos cavalos (3 exemplares)
        exemplares.add(new Exemplar("PAT000075", "Perfeito", livros.get(21)));
        exemplares.add(new Exemplar("PAT000076", "Bom", livros.get(21)));
        exemplares.add(new Exemplar("PAT000077", "Muito bom", livros.get(21)));

        // Livro 23 - Um defeito de cor (3 exemplares)
        exemplares.add(new Exemplar("PAT000078", "Muito bom", livros.get(22)));
        exemplares.add(new Exemplar("PAT000079", "Bom", livros.get(22)));
        exemplares.add(new Exemplar("PAT000080", "Bom", livros.get(22)));

        // Livro 24 - Ponciá Vicêncio (3 exemplares)
        exemplares.add(new Exemplar("PAT000081", "Muito bom", livros.get(23)));
        exemplares.add(new Exemplar("PAT000082", "Bom", livros.get(23)));
        exemplares.add(new Exemplar("PAT000083", "Perfeito", livros.get(23)));

        // Livro 25 - A paixão segundo G.H. (2 exemplares)
        exemplares.add(new Exemplar("PAT000084", "Bom", livros.get(24)));
        exemplares.add(new Exemplar("PAT000085", "Muito bom", livros.get(24)));

        // Livro 26 - O povo brasileiro (4 exemplares)
        exemplares.add(new Exemplar("PAT000086", "Muito bom", livros.get(25)));
        exemplares.add(new Exemplar("PAT000087", "Bom", livros.get(25)));
        exemplares.add(new Exemplar("PAT000088", "Perfeito", livros.get(25)));
        exemplares.add(new Exemplar("PAT000089", "Bom", livros.get(25)));

        // Livro 27 - Pedagogia do oprimido (4 exemplares)
        exemplares.add(new Exemplar("PAT000090", "Muito bom", livros.get(26)));
        exemplares.add(new Exemplar("PAT000091", "Bom", livros.get(26)));
        exemplares.add(new Exemplar("PAT000092", "Perfeito", livros.get(26)));
        exemplares.add(new Exemplar("PAT000093", "Bom", livros.get(26)));

        // Livro 28 - Raízes do Brasil (3 exemplares)
        exemplares.add(new Exemplar("PAT000094", "Muito bom", livros.get(27)));
        exemplares.add(new Exemplar("PAT000095", "Bom", livros.get(27)));
        exemplares.add(new Exemplar("PAT000096", "Perfeito", livros.get(27)));

        // Livro 29 - A queda do céu (3 exemplares)
        exemplares.add(new Exemplar("PAT000097", "Bom", livros.get(28)));
        exemplares.add(new Exemplar("PAT000098", "Muito bom", livros.get(28)));
        exemplares.add(new Exemplar("PAT000099", "Perfeito", livros.get(28)));

        // Livro 30 - Jorge Amado: uma biografia (2 exemplares)
        exemplares.add(new Exemplar("PAT000100", "Muito bom", livros.get(29)));
        exemplares.add(new Exemplar("PAT000101", "Perfeito", livros.get(29)));

        // Livro 31 - ABC dos abraços (1 exemplar)
        exemplares.add(new Exemplar("PAT000102", "Muito bom", livros.get(30)));

        // Livro 32 - Acerto de contas (3 exemplares)
        exemplares.add(new Exemplar("PAT000103", "Muito bom", livros.get(31)));
        exemplares.add(new Exemplar("PAT000104", "Bom", livros.get(31)));
        exemplares.add(new Exemplar("PAT000105", "Perfeito", livros.get(31)));

        // Livro 33 - Acordei em Woodstock (3 exemplares)
        exemplares.add(new Exemplar("PAT000106", "Bom", livros.get(32)));
        exemplares.add(new Exemplar("PAT000107", "Muito bom", livros.get(32)));
        exemplares.add(new Exemplar("PAT000108", "Perfeito", livros.get(32)));

        // Livro 34 - Açúcar: uma sociologia do doce (3 exemplares)
        exemplares.add(new Exemplar("PAT000109", "Perfeito", livros.get(33)));
        exemplares.add(new Exemplar("PAT000110", "Bom", livros.get(33)));
        exemplares.add(new Exemplar("PAT000111", "Muito bom", livros.get(33)));

        // Livro 35 - O aeronauta (1 exemplar)
        exemplares.add(new Exemplar("PAT000112", "Perfeito", livros.get(34)));

        // Livro 36 - Crônicas para jovens (3 exemplares)
        exemplares.add(new Exemplar("PAT000113", "Muito bom", livros.get(35)));
        exemplares.add(new Exemplar("PAT000114", "Bom", livros.get(35)));
        exemplares.add(new Exemplar("PAT000115", "Perfeito", livros.get(35)));

        // Livro 37 - Dom Casmurro (5 exemplares)
        exemplares.add(new Exemplar("PAT000116", "Ruim", livros.get(36)));
        exemplares.add(new Exemplar("PAT000117", "Bom", livros.get(36)));
        exemplares.add(new Exemplar("PAT000118", "Ruim", livros.get(36)));
        exemplares.add(new Exemplar("PAT000119", "Bom", livros.get(36)));
        exemplares.add(new Exemplar("PAT000120", "Muito bom", livros.get(36)));

        // Livro 38 - A Hora da Estrela (3 exemplares)
        exemplares.add(new Exemplar("PAT000121", "Perfeito", livros.get(37)));
        exemplares.add(new Exemplar("PAT000122", "Bom", livros.get(37)));
        exemplares.add(new Exemplar("PAT000123", "Muito bom", livros.get(37)));

        // Livro 39 - 1984 (4 exemplares)
        exemplares.add(new Exemplar("PAT000124", "Bom", livros.get(38)));
        exemplares.add(new Exemplar("PAT000125", "Muito bom", livros.get(38)));
        exemplares.add(new Exemplar("PAT000126", "Bom", livros.get(38)));
        exemplares.add(new Exemplar("PAT000127", "Perfeito", livros.get(38)));

        // Livro 40 - A Revolução dos Bichos (3 exemplares)
        exemplares.add(new Exemplar("PAT000128", "Muito bom", livros.get(39)));
        exemplares.add(new Exemplar("PAT000129", "Bom", livros.get(39)));
        exemplares.add(new Exemplar("PAT000130", "Perfeito", livros.get(39)));

        // Livro 41 - Harry Potter e a Pedra Filosofal (5 exemplares)
        exemplares.add(new Exemplar("PAT000131", "Ruim", livros.get(40)));
        exemplares.add(new Exemplar("PAT000132", "Bom", livros.get(40)));
        exemplares.add(new Exemplar("PAT000133", "Ruim", livros.get(40)));
        exemplares.add(new Exemplar("PAT000134", "Bom", livros.get(40)));
        exemplares.add(new Exemplar("PAT000135", "Muito bom", livros.get(40)));

        // Livro 42 - O Hobbit (5 exemplares)
        exemplares.add(new Exemplar("PAT000136", "Ruim", livros.get(41)));
        exemplares.add(new Exemplar("PAT000137", "Bom", livros.get(41)));
        exemplares.add(new Exemplar("PAT000138", "Ruim", livros.get(41)));
        exemplares.add(new Exemplar("PAT000139", "Bom", livros.get(41)));
        exemplares.add(new Exemplar("PAT000140", "Muito bom", livros.get(41)));

        // Livro 43 - A Biblioteca da Meia-Noite (3 exemplares)
        exemplares.add(new Exemplar("PAT000141", "Muito bom", livros.get(42)));
        exemplares.add(new Exemplar("PAT000142", "Bom", livros.get(42)));
        exemplares.add(new Exemplar("PAT000143", "Bom", livros.get(42)));

        // Livro 44 - O Circo da Noite (3 exemplares)
        exemplares.add(new Exemplar("PAT000144", "Muito bom", livros.get(43)));
        exemplares.add(new Exemplar("PAT000145", "Bom", livros.get(43)));
        exemplares.add(new Exemplar("PAT000146", "Perfeito", livros.get(43)));

        // Livro 45 - Misery (3 exemplares)
        exemplares.add(new Exemplar("PAT000147", "Bom", livros.get(44)));
        exemplares.add(new Exemplar("PAT000148", "Muito bom", livros.get(44)));
        exemplares.add(new Exemplar("PAT000149", "Perfeito", livros.get(44)));

        // Livro 46 - Um Homem Chamado Ove (3 exemplares)
        exemplares.add(new Exemplar("PAT000150", "Perfeito", livros.get(45)));
        exemplares.add(new Exemplar("PAT000151", "Bom", livros.get(45)));
        exemplares.add(new Exemplar("PAT000152", "Muito bom", livros.get(45)));

        // Livro 47 - O Nome do Vento (4 exemplares)
        exemplares.add(new Exemplar("PAT000153", "Bom", livros.get(46)));
        exemplares.add(new Exemplar("PAT000154", "Muito bom", livros.get(46)));
        exemplares.add(new Exemplar("PAT000155", "Bom", livros.get(46)));
        exemplares.add(new Exemplar("PAT000156", "Perfeito", livros.get(46)));

        // Livro 48 - A Bússola de Ouro (3 exemplares)
        exemplares.add(new Exemplar("PAT000157", "Muito bom", livros.get(47)));
        exemplares.add(new Exemplar("PAT000158", "Bom", livros.get(47)));
        exemplares.add(new Exemplar("PAT000159", "Perfeito", livros.get(47)));

        // Livro 49 - Coraline (3 exemplares)
        exemplares.add(new Exemplar("PAT000160", "Bom", livros.get(48)));
        exemplares.add(new Exemplar("PAT000161", "Muito bom", livros.get(48)));
        exemplares.add(new Exemplar("PAT000162", "Perfeito", livros.get(48)));

        // Livro 50 - O Oceano no Fim do Caminho (2 exemplares)
        exemplares.add(new Exemplar("PAT000163", "Muito bom", livros.get(49)));
        exemplares.add(new Exemplar("PAT000164", "Perfeito", livros.get(49)));

        // Livro 51 - A Guerra dos Mundos (3 exemplares)
        exemplares.add(new Exemplar("PAT000165", "Muito bom", livros.get(50)));
        exemplares.add(new Exemplar("PAT000166", "Bom", livros.get(50)));
        exemplares.add(new Exemplar("PAT000167", "Bom", livros.get(50)));

        // Livro 52 - Neuromancer (3 exemplares)
        exemplares.add(new Exemplar("PAT000168", "Muito bom", livros.get(51)));
        exemplares.add(new Exemplar("PAT000169", "Bom", livros.get(51)));
        exemplares.add(new Exemplar("PAT000170", "Perfeito", livros.get(51)));

        // Livro 53 - A Culpa é das Estrelas (5 exemplares)
        exemplares.add(new Exemplar("PAT000171", "Ruim", livros.get(52)));
        exemplares.add(new Exemplar("PAT000172", "Bom", livros.get(52)));
        exemplares.add(new Exemplar("PAT000173", "Ruim", livros.get(52)));
        exemplares.add(new Exemplar("PAT000174", "Bom", livros.get(52)));
        exemplares.add(new Exemplar("PAT000175", "Muito bom", livros.get(52)));

        // Livro 54 - Extraordinário (3 exemplares)
        exemplares.add(new Exemplar("PAT000176", "Perfeito", livros.get(53)));
        exemplares.add(new Exemplar("PAT000177", "Bom", livros.get(53)));
        exemplares.add(new Exemplar("PAT000178", "Muito bom", livros.get(53)));

        // Livro 55 - A Menina que Roubava Livros (3 exemplares)
        exemplares.add(new Exemplar("PAT000179", "Muito bom", livros.get(54)));
        exemplares.add(new Exemplar("PAT000180", "Bom", livros.get(54)));
        exemplares.add(new Exemplar("PAT000181", "Bom", livros.get(54)));

        // Livro 56 - O Código Da Vinci (5 exemplares)
        exemplares.add(new Exemplar("PAT000182", "Ruim", livros.get(55)));
        exemplares.add(new Exemplar("PAT000183", "Bom", livros.get(55)));
        exemplares.add(new Exemplar("PAT000184", "Ruim", livros.get(55)));
        exemplares.add(new Exemplar("PAT000185", "Bom", livros.get(55)));
        exemplares.add(new Exemplar("PAT000186", "Muito bom", livros.get(55)));

        // Livro 57 - Anjos e Demônios (3 exemplares)
        exemplares.add(new Exemplar("PAT000187", "Bom", livros.get(56)));
        exemplares.add(new Exemplar("PAT000188", "Muito bom", livros.get(56)));
        exemplares.add(new Exemplar("PAT000189", "Perfeito", livros.get(56)));

        // Livro 58 - O Iluminado (5 exemplares)
        exemplares.add(new Exemplar("PAT000190", "Ruim", livros.get(57)));
        exemplares.add(new Exemplar("PAT000191", "Bom", livros.get(57)));
        exemplares.add(new Exemplar("PAT000192", "Ruim", livros.get(57)));
        exemplares.add(new Exemplar("PAT000193", "Bom", livros.get(57)));
        exemplares.add(new Exemplar("PAT000194", "Muito bom", livros.get(57)));

        // Livro 59 - A Vida Invisível de Addie LaRue (3 exemplares)
        exemplares.add(new Exemplar("PAT000195", "Muito bom", livros.get(58)));
        exemplares.add(new Exemplar("PAT000196", "Bom", livros.get(58)));
        exemplares.add(new Exemplar("PAT000197", "Bom", livros.get(58)));

        // Livro 60 - A Rainha Vermelha (3 exemplares)
        exemplares.add(new Exemplar("PAT000198", "Muito bom", livros.get(59)));
        exemplares.add(new Exemplar("PAT000199", "Bom", livros.get(59)));
        exemplares.add(new Exemplar("PAT000200", "Perfeito", livros.get(59)));


    }


}
