package mygame.xadrez.jonnatan;
import java.util.Arrays;

public class Regras {

	 public static boolean movimentoValido(Tabuleiro tab, int li, int ci, int lf, int cf, boolean verificarXeque, boolean brancasJogando) {
	        String[][] t = tab.getMatriz();
	        String peca = t[li][ci];
	        String destino = t[lf][cf];
	        
	        // Impede capturar uma peça da mesma cor
	        if (!destino.equals(".") && (Character.isUpperCase(peca.charAt(0)) == Character.isUpperCase(destino.charAt(0))))
	            return false;
	        
	        // Verifica o movimento de acordo com o tipo da peça
	        boolean valido = switch (Character.toUpperCase(peca.charAt(0))) {
	            case 'P' -> moverPeao(t, li, ci, lf, cf);
	            case 'T' -> (li == lf || ci == cf) && caminhoLivre(t, li, ci, lf, cf);
	            case 'B' -> Math.abs(lf - li) == Math.abs(cf - ci) && caminhoLivre(t, li, ci, lf, cf);
	            case 'Q' -> ((li == lf || ci == cf) || Math.abs(lf - li) == Math.abs(cf - ci)) && caminhoLivre(t, li, ci, lf, cf);
	            case 'C' -> (Math.abs(lf - li) == 2 && Math.abs(cf - ci) == 1) || (Math.abs(lf - li) == 1 && Math.abs(cf - ci) == 2);
	            case 'K' -> Math.abs(lf - li) <= 1 && Math.abs(cf - ci) <= 1;
	            default -> false;
	        };

	        if (!valido) return false;
	        
	        // Se solicitado, verifica se o movimento deixa o rei em xeque
	        if (verificarXeque) {
	            String[][] copia = copiarTabuleiro(t);
	            copia[lf][cf] = copia[li][ci];
	            copia[li][ci] = ".";
	            if (estaEmXeque(copia, brancasJogando)) return false;
	        }

	        return true;
	    }
	 
		
		 // Verifica se o movimento de um peão é válido.
		 // Considera movimentos simples, duplos e capturas diagonais.
	    public static boolean moverPeao(String[][] t, int li, int ci, int lf, int cf) {
	        String p = t[li][ci];
	        boolean branco = Character.isUpperCase(p.charAt(0));
	        int dir = branco ? -1 : 1; // direção do movimento
	        int inicio = branco ? 6 : 1; // linha inicial do peão
	        
	        // Movimento simples ou duplo para frente
	        if (ci == cf && t[lf][cf].equals(".")) {
	            if (lf - li == dir) return true;
	            if (li == inicio && lf - li == 2 * dir && t[li + dir][ci].equals(".")) return true;
	        }
	        // Captura diagonal
	        if (Math.abs(cf - ci) == 1 && lf - li == dir && !t[lf][cf].equals(".")) return true;

	        return false;
	    }
	    
	    
		 // Verifica se o caminho entre duas posições está livre de peças.
		 // Usado por torre, bispo e rainha.
	    public static boolean caminhoLivre(String[][] t, int li, int ci, int lf, int cf) {
	        int dr = Integer.compare(lf, li);
	        int dc = Integer.compare(cf, ci);
	        int r = li + dr, c = ci + dc;
	        while (r != lf || c != cf) {
	            if (!t[r][c].equals(".")) return false;
	            r += dr;
	            c += dc;
	        }
	        return true;
	    }
	    
