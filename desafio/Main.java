public class Main {
    public static void main(String[] args) {
        // Criando heróis
        Heroi mago = new Heroi("Gandalf", 100, "mago");
        Heroi guerreiro = new Heroi("Aragorn", 87, "guerreiro");
        Heroi monge = new Heroi("Liang", 30, "monge");
        Heroi ninja = new Heroi("Hattori", 25, "ninja");

        // Fazendo cada herói atacar
        mago.atacar();       
        guerreiro.atacar();   
        monge.atacar();       
        ninja.atacar();       
    }
}
