import java.util.List;

public class Instrutor extends Pessoa {

    private List<Aluno> alunosAtribuidos;
    private String especializacao;
    private Double salario;

    public Instrutor() {

    }

    public Instrutor(List<Aluno> alunosAtribuidos, String especializacao, Double salario) {
        this.alunosAtribuidos = alunosAtribuidos;
        this.especializacao = especializacao;
        this.salario = salario;
    }

    public Instrutor(String nome, String cpf, Integer idade, String genero,
            List<Aluno> alunosAtribuidos, String especializacao, Double salario) {
        super(nome, cpf, idade, genero);
        this.alunosAtribuidos = alunosAtribuidos;
        this.especializacao = especializacao;
        this.salario = salario;
    }

    public List<Aluno> getAlunosAtribuidos() {
        return alunosAtribuidos;
    }

    public void setAlunosAtribuidos(List<Aluno> alunosAtribuidos) {
        this.alunosAtribuidos = alunosAtribuidos;
    }

    public String getEspecializacao() {
        return especializacao;
    }

    public void setEspecializacao(String especializacao) {
        this.especializacao = especializacao;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("===== INSTRUTOR: ").append(this.getNome()).append(" =====")
                .append(super.toString())
                .append("\nEspecializacao: ").append(this.especializacao)
                .append("\nSalario: ").append(this.salario)
                .append("\nLISTA DE ALUNOS ATRIBUIDOS:\n");

        if (this.alunosAtribuidos == null || this.alunosAtribuidos.isEmpty()) {
            sb.append("Nenhum aluno atribuído.");
        } else {
            for (Aluno a : this.alunosAtribuidos) {
                sb.append(a.getNome()).append(" (").append(a.getCpf()).append(")\n");
            }
        }

        return sb.toString();
    }

}
