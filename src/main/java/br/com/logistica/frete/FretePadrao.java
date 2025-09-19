package br.com.logistica.frete;

import br.com.logistica.dominio.Entrega;

public class FretePadrao implements CalculadoraFrete {
    @Override
    public double calcular(Entrega entrega) {
        return entrega.getPesoKg() * 1.2;
    }
    @Override
    public String tipo() { return "PAD"; }
}
