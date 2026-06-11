public class HistoricoNavegacao {
    private Pagina inicio;
    private Pagina fim;
    private Pagina paginaAtual;

    public HistoricoNavegacao() {
        this.inicio = null;
        this.fim = null;
        this.paginaAtual = null;
    }

    // adicionar paggina
    public void visitarPagina(String titulo, String url) {
        Pagina novaPagina = new Pagina(titulo, url);

        // se usuario voltou paginas e acessou site,
        // historico pra frente vai ser limpo
        if (paginaAtual != null && paginaAtual.proximo != null) {
            paginaAtual.proximo = null;
            fim = paginaAtual;
        }

        if (inicio == null) { // historico vazio
            inicio = novaPagina;
            fim = novaPagina;
        } else { // add no fim
            fim.proximo = novaPagina;
            novaPagina.anterior = fim;
            fim = novaPagina;
        }

        paginaAtual = fim; // A página atual passa a ser a recém-visitada
        System.out.println("Visitando: " + paginaAtual.getUrl());
    }

    public Pagina getPaginaAtual() {
        return this.paginaAtual;
    }

    public void voltarPagina() {
        if (paginaAtual == null) {
            System.out.println("Não há nenhuma página aberta no momento.");
            return; // Sai do método mais cedo, impedindo o erro
        }
        if (paginaAtual.anterior != null) {
            paginaAtual = paginaAtual.anterior;
            System.out.println("voltou para: " + paginaAtual.getUrl());
        } else {
            System.out.println("sem paginas para voltar.");
        }
    }

    public void avancarPagina() {
        if (paginaAtual != null && paginaAtual.anterior != null) {
            paginaAtual = paginaAtual.proximo = null;
            System.out.println("avancou para: " + paginaAtual.getUrl());
        } else {
            System.out.println("sem paginas para avancar.");
        }

    }
    public void verHistorico() {
        if (inicio == null) {
            System.out.println("historico vaziu.");
            return;
        }
        System.out.print("\nhistorico completo");
        Pagina auxiliar = inicio;
        while (auxiliar != null) {
            if (auxiliar == paginaAtual) {
                System.out.println(" -> " + auxiliar + " [VOCE ESTA AQUI]");
            } else {
                System.out.println("    " + auxiliar);
            }
            auxiliar = auxiliar.proximo;
        }
        System.out.println("---------------------------\n");
    }
    public void removerPagina(String url) {
        if (inicio == null) return;

        Pagina atual = inicio;

        while (atual != null) {
            if (atual.getUrl().equals(url)) {

                // move usuario antes de apagar
                if (atual == paginaAtual) {
                    if (atual.anterior != null) {
                        paginaAtual = atual.anterior;
                    } else if (atual.proximo != null) {
                        paginaAtual = atual.proximo;
                    } else {
                        paginaAtual = null;
                    }
                }

                // ponteiro pra anterior
                if (atual.anterior != null) {
                    atual.anterior.proximo = atual.proximo;
                } else {
                    inicio = atual.proximo; // era primeiro
                }

                // ponteiro pra proximo
                if (atual.proximo != null) {
                    atual.proximo.anterior = atual.anterior;
                } else {
                    fim = atual.anterior; // era ultimo
                }

                System.out.println("Página '" + url + "' removida com sucesso.");
                return; // remove a url se eencontrada
            }

            atual = atual.proximo;
        }
        System.out.println("URL não encontrada no histórico.");
    }
}