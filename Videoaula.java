public class Videoaula extends ConteudoAudiovisual {

    Videoaula(String nomeDoConteudo, double duracao) {
        super(nomeDoConteudo, duracao);
    }

    @Override
    void reproduzir() {
        super.reproduzir();
    }

    @Override
    public void baixar() {
        super.baixar();
    }

    @Override
    void mostrarConteudo() {
        super.mostrarConteudo();
        System.out.println("Assistir");

        if (reproducao) {
            System.out.println("Reproduzindo conteudo...");
        }

        if (transcricao) {
            System.out.println("Gerando transcrição...");
        }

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