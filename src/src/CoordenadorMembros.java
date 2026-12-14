import java.util.ArrayList;
import java.util.List;

public class CoordenadorMembros {

    private List<Membro> membros = new ArrayList<>();

    public CoordenadorMembros() {

        // Alunos
        membros.add(new Membro("Ana Souza", "ALU2026001", "Aluno"));
        membros.add(new Membro("Lucas Oliveira", "ALU2026002", "Aluno"));
        membros.add(new Membro("Mariana Costa", "ALU2026003", "Aluno"));

        // Professores
        membros.add(new Membro("Roberto Almeida", "PRO2026001", "Professor"));
        membros.add(new Membro("Patricia Santos", "PRO2026002", "Professor"));
        membros.add(new Membro("Eduardo Ferreira", "PRO2026003", "Professor"));

        // Funcionários
        membros.add(new Membro("Camila Ribeiro", "FUN2026001", "Funcionario"));
        membros.add(new Membro("Felipe Martins", "FUN2026002", "Funcionario"));
        membros.add(new Membro("Juliana Lima", "FUN2026003", "Funcionario"));
    }

    public List<Membro> getMembros() {
        return membros;
    }
}