	    // Verifica se o rei de uma cor está em xeque.
	    public static boolean estaEmXeque(String[][] t, boolean branco) {
	        int reiL = -1, reiC = -1;
	        String alvo = branco ? "K" : "k";
	        
	        // Localiza o rei da cor indicada
	        for (int i = 0; i < 8; i++)
	            for (int j = 0; j < 8; j++)
	                if (t[i][j].equals(alvo)) {
	                    reiL = i;
	                    reiC = j;
	                }

	        if (reiL == -1) return false; // rei não encontrado (erro)
	        
	        // Verifica se alguma peça inimiga pode capturar o rei
	        for (int i = 0; i < 8; i++) {
	            for (int j = 0; j < 8; j++) {
	                String p = t[i][j];
	                if (p.equals(".")) continue;
	                if (Character.isUpperCase(p.charAt(0)) == branco) continue;
	                if (movimentoValidoTemp(t, i, j, reiL, reiC)) return true;
	            }
	        }
	        return false;
	    }

	    
		 // Verifica se um movimento é válido sem considerar xeque.
		 // Usado apenas para detectar ataques ao rei. 
	    public static boolean movimentoValidoTemp(String[][] t, int li, int ci, int lf, int cf) {
	        String p = t[li][ci];
	        String dest = t[lf][cf];
	        if (!dest.equals(".") && Character.isUpperCase(p.charAt(0)) == Character.isUpperCase(dest.charAt(0))) return false;

	        return switch (Character.toUpperCase(p.charAt(0))) {
	            case 'P' -> moverPeaoTemp(t, li, ci, lf, cf);
	            case 'T' -> (li == lf || ci == cf) && caminhoLivre(t, li, ci, lf, cf);
	            case 'B' -> Math.abs(lf - li) == Math.abs(cf - ci) && caminhoLivre(t, li, ci, lf, cf);
	            case 'Q' -> ((li == lf || ci == cf) || Math.abs(lf - li) == Math.abs(cf - ci)) && caminhoLivre(t, li, ci, lf, cf);
	            case 'C' -> (Math.abs(lf - li) == 2 && Math.abs(cf - ci) == 1) || (Math.abs(lf - li) == 1 && Math.abs(cf - ci) == 2);
	            case 'K' -> Math.abs(lf - li) <= 1 && Math.abs(cf - ci) <= 1;
	            default -> false;
	        };
	    }
	    
	    //Versão simplificada do movimento do peão, usada apenas para verificar ataques (sem avanço duplo).
	    public static boolean moverPeaoTemp(String[][] t, int li, int ci, int lf, int cf) {
	        String p = t[li][ci];
	        boolean branco = Character.isUpperCase(p.charAt(0));
	        int dir = branco ? -1 : 1;
	        
	        // Peão só ataca na diagonal
	        if (Math.abs(cf - ci) == 1 && lf - li == dir && !t[lf][cf].equals(".")) return true;
	        return false;
	    }
	    
	    
		 //Verifica se um jogador está em xeque-mate.
		// Retorna true se o rei está em xeque e não há nenhum movimento possível que o salve.
	    public static boolean estaEmXequeMate(Tabuleiro tab, boolean branco) {
	        String[][] t = tab.getMatriz();
	        if (!estaEmXeque(t, branco)) return false; // Se não está em xeque, não é xeque-mate
	        
	        // Testa todos os movimentos possíveis da cor do jogador
	        for (int i = 0; i < 8; i++) {
	            for (int j = 0; j < 8; j++) {
	                String p = t[i][j];
	                if (p.equals(".")) continue;
	                if (Character.isUpperCase(p.charAt(0)) != branco) continue;

	                for (int li = 0; li < 8; li++) {
	                    for (int ci = 0; ci < 8; ci++) {
	                    	
	                    	// Se existir algum movimento que tire o rei do xeque, não é xeque-mate
	                        if (movimentoValido(tab, i, j, li, ci, true, branco)) return false;
	                    }
	                }
	            }
	        }
	        return true;
	    }
	    
	    //Cria uma cópia do tabuleiro (usado para simular movimentos sem alterar o original).
	    public static String[][] copiarTabuleiro(String[][] t) {
	        String[][] copia = new String[8][8];
	        for (int i = 0; i < 8; i++) copia[i] = Arrays.copyOf(t[i], 8);
	        return copia;
	    }
}
