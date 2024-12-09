package fr.univ_lyon1.info.m1.microblog.model;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;


class MessageDataTest {

    private MessageData messageDataTest = new MessageData(1, "authorTest", false);
    private MessageData messageDataTest2 = new MessageData(2, "authorTest2");

    @Test
    void getWords() {
        assertThat(messageDataTest.getWords().isEmpty(), is(true));
    }

    @Test
    void setWords() {
        Set<String> words2 = new HashSet<>();
        words2.add("testSet");
        messageDataTest.setWords(words2);
        assertThat(messageDataTest.getWords().isEmpty(), is(false));
        assertThat(words2.size(), is(1));
        assertThat(messageDataTest.getWords(), is(words2));
    }

    @Test
    void getScore() {
        assertEquals(-1, messageDataTest.getScore());
    }

    @Test
    void setScore() {
        messageDataTest.setScore(1);
        assertEquals(1, messageDataTest.getScore());
    }

    @Test
    void isBookmarked() {
        assertFalse(messageDataTest.isBookmarked());
    }

    @Test
    void setBookmarked() {
        messageDataTest.setBookmarked(true);
        assertTrue(messageDataTest.isBookmarked());
    }

    @Test
    void compare() {
        Set<String> words2 = new HashSet<>();
        words2.add("testSet");
        messageDataTest.setWords(words2);

        Set<String> words3 = new HashSet<>();
        words3.add("testSet3");
        messageDataTest2.setWords(words3);
        messageDataTest2.setBookmarked(true);

        assertEquals(-1, messageDataTest.compare(messageDataTest2));
        assertEquals(0, messageDataTest.compare(messageDataTest));
        assertEquals(1, messageDataTest2.compare(messageDataTest));

        messageDataTest.setScore(1);
        messageDataTest2.setScore(3);
        messageDataTest.setBookmarked(true);
        assertEquals(-1, messageDataTest.compare(messageDataTest2));

        messageDataTest.setScore(3);
        messageDataTest2.setScore(1);
        assertEquals(1, messageDataTest.compare(messageDataTest2));

    }

    @Test
    void getUserId() {
        assertEquals("authorTest", messageDataTest.getUserId());
        assertEquals("authorTest2", messageDataTest2.getUserId());
    }

    @Test
    void setUserId() {
        messageDataTest.setUserId("authorTest3");
        assertEquals("authorTest3", messageDataTest.getUserId());
    }

    @Test
    void getMessageId() {
        assertEquals(1, messageDataTest.getMessageId());
        assertEquals(2, messageDataTest2.getMessageId());
    }
}
