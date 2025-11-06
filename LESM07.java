import java.util.Scanner;

public class LESM07 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o salário bruto:");
        double salarioBruto = scanner.nextDouble();

        if (salarioBruto > 2000.00) {
            double imposto = salarioBruto * 0.10;
            System.out.println("Imposto de 10% a ser pago: R$" + imposto);
        } else {
            System.out.println("Isento de imposto.");
        }
        scanner.close();
    }
}
