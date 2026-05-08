public class Ebook extends Conteudo {

    int numeroDePaginas;
    int numeroDeCapitulos;



    Ebook(String nomeDoConteudo, int numeroDePaginas, int numeroDeCapitulos){
        super(nomeDoConteudo);
        this.numeroDePaginas = numeroDePaginas;
        this.numeroDeCapitulos = numeroDeCapitulos;
    }

    @Override
    public void baixar() {
        super.baixar();
    }

    @Override
    void mostrarConteudo() {
        super.mostrarConteudo();
        System.out.println("Ler");

        if (baixar){
            System.out.println("Baixando conteúdo...");
        }

        if (comentar){
            System.out.println("Comentário: " + comentario);
        }

        if (avaliar){
            System.out.println("A nota avaliada pelo aluno é: " + notaDoConteudo);
        }
    }
}