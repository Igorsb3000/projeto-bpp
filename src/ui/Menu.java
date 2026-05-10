package src.ui;

import src.modelo.EOpcaoMenu;
import src.servico.AnalisadorService;
import src.servico.NoticiaService;

import java.util.Objects;
import java.util.Scanner;


/**
 * Classe responsável pela interface de interação com o usuário.
 * Exibe o menu principal e direciona as ações para os serviços corretos.
 * Não contém nenhuma lógica de negócio, apenas coleta entradas e
 * delega para os serviços correspondentes.
 *
 */
public class Menu {
    private Scanner scanner;
    private NoticiaService noticiaService;
    private AnalisadorService analisadorService;

    /**
     * Construtor padrão.
     * Inicializa o menu com os serviços necessários para o funcionamento do sistema.
     *
     */
    public Menu() {
        this.scanner = new Scanner(System.in);
        this.noticiaService = new NoticiaService();
        this.analisadorService = new AnalisadorService();
    }

    /**
     * Mantém o sistema em execução até que o usuário escolha a opção de sair.
     *
     */
    public void iniciar(){
        EOpcaoMenu opcao = null;
        
        do {
            exibirOpcoes();
            String codigo = scanner.nextLine();
            opcao = EOpcaoMenu.fromCodigo(codigo);
            processarOpcao(opcao);
        } while (!Objects.equals(opcao, EOpcaoMenu.SAIR));
    }


    private void exibirOpcoes() {
        System.out.println("\n===== Sistema de Monitoramento de Fake News e Qualidade da Informação =====");
        System.out.println("1 - Adicionar notícia manualmente");
        System.out.println("2 - Adicionar notícia com classificação automática");
        System.out.println("3 - Listar notícias cadastradas");
        System.out.println("4 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    /**
     * Direciona a opção escolhida para o método correto.
     * Exibe uma mensagem de erro caso a opção informada seja inválida.
     *
     * @param opcao Opção selecionada pelo usuário através do enum EOpcaoMenu,
     *              ou null se o código digitado não corresponder a nenhuma opção.
     */
    private void processarOpcao(EOpcaoMenu opcao) {
        if (Objects.isNull(opcao)) {
            System.out.println("Opção inválida! Por favor, escolha uma opção entre 1 e 4.");
            return;
        }
        switch(opcao) {
            case ADICIONAR_MANUAL:
                adicionarNoticiaComClassificacaoManual();
                break;
            case ADICIONAR_AUTOMATICO:
                adicionarNoticiaComClassificacaoAutomatica();
                break;
            case LISTAR_NOTICIAS:
                noticiaService.listarTodasNoticias();
                break;
            case SAIR:
                System.out.println("Encerrando o sistema...");
                break;
            default:
                break;
        }
    }


    /**
     * Coleta o texto e a classificação da notícia informados pelo usuário
     * e realiza o cadastro no sistema.
     * Exibe uma mensagem de erro caso os dados informados sejam inválidos.
     *
     */
    public void adicionarNoticiaComClassificacaoManual() {
        try {
            System.out.println("Digite o texto da notícia: ");
            String texto = this.scanner.nextLine();

            System.out.println("Digite a classificação (confiavel/duvidosa/falsa): ");
            String classificacao = this.scanner.nextLine();

            noticiaService.cadastrarNoticia(texto.trim(), classificacao.toLowerCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar notícia: " + e.getMessage());
        }
    }

    /**
     * Coleta o texto da notícia informado pelo usuário e aciona a classificação
     * automática através do AnalisadorService.
     * Exibe uma mensagem de erro caso o texto informado seja inválido.
     *
     */
    public void adicionarNoticiaComClassificacaoAutomatica() {
        try {
            System.out.println("Digite o texto da notícia: ");
            String texto = this.scanner.nextLine();

            String classificacao = AnalisadorService.classificarNoticia(texto);
            noticiaService.cadastrarNoticia(texto.trim(), classificacao.trim().toLowerCase());
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar notícia: " + e.getMessage());
        }
    }

}
