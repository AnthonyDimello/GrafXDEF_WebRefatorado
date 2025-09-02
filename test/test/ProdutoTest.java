package test;

import model.Produto;
import org.junit.Test;
import static org.junit.Assert.*;

public class ProdutoTest {
    
    @Test
    public void testProdutoValido() {
        Produto produto = new Produto(1, "Mouse Gamer", 50, 89.90);
        
        assertTrue("Produto com dados válidos deve ser considerado válido", produto.isValid());
    }
    
    @Test
    public void testProdutoSemDescricao() {
        Produto produto = new Produto(1, "", 50, 89.90);
        
        assertFalse("Produto sem descrição deve ser considerado inválido", produto.isValid());
    }
    
    @Test
    public void testProdutoComQuantidadeNegativa() {
        Produto produto = new Produto(1, "Mouse Gamer", -5, 89.90);
        
        assertFalse("Produto com quantidade negativa deve ser considerado inválido", produto.isValid());
    }
    
    @Test
    public void testProdutoComPrecoZero() {
        Produto produto = new Produto(1, "Mouse Gamer", 50, 0.0);
        
        assertFalse("Produto com preço zero deve ser considerado inválido", produto.isValid());
    }
    
    @Test
    public void testProdutoComPrecoNegativo() {
        Produto produto = new Produto(1, "Mouse Gamer", 50, -10.0);
        
        assertFalse("Produto com preço negativo deve ser considerado inválido", produto.isValid());
    }
}