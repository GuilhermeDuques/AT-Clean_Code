package br.com.logistica.frete;

import br.com.logistica.dominio.Entrega;

public class FreteEconomico implements CalculadoraFrete {
    @Override
    public double calcular(Entrega entrega) {
        return entrega.getPesoKg() * 1.1 - 5;
    }
    @Override
    public String tipo() { return "ECO"; }
}
