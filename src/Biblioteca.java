public class Biblioteca {

    Livro[] listaDeLivros = new Livro[10];

    int contador = 0;

    public void adicionarLivro(Livro novoLivro) {
        if (contador < listaDeLivros.length) {
            listaDeLivros[contador] = novoLivro;
            contador++;
            System.out.println("Livro adicionado com sucesso!");
        } else {
            System.out.println("Biblioteca cheia!");
        }
    }

    public void listarLivros() {
        System.out.println("--- Catálogo da Biblioteca ---");
        for (int i = 0; i < contador; i++) {
            System.out.print("[" + i + "] ");
            listaDeLivros[i].mostrarInformacoes();
        }
    }
}