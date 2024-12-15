package fr.univ_lyon1.info.m1.microblog.model.dao;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;


import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

/**
 * The class of tests for MessageDataSQL.
 */
class MessageDataSQLTest {

    private MessageDataSQL mockDaoTest;

    /**
     * Set up the mockito for all tests.
     */
    @BeforeEach
    void setUp() {
        mockDaoTest = mock(MessageDataSQL.class);
    }

    /**
     * create a messageData, and verify if is correctly created.
     */
    @Test
    void createMessageData() {
        String userTest = "userTest";
        int messageIdTest = 1;
        MessageData mockMessage = new MessageData(messageIdTest, userTest, false);

        doNothing().when(mockDaoTest).createMessageData(messageIdTest, userTest);
        when(mockDaoTest.getOneMessageData(messageIdTest, userTest)).thenReturn(
                Optional.of(mockMessage));
        mockDaoTest.createMessageData(messageIdTest, userTest);
        Optional<MessageData> resultTest = mockDaoTest.getOneMessageData(messageIdTest, userTest);

        assertTrue(resultTest.isPresent());
        assertThat(resultTest.get().getMessageId(), is(messageIdTest));
        assertThat(resultTest.get().getUserId(), is(userTest));
        assertFalse(resultTest.get().isBookmarked());

        verify(mockDaoTest).createMessageData(messageIdTest, userTest);
    }

    /**
     * delete the messageData, verify if is correctly deleted.
     */
    @Test
    void deleteMessageData() {
        int messageIdTest = 1;
        doNothing().when(mockDaoTest).deleteMessageData(messageIdTest);
        mockDaoTest.deleteMessageData(messageIdTest);

        verify(mockDaoTest).deleteMessageData(messageIdTest);
    }

    /**
     * create messageData for the new user.
     * verify if is correctly created for the new user.
     */
    @Test
    void createMessageDataForNewUser() {
        String userTest = "uesrTest2";
        ArrayList<Integer> messageIdTest = new ArrayList<>();
        messageIdTest.add(1);
        messageIdTest.add(2);

        doNothing().when(mockDaoTest).createMessageDataForNewUser(userTest, messageIdTest);

        mockDaoTest.createMessageDataForNewUser(userTest, messageIdTest);

        verify(mockDaoTest).createMessageDataForNewUser(userTest, messageIdTest);
    }

    /**
     * get the messageData for the user, verify if is the good one.
     *
     * @throws SQLException
     */
    @Test
    void getMessageDataForUser() throws SQLException {
        String userIdTest = "userTest";
        List<MessageData> mockMessages = List.of(new MessageData(1, userIdTest, false),
                new MessageData(2, userIdTest, true));

        when(mockDaoTest.getMessageDataForUser(userIdTest)).thenReturn(mockMessages);

        List<MessageData> result = mockDaoTest.getMessageDataForUser(userIdTest);

        assertNotNull(result);
        assertThat(result.size(), is(2));
        assertThat(result.get(0).getMessageId(), is(1));
        assertThat(result.get(1).isBookmarked(), is(true));

        verify(mockDaoTest).getMessageDataForUser(userIdTest);
    }

    /**
     * get one messageData for the user.
     * verify if is the good one.
     */
    @Test
    void getOneMessageData() {
        String userIdTest = "user1";
        int messageIdTest = 1;
        MessageData mockMessage = new MessageData(messageIdTest, userIdTest, false);

        when(mockDaoTest.getOneMessageData(messageIdTest, userIdTest)).thenReturn(
                Optional.of(mockMessage));

        Optional<MessageData> result = mockDaoTest.getOneMessageData(messageIdTest, userIdTest);

        assertTrue(result.isPresent());
        assertThat(result.get().getMessageId(), is(messageIdTest));
        assertThat(result.get().getUserId(), is(userIdTest));
        assertFalse(result.get().isBookmarked());

        verify(mockDaoTest).getOneMessageData(messageIdTest, userIdTest);
    }

    /**
     * set the bookmarked for dataManager, verify if is bookmarked.
     */
    @Test
    void setBookmarked() {
        MessageData message = new MessageData(1, "userTest", false);
        doNothing().when(mockDaoTest).setBookmarked(message, true);
        mockDaoTest.setBookmarked(message, true);
        verify(mockDaoTest).setBookmarked(message, true);
    }

    /**
     * delete MessageData for user (if the user published one message).
     * only for the tests.
     */
    @Test
    void deleteMessageDataForUser() {
        String userIdTest = "userTest";
        doNothing().when(mockDaoTest).deleteMessageDataUser(userIdTest);
        mockDaoTest.deleteMessageDataUser(userIdTest);
        verify(mockDaoTest, times(1)).deleteMessageDataUser(userIdTest);
    }

    /**
     * delete MessageData for user (if the user published more than one message).
     * only for the tests.
     */
    @Test
    void deleteMessageDataUsers() {
        String userIdTest = "userTest";
        MessageData mockMessage = new MessageData(1, "userTest", false);
        doNothing().when(mockDaoTest).deleteMessageDataUsers(1);
        mockDaoTest.deleteMessageDataUser(userIdTest);
        verify(mockDaoTest, times(1)).deleteMessageDataUser(userIdTest);
    }
}
