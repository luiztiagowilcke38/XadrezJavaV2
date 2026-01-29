package br.com.luiztiagowilcke.xadrez.pecas;

import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import java.util.ArrayList;
import java.util.List;

public class Torre extends Peca {

    private static final int[] DESLOCAMENTOS = { -16, -1, 1, 16 }; // Cima, Esquerda, Direita, Baixo

    public Torre(Cor cor) {
        super(cor, TipoPeca.TORRE);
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
                    break; // Bloqueado por uma peça (amiga ou inimiga)
                }
                destino += deslocamento;
            }
        }
        return movimentos;
    }
}
