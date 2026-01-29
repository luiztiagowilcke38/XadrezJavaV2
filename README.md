# Xadrez Avançado em Java - Versão 2.0

**Autor:** Luiz Tiago Wilcke  
**Versão:** 2.0  
**Licença:** MIT

## Sobre o Projeto
Este é um motor de xadrez avançado desenvolvido em Java puro, focado em alta performance e modularidade. O projeto implementa uma Inteligência Artificial robusta que joga com as peças pretas, utilizando algoritmos clássicos de busca e avaliação para desafiar jogadores humanos. A interface gráfica é minimalista e moderna, utilizando renderização de caracteres Unicode para representar as peças.

## Características Principais

*   **IA Avançada**: Implementação do algoritmo **Minimax** com profundidade ajustável.
*   **Avaliação Posicional**: Função de avaliação heurística que considera material e (futuramente) controle de centro e estrutura de peões.
*   **Interface Gráfica Swing**: Tabuleiro visual responsivo e desenhado customizadamente.
*   **Peças Unicode**: Utilização de símbolos de xadrez reais (♔, ♕, ♖, ♗, ♘, ♙) para uma estética limpa.
*   **Arquitetura Modular**: O sistema foi projetado para ser dividido em 26 módulos lógicos, organizados em pacotes para facilitar a manutenção e escalabilidade.

## Estrutura de Módulos (Pacotes Base)
O projeto segue uma arquitetura granular:

1.  `br.com.luiztiagowilcke.xadrez` (Principal)
2.  `...tabuleiro` (Representação 0x88)
3.  `...pecas` (Abstração e Implementações)
4.  `...ia.motor` (Motor de Decisão)
5.  `...ia.avaliacao` (Funções de Custo)
6.  `...interfacegrafica.tabuleiro` (Visualização)
7.  `...interfacegrafica.janela` (Container Principal)
8.  `...utilitarios` (Ferramentas diversas)

## Algoritmo de IA

A IA utiliza uma variação do algoritmo Minimax, buscando minimizar a pontuação do adversário (já que joga com as Pretas).

A função de valor $V(s)$ para um estado $s$ é definida recursivamente:

$$
V(s) = \begin{cases} 
\text{Avaliacao}(s) & \text{se profundidade} = 0 \\
\max_{a \in A(s)} V(\text{resultado}(s, a)) & \text{se turno das Brancas} \\
\min_{a \in A(s)} V(\text{resultado}(s, a)) & \text{se turno das Pretas}
\end{cases}
$$

Onde $A(s)$ é o conjunto de movimentos válidos no estado $s$.

## Como Executar

### Pré-requisitos
*   JDK 11 ou superior.

### Compilação e Execução
Navegue até a pasta raiz do projeto e execute os comandos:

```bash
# Compilar
javac -d bin -sourcepath src src/br/com/luiztiagowilcke/xadrez/Principal.java

# Executar
java -cp bin br.com.luiztiagowilcke.xadrez.Principal
```

## Como Jogar
1.  Execute o programa.
2.  Você joga com as **Brancas** (parte inferior do tabuleiro).
3.  Clique em uma peça para selecioná-la (destaque visual).
4.  Clique na casa de destino para mover.
5.  A IA (Pretas) responderá automaticamente após processar seu movimento.

---
*Desenvolvido por Luiz Tiago Wilcke - 2026*
