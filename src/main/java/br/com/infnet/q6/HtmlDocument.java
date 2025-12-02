package br.com.infnet.q6;

/**
 * Subclasse que representa um documento do tipo HTML.
 * Contém a lógica de impressão específica para HTML.
 */
public class HtmlDocument extends Document {
    @Override
    public void print() {
        System.out.println("Printing HTML Document: Rendering HTML tags...");
        // Lógica específica para renderizar um HTML poderia ser adicionada aqui.
    }
}
