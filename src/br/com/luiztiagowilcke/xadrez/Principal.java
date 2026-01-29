package br.com.luiztiagowilcke.xadrez;

import br.com.luiztiagowilcke.xadrez.interfacegrafica.janela.JanelaPrincipal;
import javax.swing.SwingUtilities;

/**
 * Classe principal do Jogo de Xadrez Avançado.
 * Responsável por iniciar a aplicação e a interface gráfica.
 * 
 * @author Luiz Tiago Wilcke
 */
public class Principal {

    public static void main(String[] args) {
        // Inicializa a interface gráfica na Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            JanelaPrincipal janela = new JanelaPrincipal();
            janela.exibir();
        });
    }
}
