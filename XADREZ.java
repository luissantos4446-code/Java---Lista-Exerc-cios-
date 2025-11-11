import java.util.Scanner;

/**
 * Código 3: XADREZ.java
 * Enunciado: As Peças do Xadrez em Ação
 * Objetivo: Compreender na prática os conceitos de: Classe, Atributos, Métodos, Objetos.
 *
 * Dupla:
 * Luis Eduardo Santos Martins (RA: 0024816)
 * Ana Clara Bispo do Nascimento (RA: 0024817)
 */

// Classe Peca
class Peca {
    // Atributos
    String nome;
    String movimento;
    String papel; // Para o Desafio Extra

    // Construtor
    public Peca(String nome, String movimento, String papel) {
        this.nome = nome;
        this.movimento = movimento;
        this.papel = papel;
    }

    // Método: mostrarMovimento()
    public void mostrarMovimento() {
        System.out.println("A peça " + nome + " se move: " + movimento + ".");
    }

    // Desafio Extra: Método descrever()
    public void descrever() {
        System.out.println("Papel da peça " + nome + ": " + papel);
    }
}

// Classe principal XADREZ
public class XADREZ {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Na classe principal (Xadrez), crie objetos para representar cada peça:
        Peca rei = new Peca("Rei", "Uma casa em qualquer direção", "É a peça mais importante. Se for capturado (xeque-mate), o jogo acaba.");
        Peca dama = new Peca("Dama", "Em qualquer direção (horizontal, vertical ou diagonal) e quantas casas quiser", "É a peça mais poderosa do jogo, combinando os movimentos da Torre e do Bispo.");
        Peca bispo = new Peca("Bispo", "Na diagonal, quantas casas quiser", "Move-se apenas em casas da mesma cor (branca ou preta) durante todo o jogo.");
        Peca cavalo = new Peca("Cavalo", "Em 'L' (duas casas em uma direção e uma casa perpendicular)", "É a única peça que pode pular outras peças. Seu movimento é único.");
        Peca torre = new Peca("Torre", "Na horizontal ou vertical, quantas casas quiser", "É uma peça forte, especialmente útil no final do jogo e para o roque.");
        Peca peao = new Peca("Peão", "Uma casa para frente (duas no primeiro movimento) e captura na diagonal", "É a peça mais numerosa e menos valiosa. Pode ser promovido a outra peça ao chegar ao final do tabuleiro.");

        Peca[] pecas = {rei, dama, bispo, cavalo, torre, peao};
        String[] nomesPecas = {"Rei", "Dama", "Bispo", "Cavalo", "Torre", "Peão"};

        System.out.println("--- As Peças do Xadrez em Ação ---");
        System.out.println("Escolha a peça que deseja ver o movimento:");
        for (int i = 0; i < nomesPecas.length; i++) {
            System.out.println((i + 1) + ". " + nomesPecas[i]);
        }
        System.out.print("Digite o número da peça: ");

        if (scanner.hasNextInt()) {
            int escolha = scanner.nextInt();
            if (escolha >= 1 && escolha <= pecas.length) {
                Peca pecaEscolhida = pecas[escolha - 1];
                System.out.println("\n--- Informações da Peça " + pecaEscolhida.nome + " ---");
                pecaEscolhida.mostrarMovimento();
                pecaEscolhida.descrever(); // Desafio Extra
            } else {
                System.out.println("Escolha inválida. Por favor, digite um número entre 1 e " + pecas.length + ".");
            }
        } else {
            System.out.println("Entrada inválida. Por favor, digite um número.");
        }

        scanner.close();
    }
}
