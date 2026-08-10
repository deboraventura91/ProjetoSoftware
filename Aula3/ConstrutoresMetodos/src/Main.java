import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Filme filme = new Filme(
                "Homem Aranha",
                "Ação",
                "Dan Slott",
                146,
                35,
                50);

        Filme filme2 = new Filme(
                "Vingadores: Doutor Destino",
                "Ficção Científica",
                "Antony e Joe Russo",
                165,
                45,
                50);


        System.out.println(filme.toString());

        Scanner sc = new Scanner(System.in);
        System.out.println("Digite a quantidade de ingressos desejados: ");
        int qtdIngressos = sc.nextInt();
        sc.nextLine();

        System.out.println("Digite o seu nome: ");
        String nome = sc.nextLine();
        System.out.println("Olá, " + nome + ", a sua compra ficou no valor de R$ "   );
        filme.decrementaIngresso(qtdIngressos);
        filme2.decrementaIngresso(qtdIngressos);

        System.out.println(filme.toString());

        sc.close();


    }
}
