package fr.univ_lyon1.info.m1.microblog.model;

import org.junit.jupiter.api.Test;
import java.util.Date;
import static org.junit.jupiter.api.Assertions.assertEquals;

class MessageTest {

    private Date dateTest = new Date(1672531199000L);
    private Message messageTest = new Message("test", "authorTest", 1);
    private Message messageTest2 = new Message("test2", "authorTest2", dateTest, 2);

    @Test
    void getContent() {
        assertEquals("test", messageTest.getContent());
    }

    @Test
    void getDate() {
        assertEquals(dateTest, messageTest2.getDate());
    }

    @Test
    void getIdMessage() {
        assertEquals(1, messageTest.getIdMessage());
    }

    @Test
    void getIdUser() {
        assertEquals("authorTest", messageTest.getIdUser());
    }

    @Test
    void setIdUser() {
        messageTest.setIdUser("authorTest2");
        assertEquals("authorTest2", messageTest.getIdUser());
    }
}
