import java.util.Scanner;

public class LESM28 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o número de termos da sequência de Fibonacci (usando while):");
        int n = scanner.nextInt();
        int a = 0, b = 1;
        int count = 0;

        System.out.print("Sequência de Fibonacci: ");
        while (count < n) {
            System.out.print(a + (count < n - 1 ? ", " : ""));
            int proximo = a + b;
            a = b;
            b = proximo;
            count++;
        }
        System.out.println();
        scanner.close();
    }
}
