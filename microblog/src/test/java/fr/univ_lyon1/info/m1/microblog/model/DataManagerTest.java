package fr.univ_lyon1.info.m1.microblog.model;

import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringDate;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringWords;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingBookmark;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingScore;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.verify;


class DataManagerTest {

    private DataManager mockdataManager;

    @BeforeEach
    void setUp() {
        mockdataManager = mock(DataManager.class);
    }

    DataManagerTest() {

    }

    @Test
    void createNewUser() {
        String username = "test";
        String password = "password";

        User mockUser = new User(username);
        when(mockdataManager.createNewUser(username, password)).thenReturn(mockUser);
        User userReturn = mockdataManager.createNewUser(username, password);

        assertNotNull(userReturn);
        assertThat(userReturn.getId(), is(username));
        assertThat(userReturn, is(mockUser));
    }

    @Test
    void publish() {
        User mockUser = new User("test");
        doNothing().when(mockdataManager).publish("content", mockUser);
        mockdataManager.publish("content", mockUser);
        verify(mockdataManager).publish("content", mockUser);
    }

    @Test
    void getUserByIdAndPassword() {

        User mockUser = new User("test");
        when(mockdataManager.getUserByIdAndPassword("test", "password")).thenReturn(mockUser);
        User userReturn = mockdataManager.getUserByIdAndPassword("test", "password");
        assertNotNull(userReturn);
        assertThat(userReturn.getId(), is("test"));
        assertThat(userReturn, is(mockUser));
    }

    @Test
    void bookmark() {


    }

    @Test
    void sortMessage() {
        User mockUser = new User("testUser");
        SortingStrategy sortingStrategy = new SortingScore();

        MessageData data1 = new MessageData(1, "testUser", false);
        data1.setScore(0);
        MessageData data2 = new MessageData(2, "testUser", true);
        data2.setScore(18);
        List<MessageData> mockMessageData = new ArrayList<>();
        mockMessageData.add(data1);
        mockMessageData.add(data2);

        List<Message> mockMessages = new ArrayList<>();
        Message m1 = new Message("content1", "testUser", 1);
        Message m2 = new Message("content2", "testUser", 2);
        mockMessages.add(m1);
        mockMessages.add(m2);

        when(mockdataManager.sortMessage(mockUser, sortingStrategy, mockMessageData)).thenReturn(
                sortingStrategy.sortMessages(mockMessageData, mockMessages));
        List<MessageData> resultMessage =
                mockdataManager.sortMessage(mockUser, sortingStrategy, mockMessageData);

        assertNotNull(resultMessage);
        assertThat(resultMessage.size(), is(2));
        assertThat(resultMessage.get(0), is(data2));
        assertThat(resultMessage.get(1), is(data1));
        assertTrue(resultMessage.contains(data1));
        assertTrue(resultMessage.contains(data2));

        User mockUser2 = new User("testUser2");
        SortingStrategy sortingStrategy2 = new SortingBookmark();

        MessageData data11 = new MessageData(1, "testUser2", false);
        MessageData data22 = new MessageData(2, "testUser2", true);

        List<MessageData> mockMessageData2 = new ArrayList<>();
        mockMessageData2.add(data11);
        mockMessageData2.add(data22);

        List<Message> mockMessages2 = new ArrayList<>();
        Message m11 = new Message("content1", "testUser2", 1);
        Message m22 = new Message("content2", "testUser2", 2);
        mockMessages2.add(m11);
        mockMessages2.add(m22);

        when(mockdataManager.sortMessage(mockUser2, sortingStrategy2, mockMessageData)).thenReturn(
                sortingStrategy.sortMessages(mockMessageData2, mockMessages2));
        List<MessageData> resultMessage2 =
                mockdataManager.sortMessage(mockUser, sortingStrategy, mockMessageData);

        assertNotNull(resultMessage2);
        assertThat(resultMessage2.size(), is(2));
        assertThat(resultMessage2.get(0), is(data2));
        assertThat(resultMessage2.get(1), is(data1));
        assertTrue(resultMessage2.contains(data1));
        assertTrue(resultMessage2.contains(data2));

    }

