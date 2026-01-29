package br.com.luiztiagowilcke.xadrez.interfacegrafica.tabuleiro;

import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import br.com.luiztiagowilcke.xadrez.pecas.Peca;
import br.com.luiztiagowilcke.xadrez.pecas.Cor;
import br.com.luiztiagowilcke.xadrez.interfacegrafica.tabuleiro.Destaques;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class TabuleiroVisual extends JPanel {

    private final Tabuleiro tabuleiro;
    private static final int TAMANHO_CASA = 80;
    private static final Color COR_CLARA = new Color(233, 236, 209); // Bege esverdeado claro
    private static final Color COR_ESCURA = new Color(119, 153, 84); // Verde clássico de xadrez
    private static final Font FONTE_PECAS = new Font("SansSerif", Font.PLAIN, 60);

    private java.util.List<Integer> movimentosValidos = new java.util.ArrayList<>();

    private int pecaSelecionadaIndex = -1;

    public TabuleiroVisual(Tabuleiro tabuleiro) {
        this.tabuleiro = tabuleiro;
        this.tabuleiro.setupInicial(); // Inicializa o tabuleiro ao criar

        setPreferredSize(new java.awt.Dimension(TAMANHO_CASA * 8, TAMANHO_CASA * 8));
        addMouseListener(new MouseListenerImpl());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                // Desenha o quadrado
                boolean isClara = (row + col) % 2 == 0;
                g2d.setColor(isClara ? COR_CLARA : COR_ESCURA);
                g2d.fillRect(col * TAMANHO_CASA, row * TAMANHO_CASA, TAMANHO_CASA, TAMANHO_CASA);

                // Converter para 0x88 (Visual: row 0 = rank 8, row 7 = rank 1)
                // Index: (7-row)*16 + col
                int index = (7 - row) * 16 + col;

                // Destaque de seleção
                if (index == pecaSelecionadaIndex) {
                    g2d.setColor(Destaques.SELECAO);
                    g2d.fillRect(col * TAMANHO_CASA, row * TAMANHO_CASA, TAMANHO_CASA, TAMANHO_CASA);
                }

                // INDICADOR DE MOVIMENTO (Bolinha Vermelha)
                if (movimentosValidos.contains(index)) {
                    g2d.setColor(Destaques.INDICADOR_MOVIMENTO);
                    int diametro = 20;
                    int x = col * TAMANHO_CASA + (TAMANHO_CASA - diametro) / 2;
                    int y = row * TAMANHO_CASA + (TAMANHO_CASA - diametro) / 2;
                    g2d.fillOval(x, y, diametro, diametro);
                }

                Peca peca = tabuleiro.getPeca(index);
                if (peca != null) {
                    g2d.setFont(FONTE_PECAS);
                    g2d.setColor(peca.getCor() == Cor.BRANCO ? Color.WHITE : Color.BLACK);

                    // Ajuste fino para centralizar o caractere unicode
                    String simbolo = String.valueOf(peca.getTipo().getSimbolo(peca.getCor()));

                    // Desenhar sombra/contorno para visibilidade
                    if (peca.getCor() == Cor.BRANCO) {
                        g2d.setColor(Color.BLACK);
                        // Desenha o contorno (offsets)
                        g2d.drawString(simbolo, col * TAMANHO_CASA + 14, row * TAMANHO_CASA + 64);
                        g2d.drawString(simbolo, col * TAMANHO_CASA + 14, row * TAMANHO_CASA + 66);
                        g2d.drawString(simbolo, col * TAMANHO_CASA + 16, row * TAMANHO_CASA + 64);
                        g2d.drawString(simbolo, col * TAMANHO_CASA + 16, row * TAMANHO_CASA + 66);

                        g2d.setColor(Color.WHITE); // Preenchimento branco
                        g2d.drawString(simbolo, col * TAMANHO_CASA + 15, row * TAMANHO_CASA + 65);
                    } else {
                        g2d.setColor(Color.BLACK);
                        g2d.drawString(simbolo, col * TAMANHO_CASA + 15, row * TAMANHO_CASA + 65);
                    }
                }
            }
        }
    }

    private class MouseListenerImpl extends MouseAdapter {
        @Override
        public void mousePressed(MouseEvent e) {
            if (tabuleiro.getLadoParaMover() != Cor.BRANCO)
                return; // Só permite jogar com as brancas por enquanto

            int col = e.getX() / TAMANHO_CASA;
            int row = e.getY() / TAMANHO_CASA;

            // Converter para 0x88 (Visual: row 0 = rank 8, row 7 = rank 1)
            // Index: (7-row)*16 + col
            int index = (7 - row) * 16 + col;

            if (pecaSelecionadaIndex == -1) {
                // Selecionar
                Peca p = tabuleiro.getPeca(index);
                if (p != null && p.getCor() == tabuleiro.getLadoParaMover()) {
                    pecaSelecionadaIndex = index;
                    // Calcular movimentos válidos
                    movimentosValidos = p.calcularMovimentos(tabuleiro, index);
                    repaint();
                }
            } else {
                // Mover ou Trocar seleção
                Peca p = tabuleiro.getPeca(index);
                if (p != null && p.getCor() == tabuleiro.getLadoParaMover()) {
                    pecaSelecionadaIndex = index;
                    movimentosValidos = p.calcularMovimentos(tabuleiro, index);
                    repaint();
                } else {
                    // Tentar mover
                    if (movimentosValidos.contains(index)) {
                        Peca selecionada = tabuleiro.getPeca(pecaSelecionadaIndex);

                        // Executar movimento
                        tabuleiro.removerPeca(pecaSelecionadaIndex);
                        tabuleiro.colocarPeca(selecionada, index);
                        selecionada.setJaMoveu(true);
                        pecaSelecionadaIndex = -1;
                        movimentosValidos.clear();
                        tabuleiro.trocarTurno();
                        repaint();

                        // Acionar IA em uma thread separada para não travar a GUI
                        new Thread(() -> {
                            try {
                                Thread.sleep(100); // Pequeno delay visual
                            } catch (InterruptedException ex) {
                            }

                            br.com.luiztiagowilcke.xadrez.ia.motor.MotorIA ai = new br.com.luiztiagowilcke.xadrez.ia.motor.MotorIA();
                            br.com.luiztiagowilcke.xadrez.ia.motor.MotorIA.Movimento melhorMovimento = ai
                                    .getMelhorMovimento(tabuleiro);

                            if (melhorMovimento != null) {
                                Peca pecaIA = tabuleiro.removerPeca(melhorMovimento.origem);
                                tabuleiro.removerPeca(melhorMovimento.destino); // Captura se houver
                                tabuleiro.colocarPeca(pecaIA, melhorMovimento.destino);
                                pecaIA.setJaMoveu(true);
                                tabuleiro.trocarTurno();

                                java.awt.EventQueue.invokeLater(() -> repaint());
                            } else {
                                System.out.println("IA sem movimentos (Mate ou Afogamento?)");
                            }
                        }).start();

                    } else {
                        pecaSelecionadaIndex = -1;
}
