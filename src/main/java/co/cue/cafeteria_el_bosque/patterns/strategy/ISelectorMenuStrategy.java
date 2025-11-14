package co.cue.cafeteria_el_bosque.patterns.strategy;

import co.cue.cafeteria_el_bosque.models.entities.menu.IMenuFactory;

public interface ISelectorMenuStrategy {
    IMenuFactory seleccionarFactory();
}
