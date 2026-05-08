public class Exercicio extends Conteudo{
    int quantidadeDeQuestoes;
    double notaNoExercicio;
    boolean possivelDownload;
    boolean resolver = false;

    Exercicio(String nomeDoConteudo, int quantidadeDeQuestoes, boolean possivelDownload){
        super(nomeDoConteudo);
        this.quantidadeDeQuestoes = quantidadeDeQuestoes;
        this.possivelDownload = possivelDownload;
    }

    void resolverQuestoes(int questoesResolvidas){
        double nota = questoesResolvidas/quantidadeDeQuestoes * 10;
        notaNoExercicio = nota;

        resolver = true;
    }

    @Override
    public void baixar() {
        super.baixar();
    }

    @Override
    void mostrarConteudo() {
        super.mostrarConteudo();
        System.out.println("Resolver");

        if (baixar && possivelDownload){
            System.out.println("Baixando exercício...");
        } else if (baixar && !possivelDownload){
            System.out.println("Impossível baixar");
        }

        if (resolver){
            System.out.println("Nota: " + notaNoExercicio);
        }

        if (comentar){
            System.out.println("Comentário: " + comentario);
        }

        if (avaliar){
            System.out.println("A nota avaliada pelo aluno é: " + notaDoConteudo);
        }
    }
}