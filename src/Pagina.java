import java.time.LocalDateTime;

public class Pagina {
    private String titulo;
    private String url;
    private LocalDateTime horarioAcesso;
//ponteiros pra prox/prev pagina
    protected Pagina proximo;
    protected Pagina anterior;
//construtor
    public Pagina(String titulo, String url){
        this.titulo = titulo;
        this.url = url;
        this.horarioAcesso = LocalDateTime.now();
        this.proximo = null;
        this.anterior = null;
    }
//getters setters
    public String getTitulo() {return titulo;}
    public String getUrl() {return url;}
    public LocalDateTime getHorarioAcesso() {return horarioAcesso;}

    @Override
    public String toString() {
        return String.format("[%s] %s (%s)", horarioAcesso.toLocalTime(), titulo, url);
    }
}
