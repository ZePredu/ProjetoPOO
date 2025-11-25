package core;

public class Carta {
    private String nome;
    private int nivel;
    private int elixir;
    private Tipo tipo;
    private Raridade raridade;
    private String imagem;
    private int dano;
    private int danoPs;
    private int pontosDeVida;
    private Alvos alvos;
    private Velocidade velocidade;
    private int velocidadeDoImpacto;
    private Alcance alcance;
    private String decksInfo = "";

    //Métodos Getters

    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    public int getElixir() {
        return elixir;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public Raridade getRaridade() {
        return raridade;
    }

    public String getImagem() {
        return imagem;
    }

    public int getDano() {
        return dano;
    }

    public int getDanoPs() {
        return danoPs;
    }

    public int getPontosDeVida() {
        return pontosDeVida;
    }

    public Velocidade getVelocidade() {
        return velocidade;
    }

    public int getVelocidadeDoImpacto() {
        return velocidadeDoImpacto;
    }

    public Alvos getAlvos() {
        return alvos;
    }

    public Alcance getAlcance() {
        return alcance;
    }

    public String getDecksInfo() {
        return decksInfo;
    }


    //Métodos Setters

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAlvos(Alvos alvos) {
        this.alvos = alvos;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }

    public void setDanoPs(int danoPs) {
        this.danoPs = danoPs;
    }

    public void setElixir(int elixir) {
        if(elixir > 0 && elixir <= 10 ) {
            this.elixir = elixir;
        }
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void setPontosDeVida(int pontosDeVida) {
        this.pontosDeVida = pontosDeVida;
    }

    public void setRaridade(Raridade raridade) {
        this.raridade = raridade;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    public void setVelocidade(Velocidade velocidade) {
        this.velocidade = velocidade;
    }

    public void setVelocidadeDoImpacto(int velocidadeDoImpacto) {
        this.velocidadeDoImpacto = velocidadeDoImpacto;
    }

    public void setAlcance(Alcance alcance) {
        this.alcance = alcance;
    }

    public void setDecksInfo(String decksInfo) {
        this.decksInfo = decksInfo;
    }

    //Construtores
    public Carta() {

    }

    public Carta(String nome, int nivel, int elixir, Tipo tipo, Raridade raridade, String imagem,
                 int dano, int danoPs, int pontosDeVida, Alvos alvos, Velocidade velocidade, int velocidadeDoImpacto, Alcance alcance) {
        this.nome = nome;
        this.nivel = nivel;
        this.elixir = elixir;
        this.tipo = tipo;
        this.raridade = raridade;
        this.imagem = imagem;
        this.dano = dano;
        this.danoPs = danoPs;
        this.pontosDeVida = pontosDeVida;
        this.alvos = alvos;
        this.velocidade = velocidade;
        this.velocidadeDoImpacto = velocidadeDoImpacto;
        this.alcance = alcance;
    }
}
