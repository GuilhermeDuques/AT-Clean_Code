package br.com.logistica.erro;

public class TipoFreteDesconhecidoException extends DomainException {
    public TipoFreteDesconhecidoException(String tipo) {
        super("Tipo de frete desconhecido: " + tipo);
    }
}
