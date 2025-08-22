package diario.observer;

import diario.model.EntradaDiario;

/*
 * Padrão aplicado: Observer (Subject)
 * Função: Define o contrato que o sujeito deve implementar para registrar, remover e notificar observadores.
 * Justificativa: Cria desacoplamento entre o repositório e os observadores.
 */
public interface Subject {
    void registrarObserver(Observer observer);
    void removerObserver(Observer observer);
    void notificarObservers(EntradaDiario entrada);
}
