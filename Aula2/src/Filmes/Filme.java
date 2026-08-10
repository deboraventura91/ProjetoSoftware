package Filmes;

public class Filme {
    // Atributos
    String titulo;
    String atores;
    String genero;
    int anoLancamento;
    int duracao;

    // Ingressos
    int qtdIngressos;
    double valorIngresso;


    @Override
    public String toString() {
        return "Principal{" +
                "titulo='" + titulo + '\'' +
                ", atores='" + atores + '\'' +
                ", genero='" + genero + '\'' +
                ", anoLancamento=" + anoLancamento +
                ", duracao=" + duracao +
                ", qtdIngressos=" + qtdIngressos +
                ", valorIngresso=" + valorIngresso +
                '}';
    }
}