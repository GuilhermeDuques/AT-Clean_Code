package br.com.logistica.frete;

import br.com.logistica.dominio.Entrega;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraFreteTest {

    @Test
    void padraoCalculaCorreto() {
        var calc = new FretePadrao();
        var e = new Entrega("R", 10.0, "PAD", "D");
        assertEquals(12.0, calc.calcular(e), 0.0001);
    }

    @Test
    void expressoCalculaCorreto() {
        var calc = new FreteExpresso();
        var e = new Entrega("R", 2.0, "EXP", "D");
        assertEquals(2.0 * 1.5 + 10.0, calc.calcular(e), 0.0001);
    }

    @Test
    void economicoCalculaCorreto() {
        var calc = new FreteEconomico();
        var e = new Entrega("R", 8.0, "ECO", "D");
        assertEquals(8.0 * 1.1 - 5.0, calc.calcular(e), 0.0001);
    }
}
