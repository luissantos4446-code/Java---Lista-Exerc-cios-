import java.util.Scanner;

public class LESM40 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int numero;
        boolean primo;

        do {
            System.out.println("Digite um número para verificar se é primo (ou 0 para sair):");
            numero = scanner.nextInt();
            if (numero == 0) break;

            primo = true;
            int i = 2;

            if (numero <= 1) {
                primo = false;
            } else {
                do {
                    if (numero % i == 0) {
                        primo = false;
                        break;
                    }
                    i++;
                } while (i <= Math.sqrt(numero));
            }

            if (primo) {
                System.out.println(numero + " é um número primo.");
            } else {
                System.out.println(numero + " não é um número primo.");
            }
        } while (numero != 0);
        scanner.close();
    }
}
