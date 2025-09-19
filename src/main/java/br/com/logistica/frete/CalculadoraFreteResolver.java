package br.com.logistica.frete;

import br.com.logistica.erro.TipoFreteDesconhecidoException;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class CalculadoraFreteResolver {

    private final Map<String, CalculadoraFrete> porTipo;

    public CalculadoraFreteResolver(Iterable<CalculadoraFrete> estrategias) {
        Map<String, CalculadoraFrete> tmp = new HashMap<>();
        for (CalculadoraFrete c : estrategias) {
            Objects.requireNonNull(c, "Calculadora de frete nula.");
            tmp.put(c.tipo().toUpperCase(), c);
        }
        this.porTipo = Collections.unmodifiableMap(tmp);
    }

    public CalculadoraFrete obter(String tipoFrete) {
        if (tipoFrete == null) throw new TipoFreteDesconhecidoException("null");
        CalculadoraFrete c = porTipo.get(tipoFrete.toUpperCase());
        if (c == null) throw new TipoFreteDesconhecidoException(tipoFrete);
        return c;
    }

    public boolean existe(String tipoFrete) {
        return tipoFrete != null && porTipo.containsKey(tipoFrete.toUpperCase());
    }
}
