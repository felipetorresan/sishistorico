import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        HistoricoNavegacao navegador = new HistoricoNavegacao();
        Scanner scanner = new Scanner(System.in);
        int opcao = 0;

        do {
            System.out.println("\n MENU DO NAVEGADOR WEB SIMULADO    ");

            // Exibição do status atual do navegador de forma segura
            if (navegador.getPaginaAtual() != null) {
                System.out.println(" PAGINA ATUAL: " + navegador.getPaginaAtual().getTitulo());
                System.out.println(" URL ATUAL:    " + navegador.getPaginaAtual().getUrl());
            } else {
                System.out.println(" STATUS: [Nenhuma pagina aberta / historico vazio]");
            }
            System.out.println("----------------------------------------");
            System.out.println("1. visitar nova pagina");
            System.out.println("2. voltar pagina (<-)");
            System.out.println("3. avancar pagina (->)");
            System.out.println("4. visualizar historico completo");
            System.out.println("5. remover pagina por URL");
            System.out.println("6. sair do programa");
            System.out.print("escolha: ");

            // validação para fazer que letras n quebrem o menu
            if (!scanner.hasNextInt()) {
                System.out.println("opc invalida.");
                scanner.next(); // limpa entrada incorrta
                continue;
            }

            opcao = scanner.nextInt();
            scanner.nextLine(); // Limpa o buffer de quebra de linha

            switch (opcao) {
                case 1:
                    System.out.print("Digite o título da página: ");
                    String titulo = scanner.nextLine();
                    System.out.print("Digite a URL do site: ");
                    String url = scanner.nextLine();
                    navegador.visitarPagina(titulo, url);
                    break;

                case 2:
                    navegador.voltarPagina();
                    break;

                case 3:
                    navegador.avancarPagina();
                    break;

                case 4:
                    navegador.verHistorico();
                    break;

                case 5:
                    System.out.print("Digite a URL para remover: ");
                    String urlParaRemover = scanner.nextLine();
                    navegador.removerPagina(urlParaRemover);
                    break;

                case 6:
                    System.out.println("encerrando . . .");
                    break;

                default:
                    System.out.println("invalida");
                    break;
            }

        } while (opcao != 6);

        scanner.close();
    }
}
