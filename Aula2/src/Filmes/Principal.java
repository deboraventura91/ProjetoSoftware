package Filmes;

public class Principal {
    public static void Main(String[] args) {

        Filme homemAranha = new Filme();

        homemAranha.titulo = "Homem Aranha: Um novo dia";
        homemAranha.genero = "Ação/Aventura";
        homemAranha.anoLancamento = 2026;
        homemAranha.duracao = 145;
        homemAranha.valorIngresso = 45;
        homemAranha.qtdIngressos = 5;

        Filme verity = new Filme();

        verity.titulo = "Verity";
        verity.genero = "Crime/Drama";
        verity.anoLancamento = 2026;
        verity.duracao = 114;
        verity.valorIngresso = 45;
        verity.qtdIngressos = 5;

        System.out.println(homemAranha.toString());
        System.out.println(verity.toString());

    }
}
