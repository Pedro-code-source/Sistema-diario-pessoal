package diario.observer;

import diario.model.EntradaDiario;

/*
 * Padrão aplicado: Observer (Interface)
 * Função: Define o contrato que todos os observadores devem implementar.
 * Justificativa: Permite notificar múltiplos objetos quando uma entrada é adicionada.
 */
public interface Observer {
    void atualizar(EntradaDiario entrada);
}
