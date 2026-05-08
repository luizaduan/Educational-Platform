import java.util.ArrayList;

public abstract class Conteudo implements Download{
    String nomeDoConteudo;
    String comentario;
    int notaDoConteudo;
    boolean baixar = false;
    boolean comentar = false;
    boolean avaliar = false;

    Conteudo(String nomeDoConteudo){
        this.nomeDoConteudo = nomeDoConteudo;
        Sistema.conteudosDaPlataforma.add(this);
    }

    @Override
    public void baixar() {
        baixar = true;
    }

    void comentar(String comentario){
        this.comentario = comentario;
        comentar = true;
    }

    void avaliar(int notaDoConteudo){
        this.notaDoConteudo = notaDoConteudo;
        avaliar = true;
    }

    void mostrarConteudo(){
        System.out.println("\n");
        System.out.println("Nome: " + nomeDoConteudo);
        System.out.println("Tipo: " + getClass().getSimpleName());

    }
}