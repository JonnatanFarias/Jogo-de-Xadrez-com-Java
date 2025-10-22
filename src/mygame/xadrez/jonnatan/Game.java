package mygame.xadrez.jonnatan;
import java.util.Scanner;

public class Game {
	
	public static void main(String[] args) {
		
		// Instancia Class Tabuleiro
		Tabuleiro tabuleiro = new Tabuleiro();
		
		
		// instancia de classe para ler o teclado usando Scanner
		Scanner sc = new Scanner(System.in);
		
		
		// enquanto verdadeiro...rode o jogo
        while (true) {
            tabuleiro.mostrar();

            if (tabuleiro.estaEmXeque(tabuleiro.isBrancasJogando())) {
                if (tabuleiro.estaEmXequeMate(tabuleiro.isBrancasJogando())) {
                    System.out.println("XEQUE-MATE! " + (tabuleiro.isBrancasJogando() ? "Pretas" : "Brancas") + " venceram!");
                    break;
                } else {
                    System.out.println((tabuleiro.isBrancasJogando() ? "Brancas" : "Pretas") + " estão em XEQUE!");
                }
            }

            System.out.print((tabuleiro.isBrancasJogando() ? "Brancas" : "Pretas") + ", jogue (ex: e2e4 ou 'sair'): ");
            String entrada = sc.nextLine().trim().toLowerCase();
            if (entrada.equals("sair")) break;

            if (entrada.length() != 4) {
                System.out.println("Formato inválido. Use ex: e2e4");
                continue;
            }

            int ci = entrada.charAt(0) - 'a';
            int li = 8 - Character.getNumericValue(entrada.charAt(1));
            int cf = entrada.charAt(2) - 'a';
            int lf = 8 - Character.getNumericValue(entrada.charAt(3));

            if (!tabuleiro.mover(li, ci, lf, cf)) {
                System.out.println("Movimento inválido!");
                continue;
            }

            tabuleiro.trocarTurno();
        }

        sc.close();
    }

}
