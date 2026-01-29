package br.com.luiztiagowilcke.xadrez.pecas;

import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import java.util.ArrayList;
import java.util.List;

public class Peao extends Peca {

    public Peao(Cor cor) {
        super(cor, TipoPeca.PEAO);
    }

    @Override
    public List<Integer> calcularMovimentos(Tabuleiro tabuleiro, int posicao) {
        List<Integer> movimentos = new ArrayList<>();
        int direcao = (cor == Cor.BRANCO) ? 16 : -16; // Brancos sobem (índice aumenta), Pretos descem (índice diminui)
        int inicioRow = (cor == Cor.BRANCO) ? 1 : 6;

        // Movimento simples frente
        int frente = posicao + direcao;
        if (Tabuleiro.casaValida(frente) && tabuleiro.getPeca(frente) == null) {
            movimentos.add(frente);

            // Movimento duplo inicial
            int row = posicao >>> 4; // obter a linha atual (0-7) na representação 0x88 (shift >> 4)
            // Nota: na representação 0x88, row 0 é indices 0-7, row 1 é 16-23, etc.
            // Para brancos, linha inicial é row 1 (indices 16-23).
            // Para pretos, linha inicial é row 6 (indices 96-103).

            if (row == inicioRow) {
                int frente2 = frente + direcao;
                if (Tabuleiro.casaValida(frente2) && tabuleiro.getPeca(frente2) == null) {
                    movimentos.add(frente2);
                }
            }
        }

        // Capturas
        int[] capturas = { direcao - 1, direcao + 1 };
        for (int cap : capturas) {
            int destino = posicao + cap;
            if (Tabuleiro.casaValida(destino)) {
                Peca alvo = tabuleiro.getPeca(destino);
                if (alvo != null && eInimiga(alvo)) {
                    movimentos.add(destino);
                }
                // TODO: En Passant
            }
        }

        return movimentos;
    }
}
