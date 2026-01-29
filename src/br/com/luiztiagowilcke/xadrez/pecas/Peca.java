package br.com.luiztiagowilcke.xadrez.pecas;

import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import java.util.List;

/**
 * Classe abstrata que representa uma peça de xadrez genérica.
 */
public abstract class Peca {

    protected final Cor cor;
    protected final TipoPeca tipo;
    protected boolean jaMoveu;

    public Peca(Cor cor, TipoPeca tipo) {
        this.cor = cor;
        this.tipo = tipo;
        this.jaMoveu = false;
    }

    public Cor getCor() {
        return cor;
    }

    public TipoPeca getTipo() {
        return tipo;
    }

    public boolean jaMoveu() {
        return jaMoveu;
    }

    public void setJaMoveu(boolean jaMoveu) {
        this.jaMoveu = jaMoveu;
    }

    public boolean eInimiga(Peca outra) {
        return outra != null && outra.getCor() != this.cor;
    }

    /**
     * Calcula os movimentos pseudo-legais para esta peça.
     * 
     * @param tabuleiro O estado atual do tabuleiro.
     * @param posicao   A posição atual da peça (índice 0x88).
     * @return Lista de inteiros representando as casas de destino (índices 0x88).
     */
    public abstract List<Integer> calcularMovimentos(Tabuleiro tabuleiro, int posicao);
}
