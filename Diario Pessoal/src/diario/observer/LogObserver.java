package diario.observer;

import diario.model.EntradaDiario;

/*
 * Padrão aplicado: Observer (Observador concreto)
 * Função: Implementa o comportamento ao receber notificações (ex: imprimir log no console).
 */
public class LogObserver implements Observer {
    @Override
    public void atualizar(EntradaDiario entrada) {
        System.out.println("📌 Nova entrada adicionada: " + entrada.getTitulo());
    }
}
