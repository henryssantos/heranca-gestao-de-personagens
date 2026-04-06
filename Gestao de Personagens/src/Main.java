public class Main{
    public static void main(String[] args){

        Guerreiro guerreiro = new Guerreiro ("Paulatejando",5,8,"Fuzil");
        Guerreiro guerreiro1 = new Guerreiro ("Pauerguido",2,5,"MP40");

        Mago mago = new Mago("Cleber",10,2000,"Raio");
        Mago mago1 = new Mago("Marcos",20,10000,"Fogo");

        System.out.println("=== Guerreiro ===");
        guerreiro.exibirInfo();
        guerreiro.atacar();

        guerreiro1.exibirInfo();
        guerreiro1.atacar();

        System.out.println("=== Mago ===");
        mago.exibirInfo();
        mago.atacar();

        mago1.exibirInfo();
        mago1.atacar();

    }
}