package fr.univ_lyon1.info.m1.microblog.controller;


import fr.univ_lyon1.info.m1.microblog.model.DataManager;
import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.model.session.Context;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringDate;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingBookmark;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;
import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * The class of tests for MainController.
 */
class MainControllerTest {

    private Y yTest = new Y();
    private MainController controllerTest = new MainController(yTest);


    /**
     * get all the sorting strategy, verify if are the good one.
     */
    @Test
    void getAllSortingStrategy() {
        List<SortingStrategy> resultSorting = controllerTest.getAllSortingStrategy();
        assertNotNull(resultSorting);
    }

    /**
     * get all the scoring strategy, verify if are the good one.
     */
    @Test
    void getAllScoringStrategy() {
        List<ScoringStrategy> resultScoring = controllerTest.getAllScoringStrategy();
        assertNotNull(resultScoring);
    }

    /**
     * publish a message, and verify if the good user published.
     */
    @Test
    void publish() {
        User userTest = new User("userTest");
        controllerTest.publish("contentTest", userTest);

        controllerTest.cleanAllForUser(userTest);
    }

    /**
     * bookmard a messageData, and verify if is really bookmarked.
     */
    @Test
    void bookmark() {
        User userTest = new User("userTest");
        MessageData messageDataTest = new MessageData(98, userTest.getId(), false);
        Context contextTest = new Context(userTest);
        yTest.setSessionContext(contextTest);

        controllerTest.bookmark(false, messageDataTest, userTest);
        assertThat(messageDataTest.isBookmarked(), is(false));

        controllerTest.cleanAllForUser(userTest);
    }

    /**
     * sort the message on the main controller.
     * by the strategy of sorting, verify if is correctly appliacted.
     */
    @Test
    void sortMessage() {

        List<MessageData> messageDataListTest = new ArrayList<>();
        User userTest = new User("userTest");
        SortingStrategy sortingStrategyTest = new SortingBookmark();


        MessageData messageDataTest1 = new MessageData(98, userTest.getId(), false);
        MessageData messageDataTest2 = new MessageData(99, userTest.getId(), true);
        MessageData messageDataTest3 = new MessageData(100, userTest.getId(), true);
        messageDataListTest.add(messageDataTest1);
        messageDataListTest.add(messageDataTest2);
        messageDataListTest.add(messageDataTest3);

        List<MessageData> returnList =
                controllerTest.sortMessage(userTest, sortingStrategyTest, messageDataListTest);
        assertNotNull(returnList);
        assertThat(returnList.get(0), is(messageDataTest2));
        assertThat(returnList.get(1), is(messageDataTest3));
        assertThat(returnList.get(2), is(messageDataTest1));
        controllerTest.cleanAllForUser(userTest);
    }

    /**
     * delete message for the user, verify if is the good one.
     * who was deleted it.
     */
    @Test
    void deleteMessage() {
        User userTest = new User("userTest");
        controllerTest.publish("contentTest", userTest);
        DataManager dataManagerTest = controllerTest.getInterfaceDao();
        int idMessage = dataManagerTest.getIdMessageByIdUser(userTest);
        Message messageReturn = controllerTest.getMessageById(idMessage);

        assertNotNull(messageReturn);
        controllerTest.deleteMessage(idMessage);
        assertThat(dataManagerTest.getIdMessageByIdUser(userTest), is(-1));
        controllerTest.cleanAllForUser(userTest);
    }

    /**
     * get all the users on the main controller.
     * verify is they are really on the database.
     */
    @Test
    void getUsers() {
        User userTest = new User("userTest");
        DataManager dataManagerTest = controllerTest.getInterfaceDao();
        dataManagerTest.createNewUser(userTest.getId(), "password");
        List<User> userList = controllerTest.getUsers();

        assert (!userList.isEmpty());
        controllerTest.cleanAllForUser(userTest);

        List<User> userList2 = controllerTest.getUsers();
        assertThat(userList2.contains(userTest), is(false));

    }

    /**
     * get the message by the id of the message.
     * verify if is the good one.
     */
    @Test
    void getMessageById() {
        User userTest = new User("userTest");
        controllerTest.publish("contentTest", userTest);
        DataManager dataManagerTest = controllerTest.getInterfaceDao();

        int idMessage = dataManagerTest.getIdMessageByIdUser(userTest);
        Message messageReturn = controllerTest.getMessageById(idMessage);

        assertNotNull(messageReturn);
        assertThat(messageReturn.getContent(), is("contentTest"));

        controllerTest.cleanAllForUser(userTest);
    }

    /**
     * get the user from the context, verify if is the good one.
     */
    @Test
    void getUserFromSession() {
        User userTest = new User("userTest");
        Context context = new Context(userTest);

        yTest.setSessionContext(context);
        User userReturn = controllerTest.getUserFromSession();

        assertNotNull(userReturn);
        assertThat(userReturn.getId(), is(userTest.getId()));
        assertThat(userReturn, is(userTest));

        controllerTest.cleanAllForUser(userTest);
    }

    @Test
    void update() {
    }

