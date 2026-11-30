import java.util.Scanner;

public class Biblioteca {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        Livro livro1 = new Livro();
        Livro livro2 = new Livro();
        Livro livro3 = new Livro();

        System.out.println("===== CADASTRO DE LIVROS =====");

        System.out.println("\nLivro 1");
        System.out.print("Digite o título: ");
        String titulo = entrada.nextLine();

        System.out.print("Digite o autor: ");
        String autor = entrada.nextLine();

        System.out.print("Digite o ano: ");
        int ano = Integer.parseInt(entrada.nextLine());

        System.out.print("Digite a quantidade: ");
        int quantidade = Integer.parseInt(entrada.nextLine());

        livro1.cadastrar(titulo, autor, ano, quantidade);

        System.out.println("\nLivro 2");
        System.out.print("Digite o título: ");
        titulo = entrada.nextLine();

        System.out.print("Digite o autor: ");
        autor = entrada.nextLine();

        System.out.print("Digite o ano: ");
        ano = Integer.parseInt(entrada.nextLine());

        System.out.print("Digite a quantidade: ");
        quantidade = Integer.parseInt(entrada.nextLine());

        livro2.cadastrar(titulo, autor, ano, quantidade);

        System.out.println("\nLivro 3");
        System.out.print("Digite o título: ");
        titulo = entrada.nextLine();

        System.out.print("Digite o autor: ");
        autor = entrada.nextLine();

        System.out.print("Digite o ano: ");
        ano = Integer.parseInt(entrada.nextLine());

        System.out.print("Digite a quantidade: ");
        quantidade = Integer.parseInt(entrada.nextLine());

        livro3.cadastrar(titulo, autor, ano, quantidade);

        int opcao;

        do {

            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1 - Consultar livros");
            System.out.println("2 - Registrar empréstimo");
            System.out.println("3 - Registrar devolução");
            System.out.println("4 - Consultar disponibilidade");
            System.out.println("5 - Consultar total de exemplares");
            System.out.println("6 - Verificar poucos exemplares");
            System.out.println("0 - Encerrar");
            System.out.print("Escolha uma opção: ");

            opcao = Integer.parseInt(entrada.nextLine());

            switch (opcao) {

                case 1:
                    System.out.println("\n===== CONSULTA DE LIVROS =====");
                    livro1.consultar();
                    livro2.consultar();
                    livro3.consultar();
                    break;

                case 2:
                    System.out.println("\n===== REGISTRAR EMPRÉSTIMO =====");

                    Livro escolhido = selecionarLivro(
                        entrada, livro1, livro2, livro3
                    );

                    System.out.print("Quantidade para empréstimo: ");
                    quantidade = Integer.parseInt(entrada.nextLine());

                    escolhido.emprestar(quantidade);
                    break;

                case 3:
                    System.out.println("\n===== REGISTRAR DEVOLUÇÃO =====");

                    escolhido = selecionarLivro(
                        entrada, livro1, livro2, livro3
                    );

                    System.out.print("Quantidade para devolução: ");
                    quantidade = Integer.parseInt(entrada.nextLine());

                    escolhido.devolver(quantidade);
                    break;

                case 4:
                    System.out.println("\n===== DISPONIBILIDADE =====");

                    escolhido = selecionarLivro(
                        entrada, livro1, livro2, livro3
                    );

                    if (escolhido.disponivel()) {
                        System.out.println("Existem exemplares disponíveis!");
                    } else {
                        System.out.println("Livro indisponível!");
                    }
                    break;

                case 5:
                    int total = livro1.consultarQuantidade()
                               + livro2.consultarQuantidade()
                               + livro3.consultarQuantidade();

                    System.out.println("Total de exemplares disponíveis: " + total);
                    break;

                case 6:
                    System.out.println("\n===== VERIFICAR EXEMPLARES =====");

                    escolhido = selecionarLivro(
                        entrada, livro1, livro2, livro3
                    );

                    escolhido.verificarPoucosExemplares();
                    break;

                case 0:
                    System.out.println("Sistema encerrado. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        entrada.close();
    }

    public static Livro selecionarLivro(
        Scanner entrada, Livro livro1, Livro livro2, Livro livro3
    ) {

        System.out.println("\nSelecione o livro:");
        System.out.println("1 - " + livro1.titulo);
        System.out.println("2 - " + livro2.titulo);
        System.out.println("3 - " + livro3.titulo);

        System.out.print("Digite o número do livro: ");
        int escolha = Integer.parseInt(entrada.nextLine());

        if (escolha == 1) {
            return livro1;
        } else if (escolha == 2) {
            return livro2;
        } else if (escolha == 3) {
            return livro3;
        } else {
            System.out.println("Livro inválido! Primeiro livro selecionado.");
            return livro1;
        }
    }
}
