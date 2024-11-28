package fr.univ_lyon1.info.m1.microblog.model;

import fr.univ_lyon1.info.m1.microblog.model.strategy.SortingBookmark;
import fr.univ_lyon1.info.m1.microblog.model.strategy.SortingDate;
import fr.univ_lyon1.info.m1.microblog.model.strategy.SortingStrategy;

import java.util.ArrayList;
import java.util.List;
import java.util.Observable;

/**
 * Toplevel class for the Y microbloging application's model.
 */
public class Y extends Observable {

    public List<SortingStrategy> getAllSortingStartegy (){
        return List.of(new SortingDate(), new SortingBookmark());
    }

    /**
     * Update the view.
     */
    public void update() {
        setChanged();
        notifyObservers();
    }
}
