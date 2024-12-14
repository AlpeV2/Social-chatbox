package fr.univ_lyon1.info.m1.microblog.model;

import org.junit.jupiter.api.Test;

import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * The class of tests for Message.
 */
class MessageTest {

    private Date dateTest = new Date(1672531199000L);
    private Message messageTest = new Message("test", "userTest", 1);
    private Message messageTest2 = new Message("test2", "userTest2", dateTest, 2);


    /**
     * get the content of the message, and verify if is the right content.
     */
    @Test
    void getContent() {
        assertEquals("test", messageTest.getContent());
        assertFalse(messageTest2.getContent().equals(messageTest.getContent()));
    }

    /**
     * get the date for one message, and verify if is the right date associate.
     */
    @Test
    void getDate() {
        assertEquals(dateTest, messageTest2.getDate());
    }

    /**
     * get the id of the message and verify if is the right id.
     */
    @Test
    void getIdMessage() {
        assertEquals(1, messageTest.getIdMessage());
        assertEquals(2, messageTest2.getIdMessage());
    }

    /**
     * get the user of the message and verify if is the right user.
     */
    @Test
    void getIdUser() {
        assertEquals("userTest", messageTest.getIdUser());
        assertEquals("userTest2", messageTest2.getIdUser());
        assertFalse(messageTest.getIdUser().equals(messageTest2.getIdUser()));
    }

    /**
     * set the user of the message and verify if is the right user.
     */
    @Test
    void setIdUser() {
        messageTest.setIdUser("userTest2");
        assertEquals("userTest2", messageTest.getIdUser());
    }
}
