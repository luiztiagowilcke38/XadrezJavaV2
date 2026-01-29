package br.com.luiztiagowilcke.xadrez.ia.avaliacao;

import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import br.com.luiztiagowilcke.xadrez.pecas.Peca;
import br.com.luiztiagowilcke.xadrez.pecas.Cor;

public class Avaliacao {

    // Tabelas Peça-Quadrado (PST)
    // Valores simplificados para abertura/meio-jogo.
    // Espelhado para Pretas index = 127 - index (na lógica de avaliação)

    private static final int[] PEAO_PST = {
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            50, 50, 50, 50, 50, 50, 50, 50, 0, 0, 0, 0, 0, 0, 0, 0,
            10, 10, 20, 30, 30, 20, 10, 10, 0, 0, 0, 0, 0, 0, 0, 0,
            5, 5, 10, 25, 25, 10, 5, 5, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 20, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0,
            5, -5, -10, 0, 0, -10, -5, 5, 0, 0, 0, 0, 0, 0, 0, 0,
            5, 10, 10, -20, -20, 10, 10, 5, 0, 0, 0, 0, 0, 0, 0, 0,
            0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0
    };

    private static final int[] CAVALO_PST = {
            -50, -40, -30, -30, -30, -30, -40, -50, 0, 0, 0, 0, 0, 0, 0, 0,
            -40, -20, 0, 0, 0, 0, -20, -40, 0, 0, 0, 0, 0, 0, 0, 0,
            -30, 0, 10, 15, 15, 10, 0, -30, 0, 0, 0, 0, 0, 0, 0, 0,
            -30, 5, 15, 20, 20, 15, 5, -30, 0, 0, 0, 0, 0, 0, 0, 0,
            -30, 0, 15, 20, 20, 15, 0, -30, 0, 0, 0, 0, 0, 0, 0, 0,
            -30, 5, 10, 15, 15, 10, 5, -30, 0, 0, 0, 0, 0, 0, 0, 0,
            -40, -20, 0, 5, 5, 0, -20, -40, 0, 0, 0, 0, 0, 0, 0, 0,
            -50, -40, -30, -30, -30, -30, -40, -50, 0, 0, 0, 0, 0, 0, 0, 0
    };

    // Simplificado para outras peças por brevidade, focando no centro.

    public static int avaliar(Tabuleiro tabuleiro) {
        int pontuacao = 0;

        for (int i = 0; i < Tabuleiro.TAMANHO_ARRAY; i++) {
            if (Tabuleiro.casaValida(i)) {
                Peca peca = tabuleiro.getPeca(i);
                if (peca != null) {
                    int valorMaterial = peca.getTipo().getValor();
                    int valorPosicional = 0;

                    // PST Lookup simplificado
                    if (peca.getTipo() == br.com.luiztiagowilcke.xadrez.pecas.TipoPeca.PEAO) {
                        valorPosicional = getPstValor(PEAO_PST, i, peca.getCor());
                    } else if (peca.getTipo() == br.com.luiztiagowilcke.xadrez.pecas.TipoPeca.CAVALO) {
                        valorPosicional = getPstValor(CAVALO_PST, i, peca.getCor());
                    }

                    if (peca.getCor() == Cor.BRANCO) {
                        pontuacao += (valorMaterial + valorPosicional);
                    } else {
                        pontuacao -= (valorMaterial + valorPosicional);
                    }
                }
            }
        }

        return pontuacao;
    }

    private static int getPstValor(int[] pst, int index, Cor cor) {
        if (cor == Cor.BRANCO) {
            return pst[index];
        } else {
            return pst[index ^ 0x70];
        }
    }
}
