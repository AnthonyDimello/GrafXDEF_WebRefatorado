package test;

import org.junit.Test;
import static org.junit.Assert.*;
import service.CalculadoraService;

public class CalculadoraTest {
    
    private CalculadoraService calculadora = new CalculadoraService();
    
    @Test
    public void testCalcularTotalVenda() {
        double resultado = calculadora.calcularTotalVenda(3, 10.0);
        assertEquals("Cálculo de total de venda incorreto", 30.0, resultado, 0.001);
    }
    
    @Test
    public void testCalcularTotalVendaComQuantidadeZero() {
        double resultado = calculadora.calcularTotalVenda(0, 10.0);
        assertEquals("Quantidade zero deve resultar em zero", 0.0, resultado, 0.001);
    }
    
    @Test
    public void testCalcularTotalVendaComPrecoZero() {
        double resultado = calculadora.calcularTotalVenda(5, 0.0);
        assertEquals("Preço zero deve resultar em zero", 0.0, resultado, 0.001);
    }
    
    @Test
    public void testCalcularDesconto() {
        double resultado = calculadora.calcularComDesconto(100.0, 10.0);
        assertEquals("Cálculo de desconto incorreto", 90.0, resultado, 0.001);
    }
    
    @Test
    public void testCalcularDescontoTotal() {
        double resultado = calculadora.calcularComDesconto(100.0, 100.0);
        assertEquals("Desconto total deve resultar em zero", 0.0, resultado, 0.001);
    }
    
    @Test
    public void testCalcularDescontoZero() {
        double resultado = calculadora.calcularComDesconto(100.0, 0.0);
        assertEquals("Desconto zero não deve alterar o valor", 100.0, resultado, 0.001);
    }
}
