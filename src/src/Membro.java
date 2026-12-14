public class Membro {
    private String nome;
    private String matricula;
    private String tipo;

    public Membro(String nome, String matricula, String tipo){
        this.nome = nome;
        this.matricula = matricula;
        this.tipo = tipo;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getTipo() {
        return tipo;
    }
}
