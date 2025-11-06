import java.util.Scanner;

public class LESM25 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int maior = Integer.MIN_VALUE;
        int numero;
        int contador = 0;

        System.out.println("Digite 5 números (usando while):");
        while (contador < 5) {
            System.out.print("Número " + (contador + 1) + ": ");
            numero = scanner.nextInt();
            if (numero > maior) {
                maior = numero;
            }
            contador++;
        }
        System.out.println("O maior número digitado é: " + maior);
        scanner.close();
    }
}
