package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Observable;

/**
 * Toplevel class for the Y microbloging application's model.
 */
public class Y extends Observable {

    /**
     * Update the view.
     */
    public void update() {
        setChanged();
        notifyObservers();
    }
}
