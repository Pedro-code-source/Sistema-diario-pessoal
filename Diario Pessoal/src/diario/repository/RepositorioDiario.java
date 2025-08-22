package diario.repository;

import diario.model.EntradaDiario;
import diario.observer.Observer;
import diario.observer.Subject;

import java.util.ArrayList;
import java.util.List;

/*
 * Padrões aplicados:
 * 1. Singleton -> Garante que existe apenas uma instância do repositório em toda a aplicação.
 * 2. Observer -> Implementa o Subject para notificar observadores quando novas entradas são adicionadas.
 */
public class RepositorioDiario implements Subject {
    private static RepositorioDiario instancia; // Singleton
    private List<EntradaDiario> entradas;
    private List<Observer> observers;

    private RepositorioDiario() { // Construtor privado (Singleton)
        entradas = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public static RepositorioDiario getInstancia() { // Método de acesso único
        if (instancia == null) {
            instancia = new RepositorioDiario();
        }
        return instancia;
    }

    public void adicionarEntrada(EntradaDiario entrada) {
        entradas.add(entrada);
        notificarObservers(entrada); // Observer
    }

    public List<EntradaDiario> getEntradas() {
        return entradas;
    }

    // Métodos do Subject (Observer)
    @Override
    public void registrarObserver(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void removerObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notificarObservers(EntradaDiario entrada) {
        for (Observer obs : observers) {
            obs.atualizar(entrada);
        }
    }
}
