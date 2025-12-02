package com.example.refactoring;

/**
 * Classe responsável por classificar números com base em regras de negócio.
 */
public class NumberClassifier {

    private static final int LIMITE_CASO_RARO = -9999;

    /**
     * Classifica um número e retorna sua categoria como uma String.
     * Este método contém a lógica de negócio pura, sem acoplamento com I/O (como impressão no console),
     * o que facilita os testes automatizados e o reuso.
     *
     * @param numero O número a ser classificado.
     * @return A categoria do número ("ALTO", "MÉDIO", "BAIXO", "CASO RARO").
     */
    public String classify(int numero) {
        if (numero == LIMITE_CASO_RARO) {
            return "CASO RARO";
        }
        if (numero > 10) {
            return "ALTO";
        }
        if (numero == 10) {
            return "MÉDIO";
        }
        return "BAIXO";
    }

    /**
     * Método de conveniência que classifica e imprime o resultado no console.
     * Mantém a compatibilidade com o comportamento original, mas delega a lógica.
     *
     * @param numero O número a ser processado.
     */
    public void printClassification(int numero) {
        String categoria = classify(numero);
        System.out.println(categoria);
    }
}
