import java.util.Scanner;

public class LESM23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número para a tabuada (usando while):");
        int numero = scanner.nextInt();
        int i = 1;

        System.out.println("Tabuada de " + numero + ":");
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }
        scanner.close();
    }
}
