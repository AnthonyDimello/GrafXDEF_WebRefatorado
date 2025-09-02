package service;

/**
 * Serviço para cálculos matemáticos do sistema
 */
public class CalculadoraService {
    
    /**
     * Calcula o total de uma venda
     * @param quantidade quantidade de produtos
     * @param precoUnitario preço unitário do produto
     * @return valor total da venda
     */
    public double calcularTotalVenda(int quantidade, double precoUnitario) {
        return quantidade * precoUnitario;
    }
    
    /**
     * Calcula o valor com desconto
     * @param valorOriginal valor original
     * @param percentualDesconto percentual de desconto
     * @return valor com desconto aplicado
     */
    public double calcularComDesconto(double valorOriginal, double percentualDesconto) {
        if (percentualDesconto < 0) {
            throw new IllegalArgumentException("Percentual de desconto não pode ser negativo");
        }
        
        if (percentualDesconto > 100) {
            throw new IllegalArgumentException("Percentual de desconto não pode ser maior que 100");
        }
        
        double desconto = valorOriginal * (percentualDesconto / 100);
        return valorOriginal - desconto;
    }
    
    /**
     * Calcula o valor de cada parcela
     * @param valorTotal valor total da compra
     * @param numeroParcelas número de parcelas
     * @return valor de cada parcela
     */
    public double calcularValorParcela(double valorTotal, int numeroParcelas) {
        if (numeroParcelas <= 0) {
            throw new IllegalArgumentException("Número de parcelas deve ser maior que zero");
        }
        
        return valorTotal / numeroParcelas;
    }
}
