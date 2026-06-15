import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static Scanner scan = new Scanner(System.in);
    public static List<Aluno> alunosCadastrados = new ArrayList<>();
    public static List<Instrutor> instrutoresCadastrados = new ArrayList<>();
    public static Aluno alunoLogado;
    public static Instrutor instrutorLogado;

    public static void main(String[] args) throws Exception {
        Instrutor instrutorAdm = new Instrutor("Administrador", "111.222.333-44", 99, "Masculino", null,
                "Administração", 0.0);
        instrutoresCadastrados.add(instrutorAdm);
        int opcao;

        System.out.println("Bem Vindo ao Acad Sis.");

        do {
            System.out.println("\nQual tipo de login?" +
                    "\n1 - Aluno" +
                    "\n2 - Instrutor" +
                    "\n3 - Administrador" +
                    "\n4 - Sair");
            opcao = scan.nextInt();
            scan.nextLine();

            switch (opcao) {
                case 1:
                    if (alunosCadastrados.isEmpty()) {
                        System.out.println(
                                "Nenhum aluno cadastrado, faça o cadastro pelo seu instrutor para acessar o menu de aluno...");
                    } else if (loginAluno()) {
                        mostrarMenuAluno();
                    }
                    break;

                case 2:
                    if (instrutoresCadastrados.isEmpty()) {
                        System.out.println(
                                "Nenhum instrutor cadastrado, faça o cadastro pelo administrador para acessar o menu de instrutor...");
                    } else if (loginInstrutor()) {
                        mostrarMenuInstrutor();
                    }
                    break;

                case 3:
                    if (instrutoresCadastrados.isEmpty()) {
                        System.out.println(
                                "Credencial de administrador incorreta, insira o CPF exclusivo de administrador...");
                    } else if (loginAdministrador()) {
                        mostrarMenuAdministrador();
                    }
                    break;

                case 4:
                    System.out.println("Volte sempre!!");
                    break;

                default:
                    System.out.println("Opção Inválida, digite uma das opções acima...");
            }
        } while (opcao <= 3);

        scan.close();
    }

    public static void mostrarMenuAluno() {
        int opcaoAluno;

        System.out.println("Bem Vindo ao Menu de Aluno " + alunoLogado.getNome() + "!");
        do {
            System.out.println("Oque deseja fazer?" +
                    "\n1 - Mostrar Calculo IMC" +
                    "\n2 - Mostrar Calculo Gasto Calorico" +
                    "\n3 - Mostrar Treino" +
                    "\n4 - Pagar Fatura" +
                    "\n5 - Exibir seus Dados" +
                    "\n6 - Sair");
            opcaoAluno = scan.nextInt();
            scan.nextLine();

            switch (opcaoAluno) {
                case 1:
                    System.out.println(
                            "O calculo de Indice de Massa Corporal (IMC) é: peso / (altura * altura) \nE serve para avaliar se o peso do aluno está adequado para a sua altura, indicando se ele está abaixo do peso, com peso normal, acima do peso ou obeso.");
                    System.out.println(
                            "IMC do Aluno " + alunoLogado.getNome() + ": "
                                    + String.format("%.2f", alunoLogado.calcularEMostrarIMC()));
                    break;

                case 2:
                    System.out.println(
                            "O calculo de Gasto Calórico é: \nPara Homens: 66.47 + (13.75 * peso) + (5 * altura) - (6.76 * idade) \nPara Mulheres: 655.1 + (9.56 * peso) + (1.85 * altura) - (4.68 * idade) \nE serve para avaliar o gasto energético do aluno em diferentes situações.");
                    System.out.println(
                            "Gasto Calórico do Aluno " + alunoLogado.getNome() + ": "
                                    + String.format("%.2f", alunoLogado.calcularEMostrarGastoCalorico()));
                    break;

                case 3:
                    alunoLogado.mostrarTreino();
                    break;

                case 4:
                    if (alunoLogado.isDevendo()) {
                        alunoLogado.setDevendo(false);
                        System.out.println("Fatura paga com Sucesso!!");
                    } else {
                        System.out.println("Nenhuma fatura em aberto para o Aluno " + alunoLogado.getNome() + "...");
                    }
                    break;

                case 5:
                    System.out.println(alunoLogado.toString());
                    break;

                case 6:
                    alunoLogado = null;
                    System.out.println("Saindo do menu de Aluno...");
                    break;

                default:
                    System.out.println("Opção Inválida, digite uma das opções acima...");
                    break;
            }

        } while (opcaoAluno != 6);
    }

    public static void mostrarMenuInstrutor() {
        int opcaoInstrutor;

        System.out.println("Bem Vindo ao Menu de Instrutor " + instrutorLogado.getNome() + "!");
        do {
            System.out.println("Oque deseja fazer?" +
                    "\n1 - Mostrar Meus Dados e Alunos" +
                    "\n2 - Cadastrar Aluno" +
                    "\n3 - Editar Treino de Aluno" +
                    "\n4 - Inativar Aluno" +
                    "\n5 - Cobrar Mensalidade de Aluno" +
                    "\n6 - Buscar Aluno" +
                    "\n7 - Sair");
            opcaoInstrutor = scan.nextInt();
            scan.nextLine();

            switch (opcaoInstrutor) {
                case 1:
                    System.out.println(instrutorLogado.toString());
                    break;

                case 2:
                    cadastrarAluno();
                    break;

                case 3:
                    System.out.println("Digite o CPF do Aluno para editar o treino:");
                    String cpfAluno = scan.nextLine().trim();
                    boolean alunoEncontrado = false;

                    for (Aluno aluno : alunosCadastrados) {
                        if (aluno.getCpf().equals(cpfAluno) && aluno.getInstrutorAtribuido() == instrutorLogado) {
                            System.out.println("Digite o novo treino para o Aluno " + aluno.getNome() + ":");
                            String novoTreino = scan.nextLine();
                            aluno.setTreino(novoTreino);
                            System.out.println("Treino atualizado com Sucesso!!");
                            alunoEncontrado = true;
                            break;
                        }
                    }

                    if (!alunoEncontrado) {
                        System.out
                                .println("Aluno não encontrado ou não atribuído a este instrutor, tente novamente...");
                    }
                    break;

                case 4:
                    System.out.println("Digite o CPF do Aluno para inativar:");
                    String cpfAlunoInativar = scan.nextLine().trim();
                    boolean alunoInativado = false;

                    for (Aluno aluno : alunosCadastrados) {
                        if (aluno.getCpf().equals(cpfAlunoInativar)
                                && aluno.getInstrutorAtribuido() == instrutorLogado) {
                            aluno.setAtivo(false);
                            System.out.println("Aluno " + aluno.getNome() + " inativado com Sucesso!!");
                            alunoInativado = true;
                            break;
                        }
                    }

                    if (!alunoInativado) {
                        System.out
                                .println("Aluno não encontrado ou não atribuído a este instrutor, tente novamente...");
                    }
                    break;

                case 5:
                    System.out.println("Digite o CPF do Aluno para cobrar a mensalidade:");
                    String cpfAlunoCobrar = scan.nextLine().trim();
                    boolean alunoCobrado = false;

                    for (Aluno aluno : alunosCadastrados) {
                        if (aluno.getCpf().equals(cpfAlunoCobrar) && aluno.getInstrutorAtribuido() == instrutorLogado) {
                            aluno.setDevendo(true);
                            System.out.println("Mensalidade cobrada com Sucesso do Aluno " + aluno.getNome() + "!!");
                            alunoCobrado = true;
                            break;
                        }
                    }

                    if (!alunoCobrado) {
                        System.out
                                .println("Aluno não encontrado ou não atribuído a este instrutor, tente novamente...");
                    }
                    break;

                case 6:
                    System.out.print("Digite o CPF do aluno para pesquisar:");
                    String cpfBusca = scan.nextLine().trim();

                    for (Aluno aluno : alunosCadastrados) {
                        if (aluno.getCpf().equals(cpfBusca) && aluno.getInstrutorAtribuido() == instrutorLogado) {
                            System.out.println(aluno.toString());
                            break;
                        } else {
                            System.out.println("Aluno não encontrado ou não cadastrado...");
                        }
                    }

                case 7:
                    instrutorLogado = null;
                    System.out.println("Saindo do menu de Instrutor...");
                    break;

                default:
                    System.out.println("Opção Inválida, digite uma das opções acima...");
                    break;
            }
        } while (opcaoInstrutor != 6);
    }

    public static void mostrarMenuAdministrador() {
        int opcaoAdm;

        System.out.println("Bem Vindo ao Menu de Administrador " + instrutorLogado.getNome() + "!");
        do {
            System.out.println("Oque deseja fazer?" +
                    "\n1 - Cadastrar Instrutor" +
                    "\n2 - Cadastrar Aluno" +
                    "\n3 - Excluir Aluno ou Instrutor" +
                    "\n4 - Listar Instrutores" +
                    "\n5 - Listar Alunos" +
                    "\n6 - Sair");
            opcaoAdm = scan.nextInt();
            scan.nextLine();

            switch (opcaoAdm) {
                case 1:
                    cadastrarInstrutor();
                    break;

                case 2:
                    cadastrarAluno();
                    break;

                case 3:
                    System.out.println("Digite o CPF do Aluno ou Instrutor para excluir:");
                    String cpfExcluir = scan.nextLine().trim();
                    boolean excluido = false;

                    for (Aluno aluno : alunosCadastrados) {
                        if (aluno.getCpf().equals(cpfExcluir)) {
                            alunosCadastrados.remove(aluno);
                            System.out.println("Aluno " + aluno.getNome() + " excluído com Sucesso!!");
                            excluido = true;
                            break;
                        }
                    }

                    if (!excluido) {
                        for (Instrutor instrutor : instrutoresCadastrados) {
                            if (instrutor.getCpf().equals(cpfExcluir)
                                    && !instrutor.getNome().equalsIgnoreCase("Administrador")) {
                                instrutoresCadastrados.remove(instrutor);
                                System.out.println(
                                        "Instrutor " + instrutor.getNome() + " excluído com Sucesso!!");
                                excluido = true;
                                break;
                            }
                        }
                    }

                    if (!excluido) {
                        System.out.println(
                                "Aluno ou Instrutor não encontrado, ou tentativa de excluir o Administrador, tente novamente...");
                    }
                    break;

                case 4:
                    if (instrutoresCadastrados.isEmpty()) {
                        System.out.println("Nenhum instrutor cadastrado");
                    } else {
                        for (Instrutor instrutor : instrutoresCadastrados) {
                            System.out.println(instrutor.toString());
                        }
                    }

                case 5:
                    if (alunosCadastrados.isEmpty()) {
                        System.out.println("Nenhum aluno cadastrado");
                    } else {
                        for (Aluno aluno : alunosCadastrados) {
                            System.out.println(aluno.toString());
                        }
                    }
                case 6:
                    instrutorLogado = null;
                    System.out.println("Saindo do menu de Administrador...");
                    break;

                default:
                    System.out.println("Opção Inválida, digite uma das opções acima...");
                    break;
            }
        } while (opcaoAdm != 4);

    }

    public static boolean loginAluno() {
        System.out.println("Digite seu CPF (Com . e -):");
        String cpfDigitado = scan.nextLine().trim();

        for (Aluno aluno : alunosCadastrados) {
            if (aluno.verificarCpfCadastrado(cpfDigitado)) {
                alunoLogado = aluno;
                System.out.println("Login de Aluno realizado com Sucesso!!");
                return true;
            }
        }

        System.out.println("CPF de aluno não encontrado, tente novamente...");
        return false;
    }

    public static boolean loginInstrutor() {
        System.out.println("Digite seu CPF (Com . e -):");
        String cpfDigitado = scan.nextLine().trim();

        for (Instrutor instrutor : instrutoresCadastrados) {
            if (instrutor.verificarCpfCadastrado(cpfDigitado)) {
                instrutorLogado = instrutor;
                System.out.println("Login de Instrutor realizado com Sucesso!!");
                return true;
            }
        }

        System.out.println("CPF de instrutor não encontrado, tente novamente...");
        return false;
    }

    public static boolean loginAdministrador() {
        System.out.println("Digite seu CPF (Com . e -):");
        String cpfDigitado = scan.nextLine().trim();

        for (Instrutor administrador : instrutoresCadastrados) {
            if (administrador.verificarCpfCadastrado(cpfDigitado)
                    && administrador.getNome().equalsIgnoreCase("Administrador")) {
                instrutorLogado = administrador;
                System.out.println("Login de Administrador realizado com Sucesso!!");
                return true;
            }
        }

        System.out.println("CPF de administrador não encontrado, tente novamente...");
        return false;
    }

    public static void cadastrarAluno() {
        System.out.print("Digite o nome do Aluno: ");
        String nome = scan.nextLine();

        System.out.print("Digite o CPF do Aluno (Com . e -): ");
        String cpf = scan.nextLine();

        System.out.print("Digite a data de nascimento do Aluno (Formato: YYYY-MM-DD): ");
        String dataNascimento = scan.nextLine();

        System.out.print("Digite o gênero do Aluno (M para Masculino e F para Feminino): ");
        String genero = scan.nextLine();

        System.out.print("Digite o tipo de plano do Aluno: ");
        String tipoPlano = scan.nextLine();

        System.out.print("Digite o peso do Aluno: ");
        Double peso = scan.nextDouble();

        System.out.print("Digite a altura do Aluno (em cm): ");
        Integer altura = scan.nextInt();
        scan.nextLine();

        System.out.print("Digite o treino inicial do Aluno: ");
        String treino = scan.nextLine();

        for (Aluno aluno : alunosCadastrados) {
            if (aluno.getCpf().equals(cpf)) {
                System.out.println("CPF já cadastrado, tente novamente...");
                return;
            }
        }

        Aluno novoAluno = new Aluno();
        novoAluno.setNome(nome);
        novoAluno.setCpf(cpf);
        novoAluno.setIdade(LocalDate.parse(dataNascimento));
        novoAluno.setGenero((genero.equalsIgnoreCase("M")) ? true : false);
        novoAluno.setTipoPlanoAtivo(tipoPlano);
        novoAluno.setPeso(peso);
        novoAluno.setAltura(altura);
        novoAluno.setTreino(treino);
        novoAluno.setDevendo(false);
        novoAluno.setAtivo(true);
        novoAluno.setInstrutorAtribuido(instrutorLogado);

        if (instrutorLogado != null) {
            if (instrutorLogado.getAlunosAtribuidos() == null) {
                instrutorLogado.setAlunosAtribuidos(new ArrayList<>());
            }
            instrutorLogado.getAlunosAtribuidos().add(novoAluno);
        }

        alunosCadastrados.add(novoAluno);

        System.out.println("Aluno Cadastrado!!\n");
    }

    public static void cadastrarInstrutor() {
        System.out.print("Digite o nome do Instrutor: ");
        String nome = scan.nextLine().trim();

        System.out.print("Digite o CPF do Instrutor (Com . e -): ");
        String cpf = scan.nextLine().trim();

        System.out.print("Digite a data de nascimento do Instrutor (Formato: YYYY-MM-DD): ");
        String dataNascimento = scan.nextLine().trim();

        System.out.print("Digite o gênero do Instrutor (M para Masculino e F para Feminino): ");
        String genero = scan.nextLine().trim();

        System.out.print("Digite a especialização do Instrutor: ");
        String especializacao = scan.nextLine().trim();

        System.out.print("Digite o salário do Instrutor: ");
        Double salario = scan.nextDouble();
        scan.nextLine();

        for (Instrutor instrutor : instrutoresCadastrados) {
            if (instrutor.getCpf().equals(cpf)) {
                System.out.print("CPF já cadastrado, tente novamente...");
                return;
            }
        }

        Instrutor novoInstrutor = new Instrutor();
        novoInstrutor.setNome(nome);
        novoInstrutor.setCpf(cpf);
        novoInstrutor.setIdade(LocalDate.parse(dataNascimento));
        novoInstrutor.setGenero((genero.equalsIgnoreCase("M")) ? true : false);
        novoInstrutor.setEspecializacao(especializacao);
        novoInstrutor.setSalario(salario);
        instrutoresCadastrados.add(novoInstrutor);

        System.out.print("Instrutor Cadastrado!!\n");
    }
}
