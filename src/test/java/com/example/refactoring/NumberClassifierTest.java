package com.example.refactoring;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testes automatizados para a classe NumberClassifier.
 * Cada teste valida um cenário específico da lógica de classificação.
 */
class NumberClassifierTest {

    private final NumberClassifier classificador = new NumberClassifier();

    @Test
    void deveRetornarAltoQuandoNumeroForMaiorQue10()
    {
        assertEquals("ALTO", classificador.classify(11));
        assertEquals("ALTO", classificador.classify(100));
    }

    @Test
    void deveRetornarMedioQuandoNumeroForExatamente10()
    {
        assertEquals("MÉDIO", classificador.classify(10));
    }

    @Test
    void deveRetornarBaixoQuandoNumeroForMenorQue10()
    {
        assertEquals("BAIXO", classificador.classify(9));
        assertEquals("BAIXO", classificador.classify(0));
        assertEquals("BAIXO", classificador.classify(-100));
    }

    @Test
    void deveRetornarCasoRaroQuandoNumeroForValorEspecial()
    {
        assertEquals("CASO RARO", classificador.classify(-9999));
    }
}
