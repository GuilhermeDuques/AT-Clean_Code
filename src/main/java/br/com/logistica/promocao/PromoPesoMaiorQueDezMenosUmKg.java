package br.com.logistica.promocao;

import br.com.logistica.dominio.Entrega;

public class PromoPesoMaiorQueDezMenosUmKg implements Promocao {
    @Override
    public Entrega aplicar(Entrega original) {
        if (original.getPesoKg() > 10.0) {
            // cria uma nova Entrega com peso ajustado
            return new Entrega(
                    original.getEndereco(),
                    original.getPesoKg() - 1.0,
                    original.getTipoFrete(),
                    original.getDestinatario()
            );
        }
        return original;
    }
}
