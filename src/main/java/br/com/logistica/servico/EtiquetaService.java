package br.com.logistica.servico;

import br.com.logistica.dominio.Entrega;
import br.com.logistica.erro.DomainException;
import br.com.logistica.frete.CalculadoraFrete;
import br.com.logistica.frete.CalculadoraFreteResolver;
import br.com.logistica.promocao.Promocao;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class EtiquetaService {

    // --- Caminho antigo (compatibilidade) ---
    private final CalculadoraFrete calculadoraFrete; // pode ser null se usar o novo caminho

    // --- Novo caminho (extensível) ---
    private final CalculadoraFreteResolver resolver;
    private final EtiquetaFormatter formatter;
    private final List<Promocao> promocoes;

    // Construtor legado (continua funcionando)
    public EtiquetaService(CalculadoraFrete calculadoraFrete) {
        this.calculadoraFrete = Objects.requireNonNull(calculadoraFrete, "Calculadora de frete não pode ser nula.");
        this.resolver = null;
        this.formatter = new TextoEtiquetaFormatter();
        this.promocoes = List.of();
    }

    // Construtor novo (OCP-friendly)
    public EtiquetaService(CalculadoraFreteResolver resolver,
                           EtiquetaFormatter formatter,
                           List<Promocao> promocoes) {
        this.resolver = Objects.requireNonNull(resolver, "Resolver de frete obrigatório.");
        this.formatter = (formatter == null) ? new TextoEtiquetaFormatter() : formatter;
        this.promocoes = (promocoes == null) ? List.of() : new ArrayList<>(promocoes);
        this.calculadoraFrete = null;
    }

    public String gerarEtiqueta(Entrega entrega) {
        double valor = calcularValor(entrega);
        return formatter.etiqueta(entrega, valor);
    }

    public String gerarResumo(Entrega entrega) {
        double valor = calcularValor(entrega);
        return formatter.resumo(entrega, valor);
    }

    private double calcularValor(Entrega entrega) {
        Entrega efetiva = aplicaPromocoes(entrega);

        if (resolver != null) {
            CalculadoraFrete calc = resolver.obter(efetiva.getTipoFrete());
            return calc.calcular(efetiva);
        }

        // Caminho antigo: valida compatibilidade
        if (!calculadoraFrete.tipo().equalsIgnoreCase(efetiva.getTipoFrete())) {
            throw new DomainException("Tipo de frete da entrega (" + efetiva.getTipoFrete() +
                    ") não é compatível com a calculadora (" + calculadoraFrete.tipo() + ").");
        }
        return calculadoraFrete.calcular(efetiva);
    }

    private Entrega aplicaPromocoes(Entrega e) {
        Entrega atual = e;
        for (Promocao p : promocoes) {
            atual = p.aplicar(atual);
        }
        return atual;
    }
}
