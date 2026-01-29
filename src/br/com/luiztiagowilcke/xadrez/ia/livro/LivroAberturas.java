package br.com.luiztiagowilcke.xadrez.ia.livro;

import br.com.luiztiagowilcke.xadrez.ia.motor.MotorIA.Movimento;
import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import br.com.luiztiagowilcke.xadrez.utilitarios.fen.FenParser;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

public class LivroAberturas {

    // Mapa: FEN Simplificado (apenas posições das peças) -> Lista de Movimentos
    // Candidatos
    private final Map<String, List<Movimento>> livro;
    private final Random random;

    public LivroAberturas() {
        this.livro = new HashMap<>();
        this.random = new Random();
        carregarAberturas();
    }

    private void adicionarLinha(String fen, int origem, int destino) {
        livro.computeIfAbsent(fen, k -> new ArrayList<>()).add(new Movimento(origem, destino));
    }

    private void carregarAberturas() {
        // --- 1. e4 (Peão Rei) ---
        // Posição após 1. e4
        // FEN: rnbqkbnr/pppppppp/8/8/4P3/8/PPPP1PPP/RNBQKBNR
        String fenE4 = "rnbqkbnr/pppppppp/8/8/4P3/8/PPPP1PPP/RNBQKBNR";
        // Respostas Pretas:
        adicionarLinha(fenE4, 98, 66); // c5 (Siciliana)
        adicionarLinha(fenE4, 100, 68); // e5 (Abertura Aberta)
        adicionarLinha(fenE4, 100, 84); // e6 (Francesa)
        adicionarLinha(fenE4, 98, 82); // c6 (Caro-Kann)

        // --- Siciliana (1. e4 c5) ---
        // Se brancas jogarem 2. Nf3 (usual)
        // FEN: rnbqkbnr/pp1ppppp/8/2p5/4P3/5N2/PPPP1PPP/RNBQKB1R
        String fenSicilianaNf3 = "rnbqkbnr/pp1ppppp/8/2p5/4P3/5N2/PPPP1PPP/RNBQKB1R";
        adicionarLinha(fenSicilianaNf3, 100, 84); // ... e6
        adicionarLinha(fenSicilianaNf3, 99, 83); // ... d6
        adicionarLinha(fenSicilianaNf3, 113, 82); // ... Nc6

        // --- 1. d4 (Peão Dama) ---
        // FEN: rnbqkbnr/pppppppp/8/8/3P4/8/PPP1PPPP/RNBQKBNR
        String fenD4 = "rnbqkbnr/pppppppp/8/8/3P4/8/PPP1PPPP/RNBQKBNR";
        adicionarLinha(fenD4, 118, 85); // Nf6 (Índia do Rei/Nimzo)
        adicionarLinha(fenD4, 99, 67); // d5 (Gambito da Dama Recusado/Aceito)
        adicionarLinha(fenD4, 102, 70); // f5 (Holandesa)

        // --- Índia do Rei (1. d4 Nf6 2. c4 g6) ---
        // Assumindo 2. c4
        // FEN: rnbqkb1r/pppppppp/5n2/8/2PP4/8/PP2PPPP/RNBQKBNR
        String fenIndia = "rnbqkb1r/pppppppp/5n2/8/2PP4/8/PP2PPPP/RNBQKBNR";
        adicionarLinha(fenIndia, 102, 86); // g6
        adicionarLinha(fenIndia, 100, 84); // e6
    }

    public Movimento getMovimento(Tabuleiro tabuleiro) {
        String fen = FenParser.gerarFenSimplificado(tabuleiro);
        // System.out.println("Consultando Livro para FEN: " + fen); // Debug

        List<Movimento> candidatos = livro.get(fen);
        if (candidatos != null && !candidatos.isEmpty()) {
            System.out.println("Livro: Encontrados " + candidatos.size() + " movimentos para esta posição.");
            return candidatos.get(random.nextInt(candidatos.size()));
        }

        return null;
    }
}
