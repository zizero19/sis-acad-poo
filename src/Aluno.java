public class Aluno extends Pessoa {

    private int idAluno;
    private String tipoPlanoAtivo;
    private Double peso;
    private Integer altura;
    private boolean isDevendo = false;
    private boolean isAtivo = true;
    private Instrutor instrutorAtribuido;
    private String treino;

    public Aluno() {

    }

    public Aluno(String nome, String cpf, Integer idade, String genero, int idAluno, String tipoPlanoAtivo,
            Double peso, Integer altura, Instrutor instrutorAtribuido, String treino) {
        super(nome, cpf, idade, genero);
        this.idAluno = idAluno;
        this.tipoPlanoAtivo = tipoPlanoAtivo;
        this.peso = peso;
        this.altura = altura;
        this.instrutorAtribuido = instrutorAtribuido;
        this.treino = treino;
    }

    public Aluno(int idAluno, String tipoPlanoAtivo, Double peso, Integer altura, Instrutor instrutorAtribuido,
            String treino) {
        this.idAluno = idAluno;
        this.tipoPlanoAtivo = tipoPlanoAtivo;
        this.peso = peso;
        this.altura = altura;
        this.instrutorAtribuido = instrutorAtribuido;
        this.treino = treino;
    }

    public int getIdAluno() {
        return idAluno;
    }

    public void setIdAluno(int idAluno) {
        this.idAluno = idAluno;
    }

    public String getTipoPlanoAtivo() {
        return tipoPlanoAtivo;
    }

    public void setTipoPlanoAtivo(String tipoPlanoAtivo) {
        this.tipoPlanoAtivo = tipoPlanoAtivo;
    }

    public Double getPeso() {
        return peso;
    }

    public void setPeso(Double peso) {
        this.peso = peso;
    }

    public Integer getAltura() {
        return altura;
    }

    public void setAltura(Integer altura) {
        this.altura = altura;
    }

    public boolean isDevendo() {
        return isDevendo;
    }

    public void setDevendo(boolean isDevendo) {
        this.isDevendo = isDevendo;
    }

    public boolean isAtivo() {
        return isAtivo;
    }

    public void setAtivo(boolean isAtivo) {
        this.isAtivo = isAtivo;
    }

    public Instrutor getInstrutorAtribuido() {
        return instrutorAtribuido;
    }

    public void setInstrutorAtribuido(Instrutor instrutorAtribuido) {
        this.instrutorAtribuido = instrutorAtribuido;
    }

    public String getTreino() {
        return treino;
    }

    public void setTreino(String treino) {
        this.treino = treino;
    }

    public Double calcularEMostrarIMC() {
        return this.peso / Math.pow(this.altura / 100.0, 2);
    }

    public Double calcularEMostrarGastoCalorico() {
        if (this.getGenero().equals("Masculino")) {
            return 66.47 + (13.75 * this.peso) + (5 * this.altura) - (6.76 * this.getIdade());
        } else {
            return 655.1 + (9.56 * this.peso) + (1.85 * this.altura) - (4.68 * this.getIdade());
        }
    }

    public void mostrarTreino() {
        System.out.println("Treino do Aluno " + this.getNome() + ": " + this.treino);
    }

    @Override
    public String toString() {
        return "===== FIXA DO ALUNO: " + this.getNome() + " =====" +
                super.toString() +
                "\nTipo de Plano: " + this.tipoPlanoAtivo +
                "\nPeso: " + this.peso +
                "\nAltura: " + this.altura +
                "\nPossui fatura aberta?: " + (this.isDevendo ? "Sim" : "Não") +
                "\nEstá Ativo?: " + (this.isAtivo ? "Sim" : "Não") +
                "\nNome do Instrutor Responsável: " + this.getInstrutorAtribuido().getNome();
    }

}
