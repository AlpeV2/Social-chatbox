package fr.univ_lyon1.info.m1.microblog.model.session;

import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringDate;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringWords;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingBookmark;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingScore;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

/**
 * The class of tests for context.
 */
class ContextTest {

    private User userTest = new User("test");
    private Context contextTest = new Context(userTest);
    private ScoringStrategy scoringStrategytest = new ScoringDate();
    private SortingStrategy sortingStrategytest = new SortingBookmark();

    /**
     * set the user on the context, verify if is the good one applicated.
     */
    @Test
    void setUser() {
        User userTest2 = new User("test2");
        contextTest.setUser(userTest2);
        assertEquals(userTest2, contextTest.getUser());
    }

    /**
     * get the user of the context, verify if is the good one.
     */
    @Test
    void getUser() {
        User userTest2 = new User("test2");
        assertEquals(userTest, contextTest.getUser());
        assertNotEquals(userTest2, contextTest.getUser());
    }

    /**
     * get the sorting strategy of the context.
     * verify if is the good strategy.
     */
    @Test
    void getSortingStrategy() {
        assert contextTest.getSortingStrategy() instanceof SortingScore;
    }

    /**
     * set the sorting strategy of the context.
     * verify if is the good strategy applicated.
     */
    @Test
    void setSortingStrategy() {
        contextTest.setSortingStrategy(sortingStrategytest);
        assert contextTest.getSortingStrategy() instanceof SortingBookmark;
    }

    /**
     * get the scoring strategy of the context.
     * verify if is the good strategy.
     */
    @Test
    void getScoringStrategy() {
        assert contextTest.getScoringStrategy() instanceof ScoringWords;
    }

    /**
     * set the scoring strategy of the context.
     * verify if is the good strategy applicated.
     */
    @Test
    void setScoringStrategy() {
        contextTest.setScoringStrategy(scoringStrategytest);
        assert contextTest.getScoringStrategy() instanceof ScoringDate;
    }
}
