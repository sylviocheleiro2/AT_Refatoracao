package br.com.infnet.q2;


public class Invoice {
    private String clientName;
    private String clientEmail;
    private double amount;
    private InvoiceType invoiceType;

    public Invoice(String clientName, String clientEmail, double amount, InvoiceType invoiceType) {
        this.clientName = clientName;
        this.clientEmail = clientEmail;
        this.amount = amount;
        this.invoiceType = invoiceType;
    }

    public void process() {
        if (isEmailInvalido()) {
            System.out.println("Email inválido. Falha no processamento.");
            return; // Early exit
        }

        String notaFormatada = formatarNota();

        // 1. Imprimir no console
        System.out.println(notaFormatada);

        // 2. Enviar por e-mail
        enviarPorEmail(this.clientEmail, notaFormatada);
    }

    private boolean isEmailInvalido() {
        return this.clientEmail == null || !this.clientEmail.contains("@");
    }

    private String formatarNota() {
        String tipoDescricao = (this.invoiceType != null) ? this.invoiceType.getDescription() : "Desconhecido";

        return "--- NOTA FISCAL ---\n" +
               "Cliente: " + this.clientName + "\n" +
               "Valor: R$ " + this.amount + "\n" +
               "Tipo: " + tipoDescricao + "\n" +
               "---------------------";
    }

    private void enviarPorEmail(String email, String conteudo) {
        System.out.println("\nEnviando nota fiscal para: " + email);
        // A implementação real de envio de e-mail estaria aqui.
        System.out.println("Conteúdo enviado:\n" + conteudo);
    }

    // Getters para acesso controlado aos dados
    public String getClientName() {
        return clientName;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public double getAmount() {
        return amount;
    }

    public InvoiceType getInvoiceType() {
        return invoiceType;
    }
}
