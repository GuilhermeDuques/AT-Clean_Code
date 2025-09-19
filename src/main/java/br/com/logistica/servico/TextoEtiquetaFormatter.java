package br.com.logistica.servico;

import br.com.logistica.dominio.Entrega;

public class TextoEtiquetaFormatter implements EtiquetaFormatter {

    @Override
    public String etiqueta(Entrega e, double valor) {
        return "Destinatário: " + e.getDestinatario() +
                "\nEndereço: " + e.getEndereco() +
                "\nValor do Frete: R$" + String.format("%.2f", valor);
    }

    @Override
    public String resumo(Entrega e, double valor) {
        return "Pedido para " + e.getDestinatario() +
                " com frete tipo " + e.getTipoFrete() +
                " no valor de R$" + String.format("%.2f", valor);
    }
}
