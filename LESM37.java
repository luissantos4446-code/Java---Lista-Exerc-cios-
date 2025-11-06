import java.util.Scanner;

public class LESM37 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número para calcular o fatorial (usando do-while):");
        int n = scanner.nextInt();
        long fatorial = 1;
        int i = 1;

        if (n >= 0) {
            do {
                fatorial *= i;
                i++;
            } while (i <= n);
        }
        System.out.println(n + "! = " + fatorial);
        scanner.close();
    }
}
