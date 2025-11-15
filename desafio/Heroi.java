public class Heroi {
    // Propriedades do herói
    private String nome;
    private int idade;
    private String tipo;

    // Construtor
    public Heroi(String nome, int idade, String tipo) {
        this.nome = nome;
        this.idade = idade;
        this.tipo = tipo.toLowerCase(); // para garantir que o tipo seja sempre minúsculo
    }

    // Método atacar
    public void atacar() {
        String ataque = "";

        // Determina o tipo de ataque baseado no tipo do herói
        switch (tipo) {
            case "mago":
                ataque = "magia";
                break;
            case "guerreiro":
                ataque = "espada";
                break;
            case "monge":
                ataque = "artes marciais";
                break;
            case "ninja":
                ataque = "shuriken";
                break;
            default:
                ataque = "ataque desconhecido";
                break;
        }

        // Exibe a mensagem de ataque
        System.out.println(tipo + " atacou usando " + ataque);
    }

    // Getters e setters (opcional)
    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getTipo() {
        return tipo;
    }
}
