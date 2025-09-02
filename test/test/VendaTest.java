package test;

import model.Venda;
import org.junit.Test;
import static org.junit.Assert.*;

public class VendaTest {
    
    @Test
    public void testCalcularValorTotal() {
        Venda venda = new Venda();
        venda.setQuantidade(3);
        venda.setValorUnitario(10.0);
        
        double valorTotal = venda.calcularValorTotal();
        
        assertEquals("O cálculo do valor total está incorreto", 30.0, valorTotal, 0.001);
    }
    
    @Test
    public void testCalcularValorTotalComQuantidadeZero() {
        Venda venda = new Venda();
        venda.setQuantidade(0);
        venda.setValorUnitario(10.0);
        
        double valorTotal = venda.calcularValorTotal();
        
        assertEquals("Quantidade zero deve resultar em valor total zero", 0.0, valorTotal, 0.001);
    }
    
    @Test
    public void testCalcularValorTotalComValorUnitarioZero() {
        Venda venda = new Venda();
        venda.setQuantidade(5);
        venda.setValorUnitario(0.0);
        
        double valorTotal = venda.calcularValorTotal();
        
        assertEquals("Valor unitário zero deve resultar em valor total zero", 0.0, valorTotal, 0.001);
    }
    
    @Test
    public void testCalcularValorTotalComValoresNegativos() {
        Venda venda = new Venda();
        venda.setQuantidade(-2);
        venda.setValorUnitario(-5.0);
        
        double valorTotal = venda.calcularValorTotal();
        
        assertEquals("Valores negativos devem calcular corretamente", 10.0, valorTotal, 0.001);
    }
}
