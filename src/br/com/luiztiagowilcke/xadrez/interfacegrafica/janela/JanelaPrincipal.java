package br.com.luiztiagowilcke.xadrez.interfacegrafica.janela;

import br.com.luiztiagowilcke.xadrez.interfacegrafica.tabuleiro.TabuleiroVisual;
import br.com.luiztiagowilcke.xadrez.tabuleiro.Tabuleiro;
import javax.swing.JFrame;
import javax.swing.WindowConstants;
import java.awt.BorderLayout;

/**
 * Janela principal da aplicação.
 */
public class JanelaPrincipal extends JFrame {

    public JanelaPrincipal() {
        super("Xadrez Avançado - Luiz Tiago Wilcke");
        configurarJanela();
    }

    private void configurarJanela() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setResizable(false);
        setLayout(new BorderLayout());

        // Inicializar Tabuleiro e Visualização
        Tabuleiro tabuleiro = new Tabuleiro();
        TabuleiroVisual tabuleiroVisual = new TabuleiroVisual(tabuleiro);

        add(tabuleiroVisual, BorderLayout.CENTER);

        pack(); // Ajusta o tamanho da janela ao conteúdo (TabuleiroVisual)
        setLocationRelativeTo(null); // Centraliza na tela
    }

    public void exibir() {
        setVisible(true);
    }
}
