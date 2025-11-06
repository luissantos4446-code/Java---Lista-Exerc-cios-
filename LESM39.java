import java.util.Scanner;

public class LESM39 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o número de notas (usando do-while):");
        int n = scanner.nextInt();
        double soma = 0;
        int i = 1;

        if (n > 0) {
            do {
                System.out.print("Digite a nota " + i + ": ");
                double nota = scanner.nextDouble();
                soma += nota;
                i++;
            } while (i <= n);
        }

        double media = (n > 0) ? soma / n : 0;
        System.out.println("A média das notas é: " + media);
        scanner.close();
    }
}
