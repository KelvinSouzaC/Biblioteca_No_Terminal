public class Usuario{
    // Atributos privados do usuário

    private String nome;
    private String email;

    // Construtor para inicializar os dados do usuário
    public Usuario(String nome, String email){
        this.nome = nome;
        this.email = email;
    }

    // Métodos getter para acessar os dados do usuário
    
    public String getNome(){
        return nome;
    }

    public String getEmail(){
        return email;
    }

    @Override
    public String toString(){
        return "Nome: " + nome + ", Email: " + email;
    }
}