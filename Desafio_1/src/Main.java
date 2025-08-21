import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Escreva uma frase ou palavra: ");
        String frase = scanner.nextLine();

        String novaFrase = frase.replaceAll(" ", "");
        boolean isPalingrofo = true;

        int finalPointer = novaFrase.length() - 1;

        for (int i = 0; i < novaFrase.length() / 2; i++) {
            if (novaFrase.toLowerCase().charAt(i) != novaFrase.toLowerCase().charAt(finalPointer))
                isPalingrofo = false;

            finalPointer--;
        }

        System.out.println(isPalingrofo ? "É um palíndromo!" : "Não é um palíndromo!");
    }
}