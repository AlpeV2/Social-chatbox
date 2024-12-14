package fr.univ_lyon1.info.m1.microblog.model;


import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringWords;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingScore;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * The class of test for DataManager.
 */
class DataManagerTest {

    private DataManager dataManagerTest = new DataManager();
    private String usernameTest = "test";
    private String passwordTest = "password";

    DataManagerTest() {
    }

    /**
     * create a new user, and verify if the user is created on the dataManager.
     */
    @Test
    void createNewUser() {
        User userReturn = dataManagerTest.createNewUser(usernameTest, passwordTest);
        assertNotNull(userReturn);
        assertTrue(dataManagerTest.getUsers().contains(userReturn));

        assertNull(dataManagerTest.createNewUser(usernameTest, passwordTest));

        dataManagerTest.cleanAllForUser(userReturn);
    }

    /**
     * publish a new message for one user, verify if is the right user who.
     * published it on the dataManger.
     */
    @Test
    void publish() {
        User userReturn = dataManagerTest.createNewUser(usernameTest, passwordTest);

        dataManagerTest.publish("contentTest", userReturn);
        assertTrue(dataManagerTest.getUsers().contains(userReturn));

        dataManagerTest.cleanAllForUser(userReturn);
    }

    /**
     * get the user by his id and password, verify if is the right user.
     */
    @Test
    void getUserByIdAndPassword() {
        User userReturn = dataManagerTest.createNewUser(usernameTest, passwordTest);

        dataManagerTest.publish("contentTest", userReturn);
        assertTrue(dataManagerTest.getUsers().contains(userReturn));
        assertThat(dataManagerTest.getUserByIdAndPassword(usernameTest, passwordTest),
                is(userReturn));

        dataManagerTest.cleanAllForUser(userReturn);
    }

    @Test
    void bookmark() {
    }

    /**
     * sort the messages by the sorting strategy choose, verify the order of sorting.
     */
    @Test
    void sortMessage() {
        SortingStrategy sortingStrategyTest = new SortingScore();
        User userReturn = dataManagerTest.createNewUser(usernameTest, passwordTest);
        Message messageTest1 = new Message("lol", "Test", 99);
        Message messageTest2 = new Message("content2", "Test", 100);
        Message messageTest3 = new Message("buzz", "Test", 101);

        List<Message> messageList = new ArrayList<>();
        messageList.add(messageTest1);
        messageList.add(messageTest2);
        messageList.add(messageTest3);

        MessageData messageDataTest = new MessageData(99, "userTest");
        messageDataTest.setScore(18);
        MessageData messageData2Test = new MessageData(100, "userTest", true);
        messageData2Test.setScore(3);
        MessageData messageData3Test = new MessageData(101, "userTest");
        messageData3Test.setScore(5);

        List<MessageData> messageDataListTest = new ArrayList<MessageData>();
        messageDataListTest.add(messageDataTest);
        messageDataListTest.add(messageData2Test);
        messageDataListTest.add(messageData3Test);

        List<MessageData> resultList =
                userReturn.sortMessages(messageDataListTest, messageList, sortingStrategyTest);

        assertNotNull(resultList);
        assertFalse(resultList.isEmpty());
        assertThat(resultList.size(), is(3));
        assertThat(resultList.get(0).getScore(), is(18));
        assertThat(resultList.get(1).getScore(), is(5));
        assertThat(resultList.get(2).getScore(), is(3));

        dataManagerTest.cleanAllForUser(userReturn);
    }

    /**
     * get the users on the dataManager, verify if they are on the dataManager.
     */
    @Test
    void getUsers() {
        User userReturn = dataManagerTest.createNewUser(usernameTest, passwordTest);

        String usernameTest2 = "test2";
        String passwordTest2 = "password2";
        User userReturn2 = dataManagerTest.createNewUser(usernameTest2, passwordTest2);
        List<User> resultUsers = dataManagerTest.getUsers();

        assertNotNull(resultUsers);
        assertTrue(resultUsers.contains(userReturn));
        assertTrue(resultUsers.contains(userReturn2));
        dataManagerTest.cleanAllForUser(userReturn);
        dataManagerTest.cleanAllForUser(userReturn2);
    }


    /**
     * get the message by the id of the message, verify if is the right message associate.
     */
    @Test
    void getMessageById() {
        User userReturn = dataManagerTest.createNewUser(usernameTest, passwordTest);

        dataManagerTest.publish("contentTest", userReturn);
        Message returnMessage =
                dataManagerTest.getMessageById(dataManagerTest.getIdMessageByIdUser(userReturn));

        assertNotNull(returnMessage);
        assertThat(returnMessage.getContent(), is("contentTest"));
        dataManagerTest.cleanAllForUser(userReturn);
    }

    /**
     * get the id message by the id of the user, verify if is the right id message.
     * only using for test.
     */
    @Test
    void getIdMessageByIdUser() {
        User userReturn = dataManagerTest.createNewUser(usernameTest, passwordTest);
        dataManagerTest.publish("contentTest", userReturn);
        int idReturn = dataManagerTest.getIdMessageByIdUser(userReturn);

        assertNotNull(idReturn);
        assertThat(dataManagerTest.getMessageById(dataManagerTest.getIdMessageByIdUser(userReturn))
                .getContent(), is("contentTest"));

        dataManagerTest.cleanAllForUser(userReturn);
    }


    /**
     * delete the message on the dataManager, verify after delete the message is not.
     * present on the dataManager.
     */
    @Test
    void deleteMessage() {
        User userReturn = dataManagerTest.createNewUser(usernameTest, passwordTest);
        dataManagerTest.publish("contentTest", userReturn);
        int idReturn = dataManagerTest.getIdMessageByIdUser(userReturn);

        assertNotNull(dataManagerTest.getMessageById(idReturn));
        dataManagerTest.deleteMessage(idReturn);
        assertNull(dataManagerTest.getMessageById(idReturn));

        dataManagerTest.cleanAllForUser(userReturn);
    }

    /**
     * compute score of the DataManager, verify if the scoring strategy is applicated.
     */
    @Test
    void computeScore() {
        ScoringWords scoringWordsTest = new ScoringWords();

        User userReturn = dataManagerTest.createNewUser(usernameTest, passwordTest);
        dataManagerTest.publish("test", userReturn);
        int idReturn = dataManagerTest.getIdMessageByIdUser(userReturn);
        assertThat(dataManagerTest.getMessageById(idReturn).getContent(), is("test"));
        List<MessageData> resultMessageData =
                dataManagerTest.computeScore(userReturn, scoringWordsTest);

        assertNotNull(resultMessageData);
        dataManagerTest.cleanAllForUser(userReturn);

    }

    /**
     * delete one user from the dataManager, verify if th function deleted the right data.
     * pnly using for tests.
     */
    @Test
    void cleanAllForUser() {
        User userReturn = dataManagerTest.createNewUser(usernameTest, passwordTest);
        dataManagerTest.publish("contentTest", userReturn);
        int idReturn = dataManagerTest.getIdMessageByIdUser(userReturn);

        assertThat(dataManagerTest.getMessageById(idReturn).getContent(), is("contentTest"));
        assertThat(dataManagerTest.getUsers().contains(userReturn), is(true));

        dataManagerTest.cleanAllForUser(userReturn);
        assertFalse(dataManagerTest.getUsers().contains(userReturn));
        assertThat(dataManagerTest.getIdMessageByIdUser(userReturn), is(-1));
    }

}
