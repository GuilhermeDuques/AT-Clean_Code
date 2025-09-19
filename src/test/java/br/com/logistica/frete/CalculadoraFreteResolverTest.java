package br.com.logistica.frete;

import br.com.logistica.erro.TipoFreteDesconhecidoException;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraFreteResolverTest {

    @Test
    void obtemPorSiglaIgnorandoCase() {
        var resolver = new CalculadoraFreteResolver(
                List.of(new FretePadrao(), new FreteExpresso(), new FreteEconomico())
        );
        assertTrue(resolver.existe("pad"));
        assertTrue(resolver.existe("EXP"));
        assertTrue(resolver.existe("eco"));

        assertEquals("PAD", resolver.obter("pad").tipo());
        assertEquals("EXP", resolver.obter("EXP").tipo());
        assertEquals("ECO", resolver.obter("EcO").tipo());
    }

    @Test
    void tipoDesconhecidoLanca() {
        var resolver = new CalculadoraFreteResolver(List.of(new FretePadrao()));
        assertThrows(TipoFreteDesconhecidoException.class, () -> resolver.obter("???"));
        assertThrows(TipoFreteDesconhecidoException.class, () -> resolver.obter(null));
    }
}
