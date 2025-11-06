import java.util.Scanner;

public class LESM38 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o número de termos da sequência de Fibonacci (usando do-while):");
        int n = scanner.nextInt();
        int a = 0, b = 1;
        int count = 0;

        System.out.print("Sequência de Fibonacci: ");
        if (n > 0) {
            do {
                System.out.print(a + (count < n - 1 ? ", " : ""));
                int proximo = a + b;
                a = b;
                b = proximo;
                count++;
            } while (count < n);
        }
        System.out.println();
        scanner.close();
    }
}
