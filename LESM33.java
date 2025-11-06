import java.util.Scanner;

public class LESM33 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número para a tabuada (usando do-while):");
        int numero = scanner.nextInt();
        int i = 1;

        System.out.println("Tabuada de " + numero + ":");
        do {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        } while (i <= 10);
        scanner.close();
    }
}
