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


class DataManagerTest {

    private DataManager dataManager = new DataManager();


    DataManagerTest() {

    }

    @Test
    void createNewUser() {
        String username = "test";
        String password = "password";

        User userReturn = dataManager.createNewUser(username, password);
        assertNotNull(userReturn);
        assertTrue(dataManager.getUsers().contains(userReturn));

        assertNull(dataManager.createNewUser(username, password));

        dataManager.cleanAllForUser(userReturn);
    }

    @Test
    void publish() {
        String username = "test";
        String password = "password";

        User userReturn = dataManager.createNewUser(username, password);

        dataManager.publish("contentTest", userReturn);
        assertTrue(dataManager.getUsers().contains(userReturn));


        dataManager.cleanAllForUser(userReturn);
    }

    @Test
    void getUserByIdAndPassword() {
        String username = "test";
        String password = "password";

        User userReturn = dataManager.createNewUser(username, password);

        dataManager.publish("contentTest", userReturn);
        assertTrue(dataManager.getUsers().contains(userReturn));
        assertThat(dataManager.getUserByIdAndPassword(username, password), is(userReturn));

        dataManager.cleanAllForUser(userReturn);

    }

    @Test
    void bookmark() {
    }

    @Test
    void sortMessage() {
        String username = "test";
        String password = "password";

        SortingStrategy sortingStrategy = new SortingScore();
        User userReturn = dataManager.createNewUser(username, password);
        Message message1 = new Message("lol", "Test", 99);
        Message message2 = new Message("content2", "Test", 100);
        Message message3 = new Message("buzz", "Test", 101);

        List<Message> messageList = new ArrayList<>();
        messageList.add(message1);
        messageList.add(message2);
        messageList.add(message3);

        MessageData messageData1 = new MessageData(99, "userTest");
        messageData1.setScore(18);
        MessageData messageData2 = new MessageData(100, "userTest", true);
        messageData2.setScore(3);
        MessageData messageData3 = new MessageData(101, "userTest");
        messageData3.setScore(5);

        List<MessageData> messageDataList1 = new ArrayList<MessageData>();
        messageDataList1.add(messageData1);
        messageDataList1.add(messageData2);
        messageDataList1.add(messageData3);

        List<MessageData> resultList =
                userReturn.sortMessages(messageDataList1, messageList, sortingStrategy);

        assertNotNull(resultList);
        assertFalse(resultList.isEmpty());
        assertThat(resultList.size(), is(3));
        assertThat(resultList.get(0).getScore(), is(18));
        assertThat(resultList.get(1).getScore(), is(5));
        assertThat(resultList.get(2).getScore(), is(3));

        dataManager.cleanAllForUser(userReturn);
    }

    @Test
    void getUsers() {
        String username = "test";
        String password = "password";

        User userReturn = dataManager.createNewUser(username, password);

        String username2 = "test2";
        String password2 = "password2";

        User userReturn2 = dataManager.createNewUser(username2, password2);

        List<User> resultUsers = dataManager.getUsers();

        assertNotNull(resultUsers);
        assertTrue(resultUsers.contains(userReturn));
        assertTrue(resultUsers.contains(userReturn2));
        dataManager.cleanAllForUser(userReturn);
        dataManager.cleanAllForUser(userReturn2);
    }

    @Test
    void getMessageById() {
        String username = "test";
        String password = "password";

        User userReturn = dataManager.createNewUser(username, password);

        dataManager.publish("contentTest", userReturn);
        Message returnMessage =
                dataManager.getMessageById(dataManager.getIdMessageByIdUser(userReturn));

        assertNotNull(returnMessage);
        assertThat(returnMessage.getContent(), is("contentTest"));
        dataManager.cleanAllForUser(userReturn);

    }


    @Test
    void getIdMessageByIdUser() {
        String username = "test";
        String password = "password";

        User userReturn = dataManager.createNewUser(username, password);
        dataManager.publish("contentTest", userReturn);
        int idReturn = dataManager.getIdMessageByIdUser(userReturn);

        assertNotNull(idReturn);
        assertThat(dataManager.getMessageById(dataManager.getIdMessageByIdUser(userReturn))
                .getContent(), is("contentTest"));

        dataManager.cleanAllForUser(userReturn);
    }

    @Test
    void deleteMessage() {
        String username = "test";
        String password = "password";

        User userReturn = dataManager.createNewUser(username, password);
        dataManager.publish("contentTest", userReturn);
        int idReturn = dataManager.getIdMessageByIdUser(userReturn);

        assertNotNull(dataManager.getMessageById(idReturn));
        dataManager.deleteMessage(idReturn);
        assertNull(dataManager.getMessageById(idReturn));

        dataManager.cleanAllForUser(userReturn);
    }

    @Test
    void computeScore() {
        String username = "test";
        String password = "password";

        ScoringWords scoringWords = new ScoringWords();


        User userReturn = dataManager.createNewUser(username, password);
        dataManager.publish("test", userReturn);
        int idReturn = dataManager.getIdMessageByIdUser(userReturn);
        assertThat(dataManager.getMessageById(idReturn).getContent(), is("test"));
        List<MessageData> resultMessageData = dataManager.computeScore(userReturn, scoringWords);

        assertNotNull(resultMessageData);
        dataManager.cleanAllForUser(userReturn);

    }

    @Test
    void cleanAllForUser() {
        String username = "test";
        String password = "password";

        User userReturn = dataManager.createNewUser(username, password);
        dataManager.publish("contentTest", userReturn);
        int idReturn = dataManager.getIdMessageByIdUser(userReturn);

        assertThat(dataManager.getMessageById(idReturn).getContent(), is("contentTest"));
        assertThat(dataManager.getUsers().contains(userReturn), is(true));

        dataManager.cleanAllForUser(userReturn);
        assertFalse(dataManager.getUsers().contains(userReturn));
        assertThat(dataManager.getIdMessageByIdUser(userReturn), is(-1));
    }

}
