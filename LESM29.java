import java.util.Scanner;

public class LESM29 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o número de notas (usando while):");
        int n = scanner.nextInt();
        double soma = 0;
        int i = 1;

        while (i <= n) {
            System.out.print("Digite a nota " + i + ": ");
            double nota = scanner.nextDouble();
            soma += nota;
            i++;
        }

        double media = soma / n;
        System.out.println("A média das notas é: " + media);
        scanner.close();
    }
}
