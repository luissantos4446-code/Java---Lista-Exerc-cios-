import java.util.Scanner;

public class LESM19 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o número de notas:");
        int n = scanner.nextInt();
        double soma = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Digite a nota " + i + ": ");
            double nota = scanner.nextDouble();
            soma += nota;
        }

        double media = soma / n;
        System.out.println("A média das notas é: " + media);
        scanner.close();
    }
}
