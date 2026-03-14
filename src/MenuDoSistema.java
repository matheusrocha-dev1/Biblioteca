import java.util.Scanner;

public class MenuDoSistema {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Biblioteca minhaBib = new Biblioteca();
        int opcao = 0;

        do {
            System.out.println("==================================");
            System.out.println("BEM VINDO A BIBLIOTECA DO MATHEUS");
            System.out.println("==================================");
            System.out.println("");
            System.out.println("OPCAO 1: Cadastrar Livro");
            System.out.println("OPCAO 2: Listar Livros");
            System.out.println("OPCAO 3: Emprestar Livro");
            System.out.println("OPCAO 4: Devolver Livro");
            System.out.println("OPCAO 0: Sair");
            System.out.println("");
            System.out.println("________________________________");
            System.out.print("Escolha uma opção: ");
            opcao = leitor.nextInt();
            leitor.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Por favor Digite o Titulo do Livro: ");
                    String tituloDigitado = leitor.nextLine();

                    System.out.println("Agora digite o autor do livro: ");
                    String autorDigitado = leitor.nextLine();

                    Livro livroTemporario = new Livro(tituloDigitado, autorDigitado, true);
                    minhaBib.adicionarLivro(livroTemporario);
                    break;
                case 2:
                    minhaBib.listarLivros();
                    break;
                case 3:
                    System.out.println("Temos os seguintes livros disponiveis para emprestimo:");
                    minhaBib.listarLivros();
                    System.out.println("Por favor escolha uma opcao: ");
                    int livroEcolhido = leitor.nextInt();
                    leitor.nextLine();
                    if (livroEcolhido >= 0 && livroEcolhido < minhaBib.contador) {
                        minhaBib.listaDeLivros[livroEcolhido].emprestar();
                    } else {
                        System.out.println("Opcao inválida! Escolha um número da lista.");
                    }
                    break;
                case 4:
                    System.out.println("Ola, qual livro voce vai devolver hoje?");
                    minhaBib.listarLivros();
                    System.out.println("Escolha uma opcao: ");
                    int devolverLivro = leitor.nextInt();
                    leitor.nextLine();
                    if (devolverLivro >= 0 && devolverLivro < minhaBib.contador) {
                        minhaBib.listaDeLivros[devolverLivro].devolver();
                    } else {
                        System.out.println("Opcao inválida! Escolha um número da lista.");
                    }
                    break;
                case 0:
                    System.out.println("Saindo...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        }
        while (opcao != 0);

    }
}