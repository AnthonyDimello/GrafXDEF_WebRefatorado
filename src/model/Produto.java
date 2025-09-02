package model;

/**
 * Classe que representa um produto do sistema.
 * Contém os atributos essenciais e seus respectivos métodos de acesso.
 */
public class Produto {
    private int id;
    private String descricao;
    private int quantidade;
    private double valor;

    public Produto() {}

    public Produto(int id, String descricao, int quantidade, double valor) {
        this.id = id;
        this.descricao = descricao;
        this.quantidade = quantidade;
        this.valor = valor;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    @Override
    public String toString() {
        return "Produto [id=" + id + ", descricao=" + descricao +
               ", quantidade=" + quantidade + ", valor=" + valor + "]";
    }
    
    public boolean isValid() {
        if (descricao == null || descricao.trim().isEmpty()) {
            return false;
        }
        
        if (quantidade < 0) {
            return false;
        }
        
        if (valor <= 0) {
            return false;
        }
        
        return true;
    }
}

