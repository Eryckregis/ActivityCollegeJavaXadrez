import java.util.Scanner;


public class Xadrez {
    public static void main(String[] args) {

        System.out.println("**************************");
        System.out.println("Aluno: Eryck regis da Silva - RA 0024513");
        System.out.println("Aluno: Bruno eleize oliveira botelho - RA 0027240");
        System.out.println(" Exercício xadrez ");
        System.out.println("**************************");
        
        Scanner sc = new Scanner(System.in);

        Peca cavalo = new Peca(
                "Cavalo",
                "Movimenta em L e pula peças",
                "Peça usada para ataques rápidos, difícil de prever"
        );

        Peca bispo = new Peca(
                "Bispo",
                "Anda pelas diagonais",
                "Controla diagonais longas e é forte em posições abertas"
        );

        Peca rainha = new Peca(
                "Rainha",
                "Anda em qualquer direção por várias casas",
                "Peça mais poderosa do jogo, faz de tudo"
        );

        Peca torre = new Peca(
                "Torre",
                "Anda em linha reta (horizontal e vertical)",
                "Forte no final do jogo, domina colunas e fileiras"
        );

        Peca peao = new Peca(
                "Peão",
                "Anda 1 casa pra frente (2 no início) e captura na diagonal",
                "Peça humilde, mas pode virar uma rainha se chegar no fim"
        );

        Peca rei = new Peca(
                "Rei",
                "Anda uma casa para qualquer lado",
                "O objetivo do jogo é protegê-lo. Se cair, acabou"
        );

        System.out.println("=== Escolha uma peça ===");
        System.out.println("1 - Rei");
        System.out.println("2 - Rainha");
        System.out.println("3 - Torre");
        System.out.println("4 - Bispo");
        System.out.println("5 - Cavalo");
        System.out.println("6 - Peão");
        System.out.print("Digite o número da peça: ");

        int escolha = sc.nextInt();
        Peca selecionada = null;

        switch (escolha) {
            case 1: selecionada = rei; break;
            case 2: selecionada = rainha; break;
            case 3: selecionada = torre; break;
            case 4: selecionada = bispo; break;
            case 5: selecionada = cavalo; break;
            case 6: selecionada = peao; break;
            default:
                System.out.println("Escolha inválida!");
                System.exit(0);
        }

        System.out.println("\n=== Resultado ===");
        selecionada.mostrarMovimento();
        selecionada.descrever();

        sc.close();
    }
}