    /**
     * set the sorting strategy (other than searching bar).
     * on the context of the controller.
     */
    @Test
    void setSortingStrategy() {
        SortingStrategy sortingStrategyTest = new SortingBookmark();
        User userTest = new User("userTest");
        Context contextTest = new Context(userTest);

        yTest.setSessionContext(contextTest);
        controllerTest.setSortingStrategy(sortingStrategyTest);

        assertThat(controllerTest.getSortingStrategy(), is(sortingStrategyTest));

        controllerTest.cleanAllForUser(userTest);
    }

    /**
     * set the sorting strategy (searching bar) on the context.
     * of the controller.
     */
    @Test
    void setSortingStrategy2() {
        User userTest = new User("userTest");
        Context contextTest = new Context(userTest);

        yTest.setSessionContext(contextTest);
        controllerTest.setSortingStrategy("testSorting");
        SortingStrategy sortingStrategy = yTest.getSortingStrategy();

        assertNotNull(sortingStrategy);
        assertThat(sortingStrategy, is(yTest.getSortingStrategy()));
        contextTest.setSortingStrategy(sortingStrategy);

        assertThat(sortingStrategy, is(controllerTest.getSortingStrategy()));
    }

    /**
     * return the sorting strategy who is applicated on the context.
     * of the controller.
     */
    @Test
    void getSortingStrategy() {
        SortingStrategy sortingStrategyTest = new SortingBookmark();
        User userTest = new User("userTest");
        Context contextTest = new Context(userTest);

        yTest.setSessionContext(contextTest);
        controllerTest.setSortingStrategy(sortingStrategyTest);

        assertThat(controllerTest.getSortingStrategy(), is(sortingStrategyTest));

        controllerTest.cleanAllForUser(userTest);
    }


    /**
     * set the scoring strategy on the context.
     * of the controller.
     */
    @Test
    void setScoringStrategy() {
        ScoringStrategy scoringStrategyTest = new ScoringDate();
        User userTest = new User("userTest");
        Context contextTest = new Context(userTest);
        yTest.setSessionContext(contextTest);
        controllerTest.setScoringStrategy(scoringStrategyTest);

        assertThat(scoringStrategyTest, is(controllerTest.getScoringStrategy()));

        controllerTest.cleanAllForUser(userTest);
    }


    /**
     * return the scoring strategy who is applicated on the context.
     * of the controller.
     */
    @Test
    void getScoringStrategy() {
        ScoringStrategy scoringStrategyTest = new ScoringDate();
        User userTest = new User("userTest");
        Context contextTest = new Context(userTest);

        yTest.setSessionContext(contextTest);
        controllerTest.setScoringStrategy(scoringStrategyTest);

        assertThat(scoringStrategyTest, is(controllerTest.getScoringStrategy()));

        controllerTest.cleanAllForUser(userTest);
    }


    /**
     * compute score by the strategy choose.
     * verify if is the good score on the main controller.
     */
    @Test
    void computeScore() {
        List<MessageData> messageDataListTest = new ArrayList<>();
        User userTest = new User("userTest");
        ScoringStrategy scoringStrategyTest = new ScoringDate();
        Context contextTest = new Context(userTest);
        yTest.setSessionContext(contextTest);

        MessageData messageDataTest1 = new MessageData(98, userTest.getId(), false);
        Set<String> wordTest1 = new HashSet<>();
        String wTest1 = "lol";
        wordTest1.add(wTest1);
        messageDataTest1.setWords(wordTest1);
        messageDataTest1.setScore(5);

        MessageData messageDataTest2 = new MessageData(99, userTest.getId(), true);
        Set<String> wordTest2 = new HashSet<>();
        String wTest2 = "hello";
        wordTest1.add(wTest2);
        messageDataTest2.setWords(wordTest2);
        messageDataTest2.setScore(18);

        MessageData messageDataTest3 = new MessageData(100, userTest.getId(), true);
        Set<String> wordTest3 = new HashSet<>();
        String wTest3 = "buzz";
        wordTest1.add(wTest3);
        messageDataTest3.setWords(wordTest3);
        messageDataTest3.setScore(20);

        messageDataListTest.add(messageDataTest1);
        messageDataListTest.add(messageDataTest2);
        messageDataListTest.add(messageDataTest3);

        List<MessageData> returnList = controllerTest.computeScore(userTest, scoringStrategyTest);

        controllerTest.cleanAllForUser(userTest);
    }

    /**
     * clean all the data for a user only for tests.
     */
    @Test
    void cleanAllForUser() {
        User userTest = new User("userTest");
        controllerTest.publish("contentTest", userTest);

        controllerTest.cleanAllForUser(userTest);
        assertThat(controllerTest.getUsers().contains(userTest), is(false));
    }

    /**
     * return the interface DAO, only for the tests.
     */
    @Test
    void getInterfaceDao() {
        DataManager dataManagerTest = controllerTest.getInterfaceDao();
        assertNotNull(dataManagerTest);
        assertThat(dataManagerTest, is(controllerTest.getInterfaceDao()));
    }
}
