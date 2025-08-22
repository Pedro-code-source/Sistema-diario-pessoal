package diario.factory;

import diario.model.EntradaDiario;
import java.time.LocalDate;
import java.util.List;

/*
 * Padrão aplicado: Factory Method
 * Função: Criar instâncias de EntradaDiario de forma centralizada.
 * Justificativa: Permite alterar a forma de criação das entradas sem modificar a classe principal.
 */
public class EntradaFactory {
    public static EntradaDiario criarEntrada(String titulo, String conteudo, List<String> tags) {
        return new EntradaDiario(titulo, conteudo, LocalDate.now(), tags);
    }
}
