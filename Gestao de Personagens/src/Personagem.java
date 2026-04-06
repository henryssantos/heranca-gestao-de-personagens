public class Personagem {
    private String nome;
    private int nivel;

    public Personagem(){}

    public Personagem(String nome, int nivel) {
        this.nome = nome;
        this.nivel = nivel;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getNivel() {
        return nivel;
    }

    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    public void exibirInfo(){
        System.out.println("Nome: "+nome);
        System.out.println("Nivel: "+nivel);
    }

    public void atacar(){
        System.out.println("\nPersonagem atacando...");
    }

}
