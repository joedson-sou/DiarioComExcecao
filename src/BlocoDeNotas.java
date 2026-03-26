import java.util.ArrayList;
import java.util.List;

public class BlocoDeNotas {

    private List<Anotacoes> anotacoes = new ArrayList<>();
    private int contadorId = 1;

    public void adicionar(String texto) {
        Anotacoes nova = new Anotacoes(contadorId++, texto);
        anotacoes.add(nova);
    }

    public void editar(int id, String novoTexto) {
        Anotacoes a = buscarPorId(id);
        a.editar(novoTexto);
    }

    public void remover(int id) {
        Anotacoes a = buscarPorId(id);
        a.remover();
    }

    public List<Anotacoes> listar() {
        if (anotacoes.isEmpty()) {
            throw new IllegalStateException("Nenhuma anotação cadastrada.");
        }

        List<Anotacoes> ativas = new ArrayList<>();

        for (Anotacoes a : anotacoes) {
            if (a.isAtiva()) {
                ativas.add(a);
            }
        }

        if (ativas.isEmpty()) {
            throw new IllegalStateException("Não há anotações ativas.");
        }

        return ativas;
    }

    public List<Anotacoes> buscar(String textoBusca) {
        if (textoBusca == null || textoBusca.isBlank()) {
            throw new IllegalArgumentException("Texto de busca inválido.");
        }

        List<Anotacoes> resultado = new ArrayList<>();

        for (Anotacoes a : anotacoes) {
            if (a.isAtiva() && a.getTexto().toLowerCase().contains(textoBusca.toLowerCase())) {
                resultado.add(a);
            }
        }

        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("Nenhuma anotação encontrada.");
        }

        return resultado;
    }

    private Anotacoes buscarPorId(int id) {
        for (Anotacoes a : anotacoes) {
            if (a.getId() == id) {
                return a;
            }
        }
        throw new IllegalArgumentException("Anotação com ID " + id + " não encontrada.");
    }
}