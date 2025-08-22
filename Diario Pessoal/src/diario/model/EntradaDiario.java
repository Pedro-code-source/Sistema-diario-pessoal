package diario.model;

import java.time.LocalDate;
import java.util.List;

/*
 * Classe modelo do sistema de diário.
 * Não utiliza nenhum padrão de projeto diretamente, mas é a base para os outros padrões.
 */
public class EntradaDiario {
    private String titulo;
    private String conteudo;
    private LocalDate data;
    private List<String> tags;

    public EntradaDiario(String titulo, String conteudo, LocalDate data, List<String> tags) {
        this.titulo = titulo;
        this.conteudo = conteudo;
        this.data = data;
        this.tags = tags;
    }

    public String getTitulo() { return titulo; }
    public String getConteudo() { return conteudo; }
    public LocalDate getData() { return data; }
    public List<String> getTags() { return tags; }

    @Override
    public String toString() {
        return "[" + data + "] " + titulo + " - Tags: " + tags;
    }
}
