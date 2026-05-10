package src.modelo;

/**
 * Representa as opções disponíveis no menu principal do sistema.
 * Centraliza os códigos de navegação.
 *
 */
public enum EOpcaoMenu {
    ADICIONAR_MANUAL("1"),
    ADICIONAR_AUTOMATICO("2"),
    LISTAR_NOTICIAS("3"),
    SAIR("4");

    private final String codigo;

    // Associa cada opção do menu ao seu código numérico correspondente
    EOpcaoMenu(String codigo) {
        this.codigo = codigo;
    }

    /**
     * Converte o código digitado pelo usuário para a opção de menu correspondente.
     * Percorre todas as opções disponíveis buscando uma que corresponda ao código informado.
     *
     * @param codigo Código numérico digitado pelo usuário (1, 2, 3 ou 4).
     * @return EOpcaoMenu correspondente ao código informado,
     *         ou null se o código não corresponder a nenhuma opção válida.
     */
    public static EOpcaoMenu fromCodigo(String codigo) {
        for (EOpcaoMenu opcao : EOpcaoMenu.values()) {
            if (opcao.codigo.equals(codigo)) {
                return opcao;
            }
        }
        return null;
    }

}
