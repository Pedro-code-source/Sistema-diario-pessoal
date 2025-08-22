package diario.strategy;

import diario.model.EntradaDiario;
import java.util.List;

/*
 * Padrão aplicado: Strategy
 * Função: Define a interface que todas as estratégias de busca devem implementar.
 * Justificativa: Permite trocar dinamicamente a forma de buscar entradas (por título, tag, etc.) sem alterar o repositório ou a Main.
 */
public interface BuscaStrategy {
    List<EntradaDiario> buscar(List<EntradaDiario> entradas, String termo);
}
