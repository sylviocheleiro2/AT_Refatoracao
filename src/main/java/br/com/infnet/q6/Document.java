package br.com.infnet.q6;

/**
 * Classe base abstrata para todos os tipos de documentos.
 * Define um contrato comum (o método print()) que todas as subclasses
 * devem implementar, cada uma com seu comportamento específico.
 */
public abstract class Document {
    public abstract void print();
}
