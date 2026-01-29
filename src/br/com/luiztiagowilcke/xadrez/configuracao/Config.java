package br.com.luiztiagowilcke.xadrez.configuracao;

public class Config {

    private static Config instance;
    private int dificuldadeIA;
    private boolean sonsHabilitados;

    private Config() {
        // Padrões
        dificuldadeIA = 3;
        sonsHabilitados = true;
    }

    public static synchronized Config getInstance() {
        if (instance == null) {
            instance = new Config();
        }
        return instance;
    }

    public int getDificuldadeIA() {
        return dificuldadeIA;
    }

    public void setDificuldadeIA(int dificuldadeIA) {
        this.dificuldadeIA = dificuldadeIA;
    }

    public boolean isSonsHabilitados() {
        return sonsHabilitados;
    }

    public void setSonsHabilitados(boolean sonsHabilitados) {
        this.sonsHabilitados = sonsHabilitados;
    }
}
