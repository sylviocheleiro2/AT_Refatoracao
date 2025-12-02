package br.com.infnet.q6;

/**
 * Subclasse que representa um documento do tipo PDF.
 * Contém a lógica de impressão específica para PDFs.
 */
public class PdfDocument extends Document {
    @Override
    public void print() {
        System.out.println("Printing PDF Document: Generating PDF stream...");
        // Lógica específica para renderizar um PDF poderia ser adicionada aqui.
    }
}
