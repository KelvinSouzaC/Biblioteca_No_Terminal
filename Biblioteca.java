import java.util.ArrayList;

public class Biblioteca{
    // Lista para armazenar os livros da biblioteca
    private ArrayList<Livro> livros;

    // Lista para armazenar os usuários cadastrados 
    private ArrayList<Usuario> usuarios;

    // Construtores que inicializa os Arrays
    
    public Biblioteca(){
        livros = new ArrayList<>();
        usuarios = new ArrayList<>();
    }

    // Método para adicionar um livro na biblioteca
    public void AdicionarLivros(Livro livro){
        livros.add(livro);
        System.out.println("Livro adicionado com sucesso!");
    }

    //Método para listas todos os livros cadastrados
    public void listarLivros(){
        if(livros.isEmpty()){
            System.out.println("Nenhum livro cadastrado.");
        }
        else{
            System.out.println("=== Livros Cadastrados ===");

            for(int i = 0; i < livros.size(); i++){
                System.out.println((i + 1) + "." + livros.get(i));
            }
        }
    }

    // Método para adicionar um novo usuário
    public void adicionarUsuario(Usuario usuario){
        usuarios.add(usuario);
        System.out.println("Usuário cadastrado com sucesso!");
    }

    // Método para listar todos os usuários
    public void listarUsuarios(){
        if(usuarios.isEmpty()){
            System.out.println("Nenhum usuário cadastrado!");
        }
        else{
            System.out.println("=== Usuários Cadastrados ===");
            for(int i = 0; i < usuarios.size(); i++){
                System.out.println((i + 1) + "." + usuarios.get(i));
            }
        }
    }
}