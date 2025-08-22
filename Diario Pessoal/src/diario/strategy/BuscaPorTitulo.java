package diario.strategy;

import diario.model.EntradaDiario;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Padrão aplicado: Strategy (concreto)
 * Função: Implementa a busca por título usando a interface BuscaStrategy.
 */
public class BuscaPorTitulo implements BuscaStrategy {
    @Override
    public List<EntradaDiario> buscar(List<EntradaDiario> entradas, String termo) {
        return entradas.stream()
                .filter(e -> e.getTitulo().toLowerCase().contains(termo.toLowerCase()))
                .collect(Collectors.toList());
    }
}
