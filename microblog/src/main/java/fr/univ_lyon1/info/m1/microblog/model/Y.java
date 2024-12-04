package fr.univ_lyon1.info.m1.microblog.model;

import fr.univ_lyon1.info.m1.microblog.model.session.Context;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingBookmark;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingDate;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;

import java.util.List;
import java.util.Observable;

/**
 * Toplevel class for the Y microbloging application's model.
 */
public class Y extends Observable {

    private Context sessionContext;

    public List<SortingStrategy> getAllSortingStartegy() {
        return List.of(new SortingDate(), new SortingBookmark());
    }

    public void setSessionContext(Context sessionContext) {
        this.sessionContext = sessionContext;
    }

    public User getUser() {
        return sessionContext.getUser();
    }

    /**
     * Update the view.
     */
    public void update() {
        setChanged();
        notifyObservers();
    }

    public void setSortingStrategy(final SortingStrategy selected) {
        this.sessionContext.setSortingStrategy(selected);
    }

    public SortingStrategy getSortingStrategy() {
        return sessionContext.getSortingStrategy();
    }
}
