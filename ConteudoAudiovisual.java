public abstract class ConteudoAudiovisual extends Conteudo implements Download {
    double duracao;
    boolean reproducao = false;
    boolean transcricao = false;

    ConteudoAudiovisual(String nomeDoConteudo, double duracao){
        super(nomeDoConteudo);
        this.duracao = duracao;
    }

    void reproduzir(){
        reproducao = true;
    }

    void transcrever(){
        transcricao = true;
    }

    @Override
    void mostrarConteudo() {
        super.mostrarConteudo();

    }
}