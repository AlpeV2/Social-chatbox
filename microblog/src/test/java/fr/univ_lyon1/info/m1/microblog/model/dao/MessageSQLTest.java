package fr.univ_lyon1.info.m1.microblog.model.dao;

import fr.univ_lyon1.info.m1.microblog.model.Message;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.doNothing;

import java.util.ArrayList;

/**
 * The class of tests for MessageSQL.
 */
class MessageSQLTest {

    private MessageSQL mockDaoTest;

    /**
     * Set up the mockito for all tests.
     */
    @BeforeEach
    void setUp() {
        mockDaoTest = mock(MessageSQL.class);
    }

    /**
     * create a message on database.
     * verify if is correctly created.
     */
    @Test
    void createMessage() {
        String userTest = "userTest";
        String contentTest = "contentTest";
        int messageIdTest = 1;
        Message mockMessage = new Message(contentTest, userTest, messageIdTest);

        when(mockDaoTest.createMessage(contentTest, userTest)).thenReturn(mockMessage);

        Message resulTest = mockDaoTest.createMessage(contentTest, userTest);

        assertNotNull(resulTest);
        assertThat(resulTest.getContent(), is(contentTest));
        assertThat(resulTest.getIdMessage(), is(messageIdTest));
        assertThat(resulTest.getIdUser(), is(userTest));

        verify(mockDaoTest, times(1)).createMessage(contentTest, userTest);
    }

    /**
     * delete the message on the database.
     * verify if is correctly deleted.
     */
    @Test
    void deleteMessage() {
        int messageIdTest = 1;
        doNothing().when(mockDaoTest).deleteMessage(messageIdTest);
        mockDaoTest.deleteMessage(messageIdTest);

        verify(mockDaoTest, times(1)).deleteMessage(messageIdTest);
    }

    /**
     * get the next id for the id message, verify if is the correct one.
     */
    @Test
    void getNextId() {
        int messageIdTest = 1;

        when(mockDaoTest.getNextId()).thenReturn(messageIdTest);
        int nextId = mockDaoTest.getNextId();

        assertThat(nextId, is(messageIdTest));
    }

    /**
     * get all the messages on the database, verify if they.
     * are all present.
     */
    @Test
    void getAllMessages() {
        int idTest1 = 99;
        int idTest2 = 100;
        Message messageTest1 = new Message("content1", "user1", idTest1);
        Message messageTest2 = new Message("content2", "user2", idTest2);
        ArrayList<Message> messagesListTest = new ArrayList<>();
        messagesListTest.add(messageTest1);
        messagesListTest.add(messageTest2);

        when(mockDaoTest.getAllMessages()).thenReturn(messagesListTest);

        ArrayList<Message> messagesResult = mockDaoTest.getAllMessages();
        assertThat(messagesResult.size(), is(2));
        assertThat(messagesResult.get(0), is(messageTest1));
        assertThat(messagesResult.get(1), is(messageTest2));
    }

    /**
     * get all id messages, verify if they are all present.
     */
    @Test
    void getAllMessagesId() {
        int idTest1 = 99;
        int idTest2 = 100;
        Message message1 = new Message("content1", "user1", idTest1);
        Message message2 = new Message("content2", "user2", idTest2);
        ArrayList<Integer> messagesId = new ArrayList<>();
        messagesId.add(message1.getIdMessage());
        messagesId.add(message2.getIdMessage());

        when(mockDaoTest.getAllMessagesId()).thenReturn(messagesId);

        ArrayList<Integer> messagesIdResult = mockDaoTest.getAllMessagesId();

        assertThat(messagesIdResult.size(), is(2));
        assertThat(messagesIdResult.get(0), is(message1.getIdMessage()));
        assertThat(messagesIdResult.get(1), is(message2.getIdMessage()));

    }

    /**
     * get the message by his id, verify if is the good one.
     */
    @Test
    void getMessageById() {
        int idTest1 = 99;
        int idTest2 = 100;
        Message message1 = new Message("content1", "user1", idTest1);
        Message message2 = new Message("content2", "user2", idTest2);

        when(mockDaoTest.getMessageById(idTest1)).thenReturn(message1);
        when(mockDaoTest.getMessageById(idTest2)).thenReturn(message2);

        Message result1 = mockDaoTest.getMessageById(idTest1);
        Message result2 = mockDaoTest.getMessageById(idTest2);

        assertNotNull(result1);
        assertEquals("content1", result1.getContent());
        assertNotNull(result2);
        assertEquals("content2", result2.getContent());

        verify(mockDaoTest).getMessageById(idTest1);
        verify(mockDaoTest).getMessageById(idTest2);
    }

    /**
     * get the id message by the id of the user.
     * verify if is the good one.
     * only for tests.
     */
    @Test
    void getIdMessageIdByUser() {
        String userTest = "userTest";
        int idMessageTest = 42;

        when(mockDaoTest.getIdMessageIdByUser(userTest)).thenReturn(idMessageTest);
        int result = mockDaoTest.getIdMessageIdByUser(userTest);
        assertThat(result, is(idMessageTest));
        verify(mockDaoTest, times(1)).getIdMessageIdByUser(userTest);
    }
}
