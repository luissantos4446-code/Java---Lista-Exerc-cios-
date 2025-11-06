import java.util.Scanner;

public class LESM30 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número para verificar se é primo (usando while):");
        int numero = scanner.nextInt();
        boolean primo = true;
        int i = 2;

        if (numero <= 1) {
            primo = false;
        } else {
            while (i <= Math.sqrt(numero)) {
                if (numero % i == 0) {
                    primo = false;
                    break;
                }
                i++;
            }
        }

        if (primo) {
            System.out.println(numero + " é um número primo.");
        } else {
            System.out.println(numero + " não é um número primo.");
        }
        scanner.close();
    }
}
