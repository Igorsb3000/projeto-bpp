import java.util.ArrayList;
import java.util.Scanner;
import java.util.Objects;

class Noticia {
    String texto;
    String classificacao;
}

public class Sistema {

    static ArrayList<Noticia> listaNoticias = new ArrayList<>();

    // antiga funcao: f()
    public static void criarNoticia(String texto, String classificacao) {
        Noticia noticia = montarNoticia(texto, classificacao);
        if (Objects.nonNull(noticia)) {
            salvarNoticia(noticia);
        }
    }

    public static Noticia montarNoticia(String texto, String classificacao) {
        if (Objects.nonNull(texto) && !texto.equals("")) {
            Noticia noticia = new Noticia();
            noticia.texto = texto;
            noticia.classificacao = classificacao;

            if (Objects.isNull(classificacao) || classificacao.equals("")) {
                noticia.classificacao = "duvidosa";
            } else {
                noticia.classificacao = classificacao;
            }
            return noticia;
        } else {
            System.out.println("erro");
            return null;
        }
    }

    public static void salvarNoticia(Noticia noticia) {
        if (Objects.nonNull(listaNoticias)) {
            listaNoticias.add(noticia);
        }
    }

    public static void listaTodasNoticias() {
        for (int i = 0; i < listaNoticias.size(); i++) {
            System.out.println("Texto: " + listaNoticias.get(i).texto);
            System.out.println("Classificacao: " + listaNoticias.get(i).classificacao);
            System.out.println("-------------------");
        }
    }

    public static String classificarTextoDaNoticiaAutomatico(String texto) {
        int pontuacao = calcularPontuacaoDaNoticia(texto);
        return classificarNoticiaPelaPontuacao(pontuacao);
    }

    public static String classificarNoticiaPelaPontuacao(int pontuacao) {
        if (pontuacao == 0) {
            return "confiavel";
        } else if (pontuacao == 1) {
            return "duvidosa";
        } else if (pontuacao == 2) {
            return "falsa";
        } else {
            return "muito falsa";
        }
    }

    public static int calcularPontuacaoDaNoticia(String texto) {
        int pontuacao = 0;

        if (!texto.contains("FONTE")) {
            pontuacao = pontuacao + 1;
        }
        if (texto.contains("!!!")) {
            pontuacao = pontuacao + 1;
        }
        if (texto.contains("URGENTE")) {
            pontuacao = pontuacao + 1;
        }
        if (texto.length() < 10) {
            pontuacao = pontuacao + 1;
        }

        return pontuacao;
    }

    public static void adicionarNoticiaComClassificacaoManual(Scanner sc) {
        String texto = capturarTextoNoticia(sc);
        String classificacao = capturarClassificacao(sc);

        if (classificacao.equals("")) {
            criarNoticia(texto, null);
        } else {
            criarNoticia(texto, classificacao);
        }
    }
    public static String capturarTextoNoticia(Scanner sc) {
        System.out.print("Digite o texto: ");
        return sc.nextLine();
    }

    public static String capturarClassificacao(Scanner sc) {
        System.out.print("Digite classificacao: ");
        return sc.nextLine();
    }

    public static void adicionarNoticiaComClassificacaoAutomatica(Scanner sc) {
        String texto = capturarTextoNoticia(sc);

        String classificacao = classificarTextoDaNoticiaAutomatico(texto);
        criarNoticia(texto, classificacao);
    }

    public static void menu() {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("1 - adicionar manual");
            System.out.println("2 - adicionar automatico");
            System.out.println("3 - listar");
            System.out.println("4 - sair");

            String op = sc.nextLine();

            if (op.equals("1")) {
                adicionarNoticiaComClassificacaoManual(sc);
            } else if (op.equals("2")) {
                adicionarNoticiaComClassificacaoAutomatica(sc);
            } else if (op.equals("3")) {
                listaTodasNoticias();
            } else if (op.equals("4")) {
                break;
            } else {
                System.out.println("errado");
            }
        }

        sc.close();
    }

    // inicia programa
    public static void main(String[] args) {
        menu();
    }
}
