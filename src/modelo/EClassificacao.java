package src.modelo;


 /**
 * Representa as classificações válidas de uma notícia no sistema.
 * Centraliza os valores de classificação
 *
 */
public enum EClassificacao {
    CLASSIFICACAO_CONFIAVEL("confiavel"),
    CLASSIFICACAO_DUVIDOSA("duvidosa"),
    CLASSIFICACAO_FALSA("falsa");

    private final String valor;

     // Associa cada constante ao seu valor textual correspondente
    EClassificacao(String valor) {
        this.valor = valor;
    }

    /**
     * Retorna o valor textual da classificação utilizado no cadastro
     * e na exibição das notícias no sistema.
     *
     * @return String com o valor textual da classificação (confiavel, duvidosa ou falsa).
     */
    public String getValor() {
        return valor;
    }
}