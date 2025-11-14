package co.cue.cafeteria_el_bosque.patterns.observers;

public interface Subject {
    void addObserver(Observer o); // Agregar un observador
    void removeObserver(Observer o); // Quitar un observador
    void notifyObservers(); // Notificar a todos los observadores
}
