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


class MessageSQLTest {

    private MessageSQL mockDaoTest;

    @BeforeEach
    void setUp() {
        mockDaoTest = mock(MessageSQL.class);
    }

    @Test
    void createMessage() {
        String user = "userTest";
        String contentTest = "contentTest";
        int messageId = 1;

        Message mockMessage = new Message(contentTest, user, messageId);

        when(mockDaoTest.createMessage(contentTest, user)).thenReturn(mockMessage);

        Message resulTest = mockDaoTest.createMessage(contentTest, user);

        assertNotNull(resulTest);
        assertThat(resulTest.getContent(), is(contentTest));
        assertThat(resulTest.getIdMessage(), is(messageId));
        assertThat(resulTest.getIdUser(), is(user));

        verify(mockDaoTest, times(1)).createMessage(contentTest, user);

    }

    @Test
    void deleteMessage() {
        int messageId = 1;
        doNothing().when(mockDaoTest).deleteMessage(messageId);
        mockDaoTest.deleteMessage(messageId);

        verify(mockDaoTest, times(1)).deleteMessage(messageId);


    }

    @Test
    void getNextId() {
        int messageId = 1;

        when(mockDaoTest.getNextId()).thenReturn(messageId);
        int nextId = mockDaoTest.getNextId();

        assertThat(nextId, is(messageId));
    }

    @Test
    void getAllMessages() {
        int id1 = 99;
        int id2 = 100;
        Message message1 = new Message("content1", "user1", id1);
        Message message2 = new Message("content2", "user2", id2);
        ArrayList<Message> messagesList = new ArrayList<>();
        messagesList.add(message1);
        messagesList.add(message2);

        when(mockDaoTest.getAllMessages()).thenReturn(messagesList);

        ArrayList<Message> messagesResult = mockDaoTest.getAllMessages();
        assertThat(messagesResult.size(), is(2));
        assertThat(messagesResult.get(0), is(message1));
        assertThat(messagesResult.get(1), is(message2));

    }

    @Test
    void getAllMessagesId() {
        int id1 = 99;
        int id2 = 100;
        Message message1 = new Message("content1", "user1", id1);
        Message message2 = new Message("content2", "user2", id2);
        ArrayList<Integer> messagesId = new ArrayList<>();
        messagesId.add(message1.getIdMessage());
        messagesId.add(message2.getIdMessage());

        when(mockDaoTest.getAllMessagesId()).thenReturn(messagesId);

        ArrayList<Integer> messagesIdResult = mockDaoTest.getAllMessagesId();

        assertThat(messagesIdResult.size(), is(2));
        assertThat(messagesIdResult.get(0), is(message1.getIdMessage()));
        assertThat(messagesIdResult.get(1), is(message2.getIdMessage()));

    }

    @Test
    void getMessageById() {
        int id1 = 99;
        int id2 = 100;
        Message message1 = new Message("content1", "user1", id1);
        Message message2 = new Message("content2", "user2", id2);

        when(mockDaoTest.getMessageById(id1)).thenReturn(message1);
        when(mockDaoTest.getMessageById(id2)).thenReturn(message2);


        Message result1 = mockDaoTest.getMessageById(id1);
        Message result2 = mockDaoTest.getMessageById(id2);

        assertNotNull(result1);
        assertEquals("content1", result1.getContent());
        assertNotNull(result2);
        assertEquals("content2", result2.getContent());

        verify(mockDaoTest).getMessageById(id1);
        verify(mockDaoTest).getMessageById(id2);

    }

    @Test
    void getIdMessageIdByUser() {
        String userId = "user1";
        int idMessage = 42;

        when(mockDaoTest.getIdMessageIdByUser(userId)).thenReturn(idMessage);
        int result = mockDaoTest.getIdMessageIdByUser(userId);
        assertThat(result, is(idMessage));
        verify(mockDaoTest, times(1)).getIdMessageIdByUser(userId);
    }

}
