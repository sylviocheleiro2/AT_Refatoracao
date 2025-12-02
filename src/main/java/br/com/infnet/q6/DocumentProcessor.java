package br.com.infnet.q6;

import java.util.ArrayList;
import java.util.List;

public class DocumentProcessor {

    public static void main(String[] args) {
        // Criamos uma lista que pode conter qualquer objeto que seja um 'Document'.
        List<Document> documents = new ArrayList<>();

        // Instanciamos as subclasses específicas.
        documents.add(new PdfDocument());
        documents.add(new HtmlDocument());
        documents.add(new WordDocument());
        // Adicionando o novo tipo facilmente.

        System.out.println("--- Printing Documents ---");
        for (Document doc : documents) {
            doc.print();
        }
        System.out.println("--------------------------");
    }
}
