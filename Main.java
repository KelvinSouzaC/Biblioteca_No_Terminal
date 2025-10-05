import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        // Instância a classe biblioteca(nossa controladora)
        Biblioteca biblioteca = new Biblioteca();

        int opcao; // Armazena a opção de menu

        // Estrutura de repetição com menu interativo
        do{
            // Exibe o menu de opções
            System.out.println("\n=== Menu da Biblioteca ===");
            System.out.println("1. Cadastrar Livro");
            System.out.println("2. Listar Livros");
            System.out.println("3. Cadastrar Usuário");
            System.out.println("4. Listar Usuários");
            System.out.println("0. Sair");

            System.out.println("Escolha uma das opções: ");

            // Lê a opção escolhida pelo usuário
            opcao = sc.nextInt();
            sc.nextLine(); // Limpa o buffer do scanner

            // Estrutura de decisão para cada opção do menu
            switch(opcao){
                case 1:
                    // Cadastro de Livro
                    System.out.print("Digite o título do livro: ");
                    String titulo = sc.nextLine();

                    System.out.print("Digite o autor do livro: ");
                    String autor = sc.nextLine();

                    System.out.println("Digite o código ISBN do livro: ");
                    String isbn = sc.nextLine();

                    //Cria o objeto livro e adiciona à biblioteca
                    Livro livro = new Livro(titulo, autor, isbn);
                    biblioteca.AdicionarLivros(livro);
                    break;
                case 2:
                    // Listar todos os livros cadastrados
                    biblioteca.listarLivros();
                    break;
                case 3:
                    // Cadastro de usuário
                    System.out.print("Digite o nome do usuário: ");
                    String nome = sc.nextLine();

                    System.out.print("Digite o email do usuário: ");
                    String email = sc.nextLine();

                    // Cria o objeto e adiciona à biblioteca
                    Usuario usuario = new Usuario(nome, email);
                    biblioteca.adicionarUsuario(usuario);
                    break;
                case 4:
                    // Lista os usuários
                    biblioteca.listarUsuarios();
                    break;
                case 0:
                    // Encerra o programa
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    // Caso o usuário digite um opção inválida
                    System.out.println("Opção inválida. Tente novamente!");
                    break;
            }
        } while(opcao != 0);

        sc.close();
    }
}