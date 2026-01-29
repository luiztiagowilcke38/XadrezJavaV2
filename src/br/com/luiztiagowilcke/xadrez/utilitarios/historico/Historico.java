package br.com.luiztiagowilcke.xadrez.utilitarios.historico;

import br.com.luiztiagowilcke.xadrez.ia.motor.MotorIA.Movimento;
import java.util.Stack;

public class Historico {

    private final Stack<Movimento> movimentos;

    public Historico() {
        this.movimentos = new Stack<>();
    }

    public void adicionarMovimento(Movimento mov) {
        movimentos.push(mov);
    }

    public Movimento desfazerUltimo() {
        if (!movimentos.isEmpty()) {
            return movimentos.pop();
        }
        return null;
    }

    public Stack<Movimento> getMovimentos() {
        return movimentos;
    }
}
