package command;

public class Main {
    public static void main(String[] args) {
        Livro livro = new Livro("Design Patterns em Java");
        Bibliotecario bibliotecario = new Bibliotecario();

        Comando emprestar = new EmprestarLivroComando(livro);
        Comando devolver = new DevolverLivroComando(livro);

        bibliotecario.executarComando(emprestar);
        bibliotecario.executarComando(devolver);

        bibliotecario.desfazerUltimoComando();
        bibliotecario.desfazerUltimoComando();
    }
}
