package fr.univ_lyon1.info.m1.microblog.model.session;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringDate;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringWords;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingDate;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingScore;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;

public class Context {
    private User user;
    private SortingStrategy sortingStrategy;
    private ScoringStrategy scoringStrategy;

    public Context(User user) {
        this.user = user;
        this.sortingStrategy = new SortingScore();
        this.scoringStrategy = new ScoringWords();
    }

    public void setUser(User user) {
        this.user = user;
    }

    public User getUser() {
        return user;
    }

    public SortingStrategy getSortingStrategy() {
        return sortingStrategy;
    }

    public void setSortingStrategy(final SortingStrategy sortingStrategy) {
        this.sortingStrategy = sortingStrategy;
    }

    public ScoringStrategy getScoringStrategy() {
        return scoringStrategy;
    }

    public void setScoringStrategy(ScoringStrategy scoringStrategy) {
        this.scoringStrategy = scoringStrategy;
    }
}
