import java.time.LocalDateTime;
import java.util.Objects;

public class Anotacoes {

    private int id;
    private String texto;
    private LocalDateTime dataCriacao;
    private boolean ativa;

    public Anotacoes(int id, String texto) {
        if (texto == null || texto.isBlank()) {
            throw new IllegalArgumentException("Texto da anotação não pode ser vazio.");
        }

        this.id = id;
        this.texto = texto;
        this.dataCriacao = LocalDateTime.now();
        this.ativa = true;
    }

    public int getId() {
        return id;
    }

    public String getTexto() {
        if (!ativa) {
            throw new IllegalStateException("Anotação removida.");
        }
        return texto;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public boolean isAtiva() {
        return ativa;
    }

    public void editar(String novoTexto) {
        if (!ativa) {
            throw new IllegalStateException("Não é possível editar uma anotação removida.");
        }
        if (novoTexto == null || novoTexto.isBlank()) {
            throw new IllegalArgumentException("Novo texto inválido.");
        }
        this.texto = novoTexto;
    }

    public void remover() {
        if (!ativa) {
            throw new IllegalStateException("Anotação já está removida.");
        }
        this.ativa = false;
    }

    @Override
    public String toString() {
        if (!ativa) return "";
        return "ID: " + id +
                " | Texto: " + texto +
                " | Data: " + dataCriacao;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Anotacoes)) return false;
        Anotacoes that = (Anotacoes) o;
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}