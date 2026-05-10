package src.modelo;

/**
 * Representa uma notícia cadastrada no sistema.
 * Armazena o texto da notícia e sua classificação de confiabilidade.
 *
 */
public class Noticia {
    // Texto completo da notícia cadastrada
    private String texto;

    // Classificação de confiabilidade da notícia (confiavel, duvidosa ou falsa)
    private String classificacao;

    /**
     * Construtor padrão
     */
    public Noticia() {}

    /**
     * Construtor com todos os atributos.
     * Cria uma nova notícia com texto e classificação definidos.
     *
     * @param texto Texto completo da notícia.
     * @param classificacao Classificação de confiabilidade da notícia.
     */
    public Noticia(String texto, String classificacao) {
        this.texto = texto;
        this.classificacao = classificacao;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

}