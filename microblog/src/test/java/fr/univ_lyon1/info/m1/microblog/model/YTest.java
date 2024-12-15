package fr.univ_lyon1.info.m1.microblog.model;

import fr.univ_lyon1.info.m1.microblog.model.session.Context;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingSearchBar;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;

import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

/**
 * The class of tests for Y.
 */
class YTest {


    private User userTest = new User("userTest");
    private Y yTest = new Y();
    private Context contextTest = new Context(userTest);
    private SortingSearchBar sortingSearchBarTest = new SortingSearchBar();
    private SortingStrategy sortingStrategyTest;
    private ScoringStrategy scoringStrategyTest;


    /**
     * return all sorting strategy in the model, normally isn't to be empty.
     */
    @Test
    void getAllSortingStartegy() {
        List<SortingStrategy> resultStrategy = yTest.getAllSortingStartegy();
        assertNotNull(resultStrategy);
        assert (!resultStrategy.isEmpty());
    }

    /**
     * return all scoring strategy in the model, normally isn't to be empty.
     */
    @Test
    void getAllScoringStrategy() {
        List<ScoringStrategy> resultStrategy = yTest.getAllScoringStrategy();
        assertNotNull(resultStrategy);
        assert (!resultStrategy.isEmpty());
    }

    /**
     * set the session context, by setting the scoring and the sorting strategy.
     * verify if they are setting right.
     */
    @Test
    void setSessionContext() {
        contextTest.setScoringStrategy(scoringStrategyTest);
        contextTest.setSortingStrategy(sortingStrategyTest);
        yTest.setSessionContext(contextTest);
        assertThat(yTest.getScoringStrategy(), is(scoringStrategyTest));
        assertThat(yTest.getSortingStrategy(), is(sortingStrategyTest));
    }


    /**
     * get the user from the context, verify if is the right user.
     */
    @Test
    void getUser() {
        contextTest.setUser(userTest);
        yTest.setSessionContext(contextTest);
        assertThat(yTest.getUser(), is(userTest));
    }

    @Test
    void update() {
    }

    /**
     * set the sorting strategy for the context of the model.
     * verify if is the right strategy.
     */
    @Test
    void setSortingStrategy() {
        yTest.setSessionContext(contextTest);
        yTest.setSortingStrategy(sortingStrategyTest);
        assertThat(yTest.getSortingStrategy(), is(sortingStrategyTest));
    }

    /**
     * get the sorting strategy for the context of the model.
     * verify if is the right strategy.
     */
    @Test
    void getSortingStrategy() {
        yTest.setSessionContext(contextTest);
        yTest.setSortingStrategy(sortingStrategyTest);
        assertThat(yTest.getSortingStrategy(), is(sortingStrategyTest));
    }

    /**
     * set the scoring strategy for the context of the model.
     * verify if is the right strategy.
     */
    @Test
    void setScoringStrategy() {
        yTest.setSessionContext(contextTest);
        yTest.setScoringStrategy(scoringStrategyTest);
        assertThat(yTest.getScoringStrategy(), is(scoringStrategyTest));
    }

    /**
     * set the scoring strategy for the context of the model.
     * verify if is the right strategy.
     */
    @Test
    void getScoringStrategy() {
        yTest.setSessionContext(contextTest);
        yTest.setScoringStrategy(scoringStrategyTest);
        assertThat(yTest.getScoringStrategy(), is(scoringStrategyTest));
    }

    /**
     * set the scoring strategy for the context (searching bar).
     * verify if is the right strategy.
     */
    @Test
    void setSortingStrategy1() {
        String testWord = "test";
        yTest.setSessionContext(contextTest);
        yTest.setSortingStrategy(testWord);
        sortingSearchBarTest.setResearch(testWord);
        assert (yTest.getSortingStrategy() instanceof SortingSearchBar);
    }
}
