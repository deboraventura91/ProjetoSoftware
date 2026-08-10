public class Filme {

    String titulo;
    String genero;
    String autor;
    int duracao;
    double valor;
    int qtdIngressos;

    public Filme(String titulo, String genero, String autor, int duracao, double valor, int qtdIngressos) {
        this.titulo = titulo;
        this.genero = genero;
        this.autor = autor;
        this.duracao = duracao;
        this.valor = valor;
        this.qtdIngressos = qtdIngressos;
    }

    public void decrementaIngresso(int qtdIngressos) {
        if (qtdIngressos > 0 && qtdIngressos <= this.qtdIngressos){
            this.qtdIngressos -= qtdIngressos;
            System.out.println("Compra feita com sucesso");
        } else {
            System.out.println("Quantidade inválida");
        }
    }

    public double compraIngresso(int qtdIngressos) {
        if (qtdIngressos > 0 && qtdIngressos <= this.qtdIngressos){
            return this.valor * qtdIngressos;
        } else {
            return 0;
        }
    }


    @Override
    public String toString() {
        return "Título: " + titulo +
                "\nGênero: " + genero +
                "\nAutor: " + autor +
                "\nDuracao: " + duracao +
                "\nValor do Ingresso: R$ " + valor +
                "\nQuantidade de Ingressos Disponiveis: " + qtdIngressos;

    }
}
