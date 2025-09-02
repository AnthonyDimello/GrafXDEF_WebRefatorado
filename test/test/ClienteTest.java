package test;

import model.Cliente;
import org.junit.Test;
import static org.junit.Assert.*;

public class ClienteTest {
    
    @Test
    public void testClienteValido() {
        Cliente cliente = new Cliente(1, "João Silva", "11999998888", "12345678900", "joao@email.com", "Rua A, 123");
        
        assertTrue("Cliente com dados válidos deve ser considerado válido", cliente.isValid());
    }
    
    @Test
    public void testClienteComCPFInvalido() {
        Cliente cliente = new Cliente(1, "João Silva", "11999998888", "123", "joao@email.com", "Rua A, 123");
        
        assertFalse("Cliente com CPF inválido deve ser considerado inválido", cliente.isValid());
    }
    
    @Test
    public void testClienteSemNome() {
        Cliente cliente = new Cliente(1, "", "11999998888", "12345678900", "joao@email.com", "Rua A, 123");
        
        assertFalse("Cliente sem nome deve ser considerado inválido", cliente.isValid());
    }
    
    @Test
    public void testClienteSemTelefone() {
        Cliente cliente = new Cliente(1, "João Silva", "", "12345678900", "joao@email.com", "Rua A, 123");
        
        assertFalse("Cliente sem telefone deve ser considerado inválido", cliente.isValid());
    }
    
    @Test
    public void testClienteComCPFNulo() {
        Cliente cliente = new Cliente(1, "João Silva", "11999998888", null, "joao@email.com", "Rua A, 123");
        
        assertFalse("Cliente com CPF nulo deve ser considerado inválido", cliente.isValid());
    }
}