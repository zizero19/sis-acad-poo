import java.time.LocalDate;
import java.time.Period;

public class Pessoa {

    private String nome;
    private String cpf;
    private Integer idade;
    private String genero;

    public Pessoa() {

    }

    public Pessoa(String nome, String cpf, Integer idade, String genero) {
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.genero = genero;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(LocalDate dataNascimento) {
        LocalDate dataAtual = LocalDate.now();
        this.idade = Period.between(dataNascimento, dataAtual).getYears();
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(boolean opcao) {
        if (opcao) {
            this.genero = "Masculino";
        } else {
            this.genero = "Femenino";
        }

    }

    public boolean verificarCpfCadastrado(String cpfDigitado) {
        if (cpfDigitado.equals(this.getCpf())) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return "\nNome: " + nome +
                "\nCpf: " + cpf +
                "\nIdade: " + idade +
                "\nGênero: " + genero;
    }

}
