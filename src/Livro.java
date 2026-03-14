
public class Livro {

    String titulo;
    String autor;
    boolean disponibilidade = true;

    public Livro(String titulo, String autor , boolean disponibilidade) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponibilidade = disponibilidade;
    }

    public void emprestar() {
        if (disponibilidade == true) {
            System.out.println("Otima escolha, emprstimo dispovinel!");
            disponibilidade = false;
        } else {
            System.out.println("Lamento, mas este livro ja esta emprestado!");
        }

    }

    public void devolver() {
        if (this.disponibilidade == true) {
            System.out.println("Este livro já está na prateleira. Não há o que devolver!");
        } else {
            this.disponibilidade = true;
            System.out.println("Obrigado pela devolução, volte sempre!");
        }

    }

    public void mostrarInformacoes() {
        System.out.println("Titulo: " + this.titulo + " | Autor: " + this.autor +
                " | Disponível: " + (this.disponibilidade ? "Sim" : "Não"));

    }
}