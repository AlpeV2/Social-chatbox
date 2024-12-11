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

class MessageDataSQLTest {

    private MessageDataSQL mockDaoTest;

    @BeforeEach
    void setUp() {
        mockDaoTest = mock(MessageDataSQL.class);
    }


    @Test
    void createMessageData() {
        String userTest = "userTest";
        int messageId = 1;
        MessageData mockMessage = new MessageData(messageId, userTest, false);

        doNothing().when(mockDaoTest).createMessageData(messageId, userTest);
        when(mockDaoTest.getOneMessageData(messageId, userTest)).thenReturn(
                Optional.of(mockMessage));
        mockDaoTest.createMessageData(messageId, userTest);
        Optional<MessageData> resultTest = mockDaoTest.getOneMessageData(messageId, userTest);

        assertTrue(resultTest.isPresent());
        assertThat(resultTest.get().getMessageId(), is(messageId));
        assertThat(resultTest.get().getUserId(), is(userTest));
        assertFalse(resultTest.get().isBookmarked());

        verify(mockDaoTest).createMessageData(messageId, userTest);
    }

    @Test
    void deleteMessageData() {
        int messageId = 1;
        doNothing().when(mockDaoTest).deleteMessageData(messageId);
        mockDaoTest.deleteMessageData(messageId);

        verify(mockDaoTest).deleteMessageData(messageId);

    }

    @Test
    void createMessageDataForNewUser() {
        String userTest = "uesrTest2";
        ArrayList<Integer> messageIds = new ArrayList<>();
        messageIds.add(1);
        messageIds.add(2);

        doNothing().when(mockDaoTest).createMessageDataForNewUser(userTest, messageIds);

        mockDaoTest.createMessageDataForNewUser(userTest, messageIds);

        verify(mockDaoTest).createMessageDataForNewUser(userTest, messageIds);
    }

    @Test
    void getMessageDataForUser() throws SQLException {
        String userId = "user1";
        List<MessageData> mockMessages =
                List.of(new MessageData(1, userId, false), new MessageData(2, userId, true));

        when(mockDaoTest.getMessageDataForUser(userId)).thenReturn(mockMessages);

        List<MessageData> result = mockDaoTest.getMessageDataForUser(userId);

        assertNotNull(result);
        assertThat(result.size(), is(2));
        assertThat(result.get(0).getMessageId(), is(1));
        assertThat(result.get(1).isBookmarked(), is(true));

        verify(mockDaoTest).getMessageDataForUser(userId);
    }

    @Test
    void getOneMessageData() {
        String userId = "user1";
        int messageId = 1;
        MessageData mockMessage = new MessageData(messageId, userId, false);

        when(mockDaoTest.getOneMessageData(messageId, userId)).thenReturn(Optional.of(mockMessage));

        Optional<MessageData> result = mockDaoTest.getOneMessageData(messageId, userId);

        assertTrue(result.isPresent());
        assertThat(result.get().getMessageId(), is(messageId));
        assertThat(result.get().getUserId(), is(userId));
        assertFalse(result.get().isBookmarked());

        verify(mockDaoTest).getOneMessageData(messageId, userId);
    }

    @Test
    void setBookmarked() {
        MessageData message = new MessageData(1, "user1", false);
        doNothing().when(mockDaoTest).setBookmarked(message, true);
        mockDaoTest.setBookmarked(message, true);
        verify(mockDaoTest).setBookmarked(message, true);
    }

    @Test
    void deleteMessageDataForUser() {
        String userId = "user1";
        doNothing().when(mockDaoTest).deleteMessageDataUser(userId);
        mockDaoTest.deleteMessageDataUser(userId);
        verify(mockDaoTest, times(1)).deleteMessageDataUser(userId);
    }

    @Test
    void deleteMessageDataUsers() {
        String userId = "user1";
        MessageData mockMessage = new MessageData(1, "user1", false);
        doNothing().when(mockDaoTest).deleteMessageDataUsers(1);
        mockDaoTest.deleteMessageDataUser(userId);
        verify(mockDaoTest, times(1)).deleteMessageDataUser(userId);
    }
}
