public class Guerreiro extends Personagem {
    private int forca;
    private String arma;

    public Guerreiro(String nome, int nivel, int forca, String arma) {
        super(nome, nivel);
        this.forca = forca;
        this.arma = arma;
    }

    public int getForca() {
        return forca;
    }

    public void setForca(int forca) {
        this.forca = forca;
    }

    public String getArma() {
        return arma;
    }

    public void setArma(String arma) {
        this.arma = arma;
    }

    @Override
    public void exibirInfo() {
        super.exibirInfo();
        System.out.println("Força: "+forca);
        System.out.println("Arma: "+arma);
    }

    @Override
    public void atacar(){
        super.atacar();
        System.out.println("Ataque com espada...\n");
    }
}
