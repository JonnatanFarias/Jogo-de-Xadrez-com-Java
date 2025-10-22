package mygame.xadrez.jonnatan;

public class Peca {
	// linha e coluna
	public static boolean dentro(int l, int c) {
		return  l >= 0 && l < 8 && c >= 0 && c < 8;
	}
}
