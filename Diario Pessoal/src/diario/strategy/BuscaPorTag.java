package diario.strategy;

import diario.model.EntradaDiario;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Padrão aplicado: Strategy (concreto)
 * Função: Implementa a busca por tag usando a interface BuscaStrategy.
 */
public class BuscaPorTag implements BuscaStrategy {
    @Override
    public List<EntradaDiario> buscar(List<EntradaDiario> entradas, String termo) {
        return entradas.stream()
                .filter(e -> e.getTags().stream()
                        .anyMatch(tag -> tag.equalsIgnoreCase(termo)))
                .collect(Collectors.toList());
    }
}
