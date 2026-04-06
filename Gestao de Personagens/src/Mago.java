public class Mago extends Personagem{
    private int mana;
    private String tipoMagia;

    public Mago(String nome, int nivel, int mana, String tipoMagia) {
        super(nome, nivel);
        this.mana = mana;
        this.tipoMagia = tipoMagia;
    }

    public int getMana() {
        return mana;
    }

    public void setMana(int mana) {
        this.mana = mana;
    }

    public String getTipoMagia() {
        return tipoMagia;
    }

    public void setTipoMagia(String tipoMagia) {
        this.tipoMagia = tipoMagia;
    }

    @Override
    public void exibirInfo(){
        super.exibirInfo();
        System.out.println("Mana: "+mana);
        System.out.println("Tipo de Magia: "+tipoMagia);
    }

    @Override
    public void atacar(){
        super.atacar();
        System.out.println("Lançando magia...\n");
    }
}
