package src.servico;

import src.modelo.EClassificacao;
import java.util.Objects;

/**
 * Serviço responsável por analisar e classificar notícias.
 * A classificação é baseada em critérios de qualidade da informação.
 */
public class AnalisadorService {
    // Critérios de análise utilizados para classificar as notícias
    private static final String INDICADOR_FONTE = "FONTE";
    private static final String INDICADOR_SENSACIONALISMO = "!!!";
    private static final String INDICADOR_URGENCIA = "URGENTE";
    private static final int TAMANHO_MINIMO_TEXTO = 10;

    /**
     * Classifica uma notícia com base na análise do seu texto.
     * A classificação é determinada pela pontuação calculada a partir
     * de critérios de qualidade da informação, como ausência de fonte,
     * uso de linguagem sensacionalista e tamanho do texto.
     *
     * @param texto Texto da notícia a ser classificada.
     * @return String com a classificação resultante (confiavel, duvidosa ou falsa).
     * @throws IllegalArgumentException se o texto for null ou vazio.
     */
    public static String classificarNoticia(String texto) {
        if (Objects.isNull(texto) || texto.isBlank()) {
            throw new IllegalArgumentException("O texto da notícia não pode ser vazia.");
        }
        int pontuacao = calcularPontuacao(texto);
        return determinarClassificacao(pontuacao);
    }


    /**
     * Determina a classificação final da notícia com base na pontuação obtida.
     * A pontuação 0 indica ausência de critérios suspeitos, resultando em uma
     * notícia confiável. Pontuações mais altas indicam maior grau de suspeita.
     *
     * @param pontuacao Pontuação calculado pela análise do texto.
     * @return String com a classificação correspondente a pontuação.
     */
    public static String determinarClassificacao(int pontuacao) {
        if (pontuacao == 0) {
            return EClassificacao.CLASSIFICACAO_CONFIAVEL.getValor();
        } else if (pontuacao == 1) {
            return EClassificacao.CLASSIFICACAO_DUVIDOSA.getValor();
        } else {
            return EClassificacao.CLASSIFICACAO_FALSA.getValor();
        }
    }

    /**
     * Calcula a pontuação de suspeita do texto de uma notícia.
     * Cada critério negativo identificado soma um ponto à pontuação final.
     *
     * @param texto Texto da notícia a ser analisado.
     * @return pontuacao calculado com base nos critérios de análise.
     */
    public static int calcularPontuacao(String texto) {
        int pontuacao = 0;

        if (!texto.contains(INDICADOR_FONTE)) {
            pontuacao++;
        }
        if (texto.contains(INDICADOR_SENSACIONALISMO)) {
            pontuacao++;
        }
        if (texto.contains(INDICADOR_URGENCIA)) {
            pontuacao++;
        }
        if (texto.length() < TAMANHO_MINIMO_TEXTO) {
            pontuacao++;
        }

        return pontuacao;
    }

}
