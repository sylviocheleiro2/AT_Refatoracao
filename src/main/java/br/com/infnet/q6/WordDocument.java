package br.com.infnet.q6;

/**
 * Subclasse que representa um documento do tipo Word.
 * Demonstra a facilidade de estender o sistema com novos formatos.
 */
public class WordDocument extends Document {
    @Override
    public void print() {
        System.out.println("Printing Word Document: Interacting with Word API...");
        // Lógica específica para processar um .docx poderia ser adicionada aqui.
    }
}
