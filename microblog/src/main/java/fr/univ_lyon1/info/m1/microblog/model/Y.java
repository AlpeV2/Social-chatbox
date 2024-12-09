package fr.univ_lyon1.info.m1.microblog.model;

import fr.univ_lyon1.info.m1.microblog.model.session.Context;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringWords;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringDate;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingBookmark;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingScore;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingSearchBar;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingDate;

import java.util.List;
import java.util.Observable;

/**
 * Toplevel class for the Y microbloging application's model.
 */
public class Y extends Observable {

    private Context sessionContext;

    private SortingSearchBar sortingSearchBar = new SortingSearchBar();

    public List<SortingStrategy> getAllSortingStartegy() {
        return List.of(new SortingScore(), new SortingBookmark(), new SortingDate());
    }

    public List<ScoringStrategy> getAllScoringStrategy() {
        return List.of(new ScoringWords(), new ScoringDate());
    }

    public void setSessionContext(final Context sessionContext) {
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

    /**
     * Set the sorting strategy on the context.
     * @param selected
     */
    public void setSortingStrategy(final SortingStrategy selected) {
        this.sessionContext.setSortingStrategy(selected);
    }

    /**
     * Set the sorting strategy for the search bar.
     * @param s
     */
    public void setSortingStrategy(final String s) {
        sortingSearchBar.setResearch(s);
        this.sessionContext.setSortingStrategy(sortingSearchBar);
    }

    public SortingStrategy getSortingStrategy() {
        return sessionContext.getSortingStrategy();
    }

    /**
     * Set the scoring strategy on the context.
     * @param selected
     */
    public void setScoringStrategy(final ScoringStrategy selected) {
        this.sessionContext.setScoringStrategy(selected);
    }

    public ScoringStrategy getScoringStrategy() {
        return sessionContext.getScoringStrategy();
    }
}
