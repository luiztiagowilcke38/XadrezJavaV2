package br.com.luiztiagowilcke.xadrez.pecas;

/**
 * Enumeração que representa os tipos de peças de xadrez.
 * Contém o valor material base para avaliação.
 */
public enum TipoPeca {
    PEAO(100, "P", '♙', '♟'),
    CAVALO(320, "N", '♘', '♞'),
    BISPO(330, "B", '♗', '♝'),
    TORRE(500, "R", '♖', '♜'),
    RAINHA(900, "Q", '♕', '♛'),
    REI(20000, "K", '♔', '♚');

    private final int valor;
    private final String sigla;
    private final char simboloBranco;
    private final char simboloPreto;

    TipoPeca(int valor, String sigla, char simboloBranco, char simboloPreto) {
        this.valor = valor;
        this.sigla = sigla;
        this.simboloBranco = simboloBranco;
        this.simboloPreto = simboloPreto;
    }

    public int getValor() {
        return valor;
    }

    public String getSigla() {
        return sigla;
    }

    public char getSimbolo(br.com.luiztiagowilcke.xadrez.pecas.Cor cor) {
        return (cor == br.com.luiztiagowilcke.xadrez.pecas.Cor.BRANCO) ? simboloBranco : simboloPreto;
    }
}
