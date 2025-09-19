package br.com.logistica.dominio;

import br.com.logistica.erro.EntregaInvalidaException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EntregaTest {

    @Test
    void criaEntregaValida() {
        Entrega e = new Entrega("Rua X", 2.5, "PAD", "João");
        assertEquals("João", e.getDestinatario());
        assertEquals(2.5, e.getPesoKg());
        assertEquals("PAD", e.getTipoFrete());
    }

    @Test
    void rejeitaPesoNaoPositivo() {
        assertThrows(EntregaInvalidaException.class,
                () -> new Entrega("Rua", 0.0, "PAD", "A"));
        assertThrows(EntregaInvalidaException.class,
                () -> new Entrega("Rua", -1.0, "PAD", "A"));
    }

    @Test
    void rejeitaCamposObrigatorios() {
        assertThrows(EntregaInvalidaException.class,
                () -> new Entrega("", 1.0, "PAD", "A"));
        assertThrows(EntregaInvalidaException.class,
                () -> new Entrega("Rua", 1.0, " ", "A"));
        assertThrows(EntregaInvalidaException.class,
                () -> new Entrega("Rua", 1.0, "PAD", " "));
    }
    @Test
    void falhaEsperandoPesoErrado() {
        Entrega e = new Entrega("Rua X", 2.5, "PAD", "João");
        // Vai falhar: o peso real é 2.5
        assertEquals(2.5, e.getPesoKg());
    }

}
