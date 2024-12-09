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

class YTest {

    private User userTest = new User("test");
    private Y yTest = new Y();
    private Context contextTest = new Context(userTest);
    private SortingSearchBar sortingSearchBarTest = new SortingSearchBar();
    private SortingStrategy sortingStrategy;
    private ScoringStrategy scoringStrategy;


    @Test
    void getAllSortingStartegy() {
        List<SortingStrategy> resultStrategy = yTest.getAllSortingStartegy();
        assertNotNull(resultStrategy);
        assert (!resultStrategy.isEmpty());
    }

    @Test
    void getAllScoringStrategy() {
        List<ScoringStrategy> resultStrategy = yTest.getAllScoringStrategy();
        assertNotNull(resultStrategy);
        assert (!resultStrategy.isEmpty());
    }

    @Test
    void setSessionContext() {
        contextTest.setScoringStrategy(scoringStrategy);
        contextTest.setSortingStrategy(sortingStrategy);
        yTest.setSessionContext(contextTest);
        assertThat(yTest.getScoringStrategy(), is(scoringStrategy));
        assertThat(yTest.getSortingStrategy(), is(sortingStrategy));
    }

    @Test
    void getUser() {
        contextTest.setUser(userTest);
        yTest.setSessionContext(contextTest);
        assertThat(yTest.getUser(), is(userTest));
    }

    @Test
    void update() {

    }

    @Test
    void setSortingStrategy() {
        yTest.setSessionContext(contextTest);
        yTest.setSortingStrategy(sortingStrategy);
        assertThat(yTest.getSortingStrategy(), is(sortingStrategy));
    }

    @Test
    void getSortingStrategy() {
        yTest.setSessionContext(contextTest);
        yTest.setSortingStrategy(sortingStrategy);
        assertThat(yTest.getSortingStrategy(), is(sortingStrategy));
    }

    @Test
    void setScoringStrategy() {
        yTest.setSessionContext(contextTest);
        yTest.setScoringStrategy(scoringStrategy);
        assertThat(yTest.getScoringStrategy(), is(scoringStrategy));
    }

    @Test
    void getScoringStrategy() {
        yTest.setSessionContext(contextTest);
        yTest.setScoringStrategy(scoringStrategy);
        assertThat(yTest.getScoringStrategy(), is(scoringStrategy));
    }


    @Test
    void testSetSortingStrategy1() {
        String testWord = "test";
        yTest.setSessionContext(contextTest);
        yTest.setSortingStrategy(testWord);
        sortingSearchBarTest.setResearch(testWord);
        assert (yTest.getSortingStrategy() instanceof SortingSearchBar);
    }
}
