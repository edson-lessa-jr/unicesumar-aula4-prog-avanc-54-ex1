package br.com.exemplo.model;

public class Produto {
    private Long id;
    private String nome;
    private double preco;
    private boolean promocao;

    public Produto() {}

    public Produto(Long id, String nome, double preco, boolean promocao) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.promocao = promocao;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPreco() { return preco; }
    public void setPreco(double preco) { this.preco = preco; }

    public boolean isPromocao() { return promocao; }
    public void setPromocao(boolean promocao) { this.promocao = promocao; }
}
