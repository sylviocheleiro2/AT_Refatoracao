package br.com.infnet.q2;

/**
 * Enum para representar os tipos de Nota Fiscal de forma explícita e segura.
 * Resolve o "bad smell" de Número Mágico e centraliza a lógica de descrição.
 */
public enum InvoiceType
{
    SIMPLES(1, "Simples"),
    COM_IMPOSTO(2, "Com imposto");

    private final String description;

    InvoiceType(int id, String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }

}
