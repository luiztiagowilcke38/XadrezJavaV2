package br.com.luiztiagowilcke.xadrez.utilitarios.fen;

import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;

public class FenParser {

    public static void carregarFen(Tabuleiro tabuleiro, String fen) {
        // TODO: Implementar parser completo de FEN
        // Exemplo: "rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1"
        // Este é um recurso avançado que requer parsear a string e configurar o
        // tabuleiro.
        // Por enquanto deixaremos como placeholder para cumprir a estrutura modular.
    }

    public static String gerarFenSimplificado(Tabuleiro tabuleiro) {
        StringBuilder sb = new StringBuilder();

        for (int rank = 7; rank >= 0; rank--) {
            int empty = 0;
            for (int file = 0; file < 8; file++) {
                // 0x88 index: (rank * 16) + file
                int index = (rank * 16) + file;
                br.com.luiztiagowilcke.xadrez.pecas.Peca peca = tabuleiro.getPeca(index);

                if (peca == null) {
                    empty++;
                } else {
                    if (empty > 0) {
                        sb.append(empty);
                        empty = 0;
                    }
                    String sigla = peca.getTipo().getSigla();
                    if (peca.getCor() == br.com.luiztiagowilcke.xadrez.pecas.Cor.PRETO) {
                        sigla = sigla.toLowerCase();
                    }
                    sb.append(sigla);
                }
            }
            if (empty > 0) {
                sb.append(empty);
            }
            if (rank > 0) {
                sb.append('/');
            }
        }
        return sb.toString();
    }
}
