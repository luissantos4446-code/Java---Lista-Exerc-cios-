import java.util.Scanner;

public class LESM06 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite a nota do aluno:");
        double nota = scanner.nextDouble();

        if (nota >= 7.0) {
            System.out.println("Aprovado.");
        } else {
            System.out.println("Reprovado.");
        }
        scanner.close();
    }
}
