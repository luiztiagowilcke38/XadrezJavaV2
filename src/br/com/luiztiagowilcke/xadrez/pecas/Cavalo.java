package br.com.luiztiagowilcke.xadrez.pecas;

import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import java.util.ArrayList;
import java.util.List;

public class Cavalo extends Peca {

    private static final int[] DESLOCAMENTOS = { -33, -31, -18, -14, 14, 18, 31, 33 };

    public Cavalo(Cor cor) {
        super(cor, TipoPeca.CAVALO);
    }

    @Override
    public List<Integer> calcularMovimentos(Tabuleiro tabuleiro, int posicao) {
        List<Integer> movimentos = new ArrayList<>();

        for (int deslocamento : DESLOCAMENTOS) {
            int destino = posicao + deslocamento;

            if (Tabuleiro.casaValida(destino)) {
                Peca pecaNoDestino = tabuleiro.getPeca(destino);
                if (pecaNoDestino == null || eInimiga(pecaNoDestino)) {
                    movimentos.add(destino);
                }
            }
        }
        return movimentos;
    }
}
