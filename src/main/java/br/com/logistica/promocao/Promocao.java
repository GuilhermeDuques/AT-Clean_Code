package br.com.logistica.promocao;

import br.com.logistica.dominio.Entrega;

public interface Promocao {
    /**
     * Retorna uma NOVA entrega ajustada pela promoção.
     * Nunca deve mutar a entrega original.
     */
    Entrega aplicar(Entrega original);
}
