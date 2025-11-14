package co.cue.cafeteria_el_bosque.patterns.strategy;

import co.cue.cafeteria_el_bosque.models.entities.menu.IMenuFactory;
import co.cue.cafeteria_el_bosque.models.entities.menu.concretefactory.InviernoFactory;

public class EstrategiaEstacionInvierno implements ISelectorMenuStrategy {

    @Override
    public IMenuFactory seleccionarFactory() {
        System.out.println("LOGICA (Estrategia): Seleccionando InviernoFactory.");
        return new InviernoFactory();
    }
}
