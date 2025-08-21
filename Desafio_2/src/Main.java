import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {


        System.out.print("Jogador 1 :");
        Heroi heroi1 = opcaoHeroi();
        System.out.print("Jogador 2 :");
        Heroi heroi2 = opcaoHeroi();

        System.out.println();

        System.out.printf("Heróis escolhidos: %s vs %s\n",heroi1.getNome(), heroi2.getNome());
        heroi1.atacar();
        heroi2.atacar();


    }

    public static Heroi opcaoHeroi() {
        int opc;
        do {
            System.out.println("Escolha seu Heroi para batalhar:");
            System.out.println("[1] Guerreiro");
            System.out.println("[2] Mago");
            System.out.println("[3] Arqueiro");
            opc = scanner.nextInt();
            switch (opc) {
                case 1:
                    return new Guerreiro();
                case 2:
                    return new Mago();
                case 3:
                    return new Arqueiro();
                default:
                    System.out.println("Opção invalida");
            }
        } while (true);
    }

}