    @Test
    void getUsers() {
        String username = "test";
        User mockUser = new User(username);

        String username2 = "test2";
        User mockUser2 = new User(username2);

        List<User> listUsers = new ArrayList<>();
        listUsers.add(mockUser);
        listUsers.add(mockUser2);

        when(mockdataManager.getUsers()).thenReturn(listUsers);

        assertNotNull(mockdataManager.getUsers());
        assertThat(mockdataManager.getUsers().size(), is(2));
        assertTrue(mockdataManager.getUsers().contains(mockUser));
        assertTrue(mockdataManager.getUsers().contains(mockUser2));
    }

    @Test
    void getMessageById() {
        Message mockMessage = new Message("content", "author", 1);

        when(mockdataManager.getMessageById(1)).thenReturn(mockMessage);
        Message messageReturn = mockdataManager.getMessageById(1);

        assertNotNull(messageReturn);
        assertThat(messageReturn.getContent(), is("content"));
        assertThat(messageReturn.getIdMessage(), is(1));
    }

    @Test
    void deleteMessage() {
        Message mockMessage = new Message("content", "author", 1);

        when(mockdataManager.getMessageById(1)).thenReturn(mockMessage);
        doNothing().when(mockdataManager).deleteMessage(1);
        mockdataManager.deleteMessage(1);
        verify(mockdataManager).deleteMessage(1);
    }

    @Test
    void computeScore() {
        User mockUser = new User("testUser");
        ScoringStrategy scoringStrategy = new ScoringWords();

        MessageData data1 = new MessageData(1, "testUser", false);
        data1.setScore(0);
        MessageData data2 = new MessageData(2, "testUser", true);
        data2.setScore(18);
        List<MessageData> mockMessageData = new ArrayList<>();
        mockMessageData.add(data1);
        mockMessageData.add(data2);

        List<Message> mockMessages = new ArrayList<>();
        Message m1 = new Message("lol", "testUser", 1);
        Message m2 = new Message("content2", "testUser", 2);
        mockMessages.add(m1);
        mockMessages.add(m2);

        doAnswer(invocation -> {
            User user = invocation.getArgument(0);
            ScoringStrategy strategy = invocation.getArgument(1);
            strategy.computeScores(mockMessageData, mockMessages);
            return mockMessageData;
        }).when(mockdataManager).computeScore(any(User.class), any(ScoringStrategy.class));

        List<MessageData> resultMessage = mockdataManager.computeScore(mockUser, scoringStrategy);

        assertNotNull(resultMessage);
        assertThat(resultMessage.size(), is(2));
        assertTrue(resultMessage.contains(data1));
        assertTrue(resultMessage.contains(data2));
        assertThat(resultMessage.get(0).getScore(), is(-1));
        assertThat(resultMessage.get(1).getScore(), is(1));


        User mockUser2 = new User("testUser2");
        ScoringStrategy scoringStrategy2 = new ScoringDate();

        MessageData data11 = new MessageData(1, "testUser", false);
        MessageData data22 = new MessageData(2, "testUser", true);
        List<MessageData> mockMessageData2 = new ArrayList<>();
        mockMessageData2.add(data11);
        mockMessageData2.add(data22);

        List<Message> mockMessages2 = new ArrayList<>();
        Date date1 = new Date(System.currentTimeMillis() - 1000 * 60 * 60);
        Date date2 = new Date(System.currentTimeMillis() - 1000 * 60 * 60 * 24 * 3);
        Message m11 = new Message("content1", "testUser", date1, 1);
        Message m22 = new Message("content2", "testUser", date2, 2);
        mockMessages2.add(m11);
        mockMessages2.add(m22);


        doAnswer(invocation -> {
            User user = invocation.getArgument(0);
            ScoringStrategy strategy = invocation.getArgument(1);
            strategy.computeScores(mockMessageData2, mockMessages2);
            return mockMessageData2;
        }).when(mockdataManager).computeScore(any(User.class), any(ScoringStrategy.class));

        List<MessageData> resultMessage2 =
                mockdataManager.computeScore(mockUser2, scoringStrategy2);

        assertNotNull(resultMessage2);
        assertThat(resultMessage2.size(), is(2));
        assertThat(resultMessage2.get(0).getScore(), is(2));
        assertThat(resultMessage2.get(1).getScore(), is(1));

    }
}
