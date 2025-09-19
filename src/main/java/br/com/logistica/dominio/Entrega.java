package br.com.logistica.dominio;

import br.com.logistica.erro.EntregaInvalidaException;
import java.util.Objects;

public final class Entrega {
    private final String endereco;
    private final double pesoKg;
    private final String tipoFrete; // manter string por compatibilidade com legado ("EXP", "PAD", "ECO")
    private final String destinatario;

    public Entrega(String endereco, double pesoKg, String tipoFrete, String destinatario) {
        this.endereco = normalizaTexto(endereco);
        this.destinatario = normalizaTexto(destinatario);
        this.tipoFrete = normalizaTexto(tipoFrete);
        this.pesoKg = pesoKg;

        valida();
    }

    private void valida() {
        if (destinatario == null || destinatario.isBlank()) {
            throw new EntregaInvalidaException("Destinatário obrigatório.");
        }
        if (endereco == null || endereco.isBlank()) {
            throw new EntregaInvalidaException("Endereço obrigatório.");
        }
        if (tipoFrete == null || tipoFrete.isBlank()) {
            throw new EntregaInvalidaException("Tipo de frete obrigatório.");
        }
        if (pesoKg <= 0) {
            throw new EntregaInvalidaException("Peso deve ser positivo.");
        }
    }

    private String normalizaTexto(String s) {
        return (s == null) ? null : s.trim();
    }

    public String getEndereco() { return endereco; }
    public double getPesoKg() { return pesoKg; }
    public String getTipoFrete() { return tipoFrete; }
    public String getDestinatario() { return destinatario; }

    // Igualdade baseada em dados principais (opcional, ajuda em testes)
    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Entrega)) return false;
        Entrega e = (Entrega) o;
        return Double.compare(e.pesoKg, pesoKg) == 0 &&
                Objects.equals(endereco, e.endereco) &&
                Objects.equals(tipoFrete, e.tipoFrete) &&
                Objects.equals(destinatario, e.destinatario);
    }
    @Override public int hashCode() {
        return Objects.hash(endereco, pesoKg, tipoFrete, destinatario);
    }
}
