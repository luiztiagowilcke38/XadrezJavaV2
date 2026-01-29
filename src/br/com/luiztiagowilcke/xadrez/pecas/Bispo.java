package br.com.luiztiagowilcke.xadrez.pecas;

import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import java.util.ArrayList;
import java.util.List;

public class Bispo extends Peca {

    private static final int[] DESLOCAMENTOS = { -17, -15, 15, 17 };

    public Bispo(Cor cor) {
        super(cor, TipoPeca.BISPO);
    }

    @Override
    public List<Integer> calcularMovimentos(Tabuleiro tabuleiro, int posicao) {
        List<Integer> movimentos = new ArrayList<>();

        for (int deslocamento : DESLOCAMENTOS) {
            int destino = posicao + deslocamento;

            while (Tabuleiro.casaValida(destino)) {
                Peca pecaNoDestino = tabuleiro.getPeca(destino);

                if (pecaNoDestino == null) {
                    movimentos.add(destino);
                } else {
                    if (eInimiga(pecaNoDestino)) {
                        movimentos.add(destino);
                    }
                    break;
                }
                destino += deslocamento;
            }
        }
        return movimentos;
    }
}
