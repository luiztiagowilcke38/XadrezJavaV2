package br.com.luiztiagowilcke.xadrez.tabuleiro;

import br.com.luiztiagowilcke.xadrez.pecas.Peca;
import br.com.luiztiagowilcke.xadrez.pecas.Cor;

/**
 * Representa o tabuleiro de xadrez usando a representação 0x88.
 * Esta representação usa um array de tamanho 128.
 * O tabuleiro real ocupa os índices onde (i & 0x88) == 0.
 */
public class Tabuleiro {

    public static final int TAMANHO_ARRAY = 128;
    private final Peca[] casas;
    private Cor ladoParaMover;

    public Tabuleiro() {
        this.casas = new Peca[TAMANHO_ARRAY];
        this.ladoParaMover = Cor.BRANCO;
    }

    public void colocarPeca(Peca peca, int indice) {
        if (casaValida(indice)) {
            casas[indice] = peca;
        }
    }

    public Peca getPeca(int indice) {
        if (casaValida(indice)) {
            return casas[indice];
        }
        return null;
    }

    public Peca removerPeca(int indice) {
        if (casaValida(indice)) {
            Peca p = casas[indice];
            casas[indice] = null;
            return p;
        }
        return null;
    }

    /**
     * Verifica se o índice representa uma casa válida no tabuleiro.
     * Na representação 0x88, uma casa é válida se (i & 0x88) == 0.
     */
    public static boolean casaValida(int indice) {
        return (indice & 0x88) == 0;
    }

    public Cor getLadoParaMover() {
        return ladoParaMover;
    }

    public void trocarTurno() {
        ladoParaMover = ladoParaMover.oposta();
    }

    public void setupInicial() {
        // Limpar tabuleiro
        for (int i = 0; i < TAMANHO_ARRAY; i++) {
            casas[i] = null;
        }

        // Peões
        for (int i = 0; i < 8; i++) {
            colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Peao(Cor.BRANCO), i + 16); // Linha 1 (índices 16-23)
            colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Peao(Cor.PRETO), i + 96); // Linha 6 (índices 96-103)
        }

        // Peças Maiores Brancas
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Torre(Cor.BRANCO), 0);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Cavalo(Cor.BRANCO), 1);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Bispo(Cor.BRANCO), 2);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Rainha(Cor.BRANCO), 3);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Rei(Cor.BRANCO), 4);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Bispo(Cor.BRANCO), 5);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Cavalo(Cor.BRANCO), 6);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Torre(Cor.BRANCO), 7);

        // Peças Maiores Pretas
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Torre(Cor.PRETO), 112);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Cavalo(Cor.PRETO), 113);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Bispo(Cor.PRETO), 114);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Rainha(Cor.PRETO), 115);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Rei(Cor.PRETO), 116);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Bispo(Cor.PRETO), 117);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Cavalo(Cor.PRETO), 118);
        colocarPeca(new br.com.luiztiagowilcke.xadrez.pecas.Torre(Cor.PRETO), 119);

        ladoParaMover = Cor.BRANCO;
    }
}
