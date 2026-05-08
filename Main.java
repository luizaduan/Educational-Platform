public class Main {
    public static void main(String[] args) {

        Ebook sistemasDigitais = new Ebook("Sistemas Digitais", 200, 10);
        sistemasDigitais.baixar();

        Exercicio trabalhoAvUm = new Exercicio("Trabalho AV1", 1, true);
        trabalhoAvUm.resolverQuestoes(1);

        Exercicio trabalhoAvDois = new Exercicio("Trabalho AV2", 2, false);
        trabalhoAvDois.baixar();

        Podcast analiseNodal = new Podcast("Aplicações da Análise Nodal", 2);
        analiseNodal.avaliar(1);
        analiseNodal.comentar("Que matéria bosta bicho");

        Videoaula portasLogicas = new Videoaula("Portas Lógicas", 100);
        portasLogicas.reproduzir();
        portasLogicas.transcrever();

        Sistema.conteudosDaPlataforma.forEach(Conteudo::mostrarConteudo);


    }
}