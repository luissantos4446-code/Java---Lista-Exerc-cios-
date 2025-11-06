import java.util.Scanner;

public class LESM09 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro lado do triângulo:");
        double l1 = scanner.nextDouble();
        System.out.println("Digite o segundo lado do triângulo:");
        double l2 = scanner.nextDouble();
        System.out.println("Digite o terceiro lado do triângulo:");
        double l3 = scanner.nextDouble();

        if (l1 + l2 > l3 && l1 + l3 > l2 && l2 + l3 > l1) {
            if (l1 == l2 && l2 == l3) {
                System.out.println("Triângulo Equilátero.");
            } else if (l1 == l2 || l1 == l3 || l2 == l3) {
                System.out.println("Triângulo Isósceles.");
            } else {
                System.out.println("Triângulo Escaleno.");
            }
        } else {
            System.out.println("Não é um triângulo válido.");
        }
        scanner.close();
    }
}
