public class Produto {
    private int id;
    private String nome;
    private int peso;
    private double preco;

    public Produto(int id, String nome, int peso, double preco) {
        this.id = id;
        this.nome = nome;
        this.peso = peso;
        this.preco = preco;
    }

    public int getId() { return id; }

    public String getNome() { return nome; }
    
    public int getPeso() { return peso; }
    
    public double getPreco() { return preco; }
}