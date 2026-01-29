package br.com.luiztiagowilcke.xadrez.pecas;

import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import java.util.ArrayList;
import java.util.List;

public class Rei extends Peca {

    private static final int[] DESLOCAMENTOS = { -17, -16, -15, -1, 1, 15, 16, 17 };

    public Rei(Cor cor) {
        super(cor, TipoPeca.REI);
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
        // TODO: Roque
        return movimentos;
    }
}
