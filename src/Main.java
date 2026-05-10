import src.ui.Menu;

/**
 * Ponto de entrada do Sistema de Monitoramento de Fake News e Qualidade da Informação.
 * Responsável apenas por inicializar e executar o menu principal.
 *
 */
public class Main {
    public static void main(String[] args) {
        Menu menu = new Menu();
        menu.iniciar();
    }
}