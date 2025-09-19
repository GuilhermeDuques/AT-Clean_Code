package br.com.logistica;

import br.com.logistica.dominio.Entrega;
import br.com.logistica.frete.*;
import br.com.logistica.promocao.PromoPesoMaiorQueDezMenosUmKg;
import br.com.logistica.servico.*;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Entrega e1 = new Entrega("Rua A, 123", 12.0, "PAD", "Maria");

        CalculadoraFreteResolver resolver = new CalculadoraFreteResolver(
                List.of(new FretePadrao(), new FreteExpresso(), new FreteEconomico())
        );

        EtiquetaService svc = new EtiquetaService(
                resolver,
                new TextoEtiquetaFormatter(),
                List.of(new PromoPesoMaiorQueDezMenosUmKg())
        );

        System.out.println(svc.gerarEtiqueta(e1));
        System.out.println();
        System.out.println(svc.gerarResumo(e1));
    }
}
