import java.util.Scanner;

public class LESM10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o código do produto (1 a 4):");
        int codigo = scanner.nextInt();

        if (codigo == 1) {
            System.out.println("Alimento não-perecível.");
        } else if (codigo >= 2 && codigo <= 4) {
            System.out.println("Alimento perecível.");
        } else {
            System.out.println("Código inválido.");
        }
        scanner.close();
    }
}
