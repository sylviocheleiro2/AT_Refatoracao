package br.com.infnet.q1;

/**
 * Classe responsável por classificar números com base em regras de negócio.
 */
public class NumberClassifier {

    private static final int RARE_CASE_THRESHOLD = -9999;

    public String classify(int number) {
        if (number == RARE_CASE_THRESHOLD) {
            return "CASO RARO";
        }
        if (number > 10) {
            return "ALTO";
        }
        if (number == 10) {
            return "MÉDIO";
        }
        return "BAIXO";
    }

    public void printClassification(int number) {
        String category = classify(number);
        System.out.println(category);
    }
}
