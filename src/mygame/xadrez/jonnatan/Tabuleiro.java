package mygame.xadrez.jonnatan;
import java.util.Arrays;

public class Tabuleiro {
	
	
	private  String[][] matriz = new String[8][8];
	private boolean brancasJogando = true; // brancas iniciam = true | pretas = false
	
	// Inicializando tabuleiro
	public Tabuleiro() {
		inicializar();
	}
	
	// método para determinar que as brancas jogam primeiro
	public boolean isBrancasJogando() {
		return brancasJogando;
	}
	
	// método para trocar o turno
	public void trocarTurno() {
		brancasJogando = !brancasJogando;	
	}
	
	// método para inicialização do tabuleiro
	public void inicializar() {
		// peças pretas
		matriz[0] = new String[] {"t", "c", "b", "q", "k", "b", "c", "t"};
		matriz[1] = new String[] {"p", "p", "p", "p", "p", "p", "p", "p"};
		
		for(int i = 2; i < 6; i++)Arrays.fill(matriz[i], ".");
		
		 // peças brancas
        matriz[6] = new String[]{"P", "P", "P", "P", "P", "P", "P", "P"};
        matriz[7] = new String[]{"T", "C", "B", "Q", "K", "B", "C", "T"};
	}
	
	
	// metodo para mostrar o tabuleiro na tela
	public void mostrar() {
		System.out.println("\n  a b c d e f g h");
        for (int i = 0; i < 8; i++) {
            System.out.print((8 - i) + " ");
            for (int j = 0; j < 8; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(8 - i);
        }
        System.out.println("  a b c d e f g h\n");
	}
	
	
	// método para o movimento das peças (li = linha inicial / ci = coluna inicial) 
	// (lf = linha final / cf= coluna final)
	public boolean mover(int li, int ci, int lf, int cf) {
		
		if(!Peca.dentro(li, ci) || !Peca.dentro(lf, cf))  return false;
		
		String peca = matriz[li][ci];
		
		if(peca.equals("."))return false;
		if(brancasJogando && !Character.isUpperCase(peca.charAt(0))) return false;
		if (!brancasJogando && Character.isUpperCase(peca.charAt(0))) return false;

        if (!Regras.movimentoValido(this, li, ci, lf, cf, true, brancasJogando)) return false;
        
        // matriz linha final e coluna final com a matriz linha inicial e coluna inicial
        matriz[lf][cf] = matriz[li][ci];
        
        //matriz linha inicial e coluna final com os espaços vazios preenchidos com caractere "."
        matriz[li][ci] = ".";
        
        // promoção de peão
        if (Character.toUpperCase(matriz[lf][cf].charAt(0)) == 'P') {
        	// peças pretas está em lowerCase e peças brancas está em upperCase
            if (lf == 0 && Character.isUpperCase(matriz[lf][cf].charAt(0))) matriz[lf][cf] = "Q";
            if (lf == 7 && Character.isLowerCase(matriz[lf][cf].charAt(0))) matriz[lf][cf] = "q";
        }

        return true;
	}
		// metodo que verificar se está em xeque
	 	public boolean estaEmXeque(boolean branco) {
	        return Regras.estaEmXeque(matriz, branco);
	    }
	 	
	 	// metodo que verificar se está em xeque Mate
	    public boolean estaEmXequeMate(boolean branco) {
	        return Regras.estaEmXequeMate(this, branco);
	    }

	    public String[][] getMatriz() {
	        return matriz;
	    }
	    
	    public void setMatriz(String[][] nova) {
	        for (int i = 0; i < 8; i++) matriz[i] = Arrays.copyOf(nova[i], 8);
	    }
	
}
