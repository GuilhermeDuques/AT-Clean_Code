package br.com.logistica.servico;

import br.com.logistica.dominio.Entrega;

public interface EtiquetaFormatter {
    String etiqueta(Entrega entrega, double valorFrete);
    String resumo(Entrega entrega, double valorFrete);
}
