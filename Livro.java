public class Livro{
    // Atributos privados para caracteristica dos livros
    
    private String titulo;
    private String autor;
    private String isbn;

    // Construtor que inicializa os atributos do livro
    public Livro (String titulo, String autor, String isbn){
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
    }

    // Métodos getters(acessores) para obter os valores dos atributos

    public String getTitulo(){
        return titulo;
    }

    public String getAutor(){
        return autor;
    }

    public String getIsbn(){
        return isbn;
    }

    //Método que retorna uma representação textual do livro
    @Override
    public String toString(){
        return "Título: " + titulo + ", Autor: " + autor + ", ISBN: " + isbn;
    }
}