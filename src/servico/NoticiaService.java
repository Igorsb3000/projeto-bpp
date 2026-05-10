package src.servico;

import src.modelo.Noticia;

import src.modelo.EClassificacao;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

/**
 * Serviço responsável pelo gerenciamento das notícias cadastradas.
 * Centraliza as operações de cadastro, validação e listagem de notícias,
 * garantindo a integridade dos dados armazenados no sistema.
 */
public class NoticiaService {
    // Tamanho mínimo definido para garantir que textos muito curtos
    // não sejam cadastrados como notícias válidas
    private static final int TAMANHO_MINIMO_TEXTO = 10;

    private ArrayList<Noticia> listaNoticias;

    public NoticiaService() {
        this.listaNoticias = new ArrayList<>();
    }

    /**
     * Cadastra uma nova notícia nos sitema.
     * Valida o texto e a classificação antes de realizar o cadastro.
     * Caso a classificação não seja informada, assume como "duvidosa".
     *
     * @param texto Texto da notícia a ser cadastrada.
     * @param classificacao Classificação da notícia a ser cadastrada (confiavel/duvidosa/falsa).
     * @throws IllegalArgumentException se o texto for null, vazio ou muito curto
     * ou se a classificação infromada não for válida.
     */
    public void cadastrarNoticia(String texto, String classificacao) {
        validarTexto(texto);
        
        if (Objects.isNull(classificacao) || classificacao.isBlank()) {
            classificacao = EClassificacao.CLASSIFICACAO_DUVIDOSA.getValor();
        } else {
            validarClassificacao(classificacao);
        }
        Noticia noticia = new Noticia(texto.trim(), classificacao);
        if (salvarNoticia(noticia)) {
            System.out.println("Notícia cadastrada com sucesso!");
        }
    }

    /**
     * Salva a notícia na lista de notícias cadastradas.
     *
     * @param noticia Notícia a ser salva.
     * @return boolean true se a noticía for salva com sucesso.
     * @throws IllegalArgumentException se não for possível salvar a notícia.
     */
    private boolean salvarNoticia(Noticia noticia) {
        if (listaNoticias.add(noticia)) return true;
        throw new IllegalArgumentException("Houve um problema! Não foi possível salvar a notícia.");
    }

    /**
     * Valida se a classificação informada é uma das opções válidas do sistema.
     *
     * @param classificacao Classificação a ser validada.
     * @throws IllegalArgumentException se a classificação não for válida.
     */
    private void validarClassificacao(String classificacao) {
        if (!classificacao.equals(EClassificacao.CLASSIFICACAO_CONFIAVEL.getValor())
                && !classificacao.equals(EClassificacao.CLASSIFICACAO_DUVIDOSA.getValor())
                && !classificacao.equals(EClassificacao.CLASSIFICACAO_FALSA.getValor())) {
            throw new IllegalArgumentException(
                    "Classificação inválida: Use apenas as seguintes opções: confiavel, duvidosa ou falsa."
            );
        }
    }

    /**
     * Valida o texto da notícia antes do cadastro.
     *
     * @param texto Texto a ser validado.
     * @throws IllegalArgumentException se o texto for null, vazio,
     * composto apenas de espaços ou menor que o tamanho mínimo permitido.
     */
    private void validarTexto(String texto) {
        if (Objects.isNull(texto) || texto.isBlank()) {
            throw new IllegalArgumentException(
                    "O texto da notícia não pode ser vazio."
            );
        }
        if (texto.trim().length() < TAMANHO_MINIMO_TEXTO) {
            throw new IllegalArgumentException(
                    "O texto da notícia deve ter pelo menos " + TAMANHO_MINIMO_TEXTO + " caracteres."
            );
        }
    }


    /**
     * Lista todas as notícias cadastradas no sistema.
     * Exibe uma mensagem informativa caso não haja notícias cadastradas.
     *
     */
    public void listarTodasNoticias() {
        if (this.listaNoticias.isEmpty()) {
            System.out.println("Nenhuma notícia cadastrada.");
            return;
        }

        System.out.println("===== Notícias Cadastradas =====");
        for (int i = 0; i < this.listaNoticias.size(); i++) {
            System.out.println("-------------------");
            System.out.println("Notícia " + (i + 1) + ":");
            System.out.println("Texto: " + listaNoticias.get(i).getTexto());
            System.out.println("Classificacao: " + listaNoticias.get(i).getClassificacao());
            System.out.println("-------------------");
        }
    }

}
