package br.com.luiztiagowilcke.xadrez.ia.motor;

import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import br.com.luiztiagowilcke.xadrez.ia.avaliacao.Avaliacao;
import br.com.luiztiagowilcke.xadrez.pecas.Cor;
import br.com.luiztiagowilcke.xadrez.pecas.Peca;
import java.util.List;

public class MotorIA {

    private static final int MAX_DEPTH = 3;

    public static class Movimento {
        public int origem;
        public int destino;
        public int pontuacao;

        public Movimento(int origem, int destino) {
            this.origem = origem;
            this.destino = destino;
        }
    }

    public Movimento getMelhorMovimento(Tabuleiro tabuleiro) {
        long inicio = System.currentTimeMillis();

        // 1. Tentar Livro de Aberturas
        br.com.luiztiagowilcke.xadrez.ia.livro.LivroAberturas livro = new br.com.luiztiagowilcke.xadrez.ia.livro.LivroAberturas();
        Movimento movLivro = livro.getMovimento(tabuleiro);
        if (movLivro != null) {
            return movLivro;
        }

        // Estamos jogando com PRETAS, queremos MINIMIZAR a avaliação.
        int melhorScore = Integer.MAX_VALUE;
        Movimento melhorMovimento = null;

        for (int i = 0; i < Tabuleiro.TAMANHO_ARRAY; i++) {
            if (Tabuleiro.casaValida(i)) {
                Peca p = tabuleiro.getPeca(i);
                if (p != null && p.getCor() == Cor.PRETO) {
                    List<Integer> destinos = p.calcularMovimentos(tabuleiro, i);
                    for (int dest : destinos) {
                        Peca capturada = tabuleiro.removerPeca(dest);
                        Peca movendo = tabuleiro.removerPeca(i);
                        tabuleiro.colocarPeca(movendo, dest);

                        // Chama minimax. Próximo a jogar é BRANCO (isMaximizing = true)
                        int score = minimax(tabuleiro, MAX_DEPTH - 1, true, Integer.MIN_VALUE, Integer.MAX_VALUE);

                        tabuleiro.removerPeca(dest);
                        tabuleiro.colocarPeca(movendo, i);
                        if (capturada != null) {
                            tabuleiro.colocarPeca(capturada, dest);
                        }

                        if (score < melhorScore) {
                            melhorScore = score;
                            melhorMovimento = new Movimento(i, dest);
                            melhorMovimento.pontuacao = score;
                        }
                    }
                }
            }
        }

        System.out.println("IA pensou por " + (System.currentTimeMillis() - inicio) + "ms. Score: " + melhorScore);
        return melhorMovimento;
    }

    // Minimax: isMaximizing = true (Brancas), false (Pretas)
    private int minimax(Tabuleiro tabuleiro, int depth, boolean isMaximizing, int alpha, int beta) {
        if (depth == 0) {
            return Avaliacao.avaliar(tabuleiro);
        }

        if (isMaximizing) { // Vez das Brancas (Maximizar)
            int maxEval = Integer.MIN_VALUE;
            for (int i = 0; i < Tabuleiro.TAMANHO_ARRAY; i++) {
                if (Tabuleiro.casaValida(i)) {
                    Peca p = tabuleiro.getPeca(i);
                    if (p != null && p.getCor() == Cor.BRANCO) {
                        List<Integer> destinos = p.calcularMovimentos(tabuleiro, i);
                        for (int dest : destinos) {
                            Peca capturada = tabuleiro.removerPeca(dest);
                            Peca movendo = tabuleiro.removerPeca(i);
                            tabuleiro.colocarPeca(movendo, dest);

                            int eval = minimax(tabuleiro, depth - 1, false, alpha, beta);

                            tabuleiro.removerPeca(dest);
                            tabuleiro.colocarPeca(movendo, i);
                            if (capturada != null)
                                tabuleiro.colocarPeca(capturada, dest);

                            if (eval > maxEval)
                                maxEval = eval;
                            if (eval > alpha)
                                alpha = eval;
                            if (beta <= alpha)
                                break;
                        }
                    }
                }
            }
            // Se não achou maxEval (sem movimentos), checar mate/afogamento. Por enquanto
            // retorna valor baixo.
            return maxEval == Integer.MIN_VALUE ? -50000 : maxEval;

        } else { // Vez das Pretas (Minimizar)
            int minEval = Integer.MAX_VALUE;
            for (int i = 0; i < Tabuleiro.TAMANHO_ARRAY; i++) {
                if (Tabuleiro.casaValida(i)) {
                    Peca p = tabuleiro.getPeca(i);
                    if (p != null && p.getCor() == Cor.PRETO) {
                        List<Integer> destinos = p.calcularMovimentos(tabuleiro, i);
                        for (int dest : destinos) {
                            Peca capturada = tabuleiro.removerPeca(dest);
                            Peca movendo = tabuleiro.removerPeca(i);
                            tabuleiro.colocarPeca(movendo, dest);

                            int eval = minimax(tabuleiro, depth - 1, true, alpha, beta);

                            tabuleiro.removerPeca(dest);
                            tabuleiro.colocarPeca(movendo, i);
                            if (capturada != null)
                                tabuleiro.colocarPeca(capturada, dest);

                            if (eval < minEval)
                                minEval = eval;
                            if (eval < beta)
                                beta = eval;
                            if (beta <= alpha)
                                break;
                        }
                    }
                }
            }
            return minEval == Integer.MAX_VALUE ? 50000 : minEval;
        }
    }
}
