package br.com.luiztiagowilcke.xadrez.pecas;

/**
 * Enumeração que representa as cores das peças e dos jogadores.
 */
public enum Cor {
    BRANCO,
    PRETO;

    /**
     * Retorna a cor oposta.
     * 
     * @return Cor oposta.
     */
    public Cor oposta() {
        return this == BRANCO ? PRETO : BRANCO;
    }
}
