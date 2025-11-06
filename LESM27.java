import java.util.Scanner;

public class LESM27 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número para calcular o fatorial (usando while):");
        int n = scanner.nextInt();
        long fatorial = 1;
        int i = 1;

        while (i <= n) {
            fatorial *= i;
            i++;
        }
        System.out.println(n + "! = " + fatorial);
        scanner.close();
    }
}
