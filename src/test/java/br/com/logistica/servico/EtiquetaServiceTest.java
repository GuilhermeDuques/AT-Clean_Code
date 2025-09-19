package br.com.logistica.servico;

import br.com.logistica.dominio.Entrega;
import br.com.logistica.erro.DomainException;
import br.com.logistica.frete.*;
import br.com.logistica.promocao.PromoPesoMaiorQueDezMenosUmKg;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EtiquetaServiceTest {

    @Test
    void modoLegadoFuncionaComCalculadoraCompatível() {
        var entrega = new Entrega("Rua A", 5.0, "PAD", "Maria");
        var svc = new EtiquetaService(new FretePadrao());
        String etiqueta = svc.gerarEtiqueta(entrega);
        assertTrue(etiqueta.contains("R$6,00") || etiqueta.contains("R$6.00")); // tolera locale
    }

    @Test
    void modoLegadoRejeitaTipoIncompativel() {
        var entrega = new Entrega("Rua A", 5.0, "EXP", "Maria");
        var svc = new EtiquetaService(new FretePadrao());
        assertThrows(DomainException.class, () -> svc.gerarResumo(entrega));
    }

    @Test
    void modoNovoResolveTipoAplicaPromocaoEFormata() {
        var entrega = new Entrega("Rua A", 12.0, "PAD", "Maria"); // Promo vai reduzir p/ 11
        var resolver = new CalculadoraFreteResolver(
                List.of(new FretePadrao(), new FreteExpresso(), new FreteEconomico())
        );
        var svc = new EtiquetaService(resolver, new TextoEtiquetaFormatter(),
                List.of(new PromoPesoMaiorQueDezMenosUmKg()));

        String resumo = svc.gerarResumo(entrega);
        // 11 * 1.2 = 13.2
        assertTrue(resumo.contains("PAD"));
        assertTrue(resumo.contains("13,20") || resumo.contains("13.20"));
    }
}
