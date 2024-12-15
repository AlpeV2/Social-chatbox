package fr.univ_lyon1.info.m1.microblog.model;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Set;

/**
 * The class of tests for MessageData.
 */
class MessageDataTest {

    private MessageData messageDataTest = new MessageData(1, "userTest", false);
    private MessageData messageDataTest2 = new MessageData(2, "userTest2", true);

    /**
     * get the words of the messageData and verify if is empty.
     */
    @Test
    void getWords() {
        assertThat(messageDataTest.getWords().isEmpty(), is(true));
    }

    /**
     * set the words on the messageData, and verify if it's the right words.
     */
    @Test
    void setWords() {
        Set<String> wordsTest = new HashSet<>();
        wordsTest.add("testSet");
        messageDataTest.setWords(wordsTest);
        assertThat(messageDataTest.getWords().isEmpty(), is(false));
        assertThat(wordsTest.size(), is(1));
        assertThat(messageDataTest.getWords(), is(wordsTest));
    }

    /**
     * get the score of the messageData verify if it's the right score.
     */
    @Test
    void getScore() {
        assertEquals(-1, messageDataTest.getScore());
    }

    /**
     * set the score of the messageData verify if the score it's good ones.
     */
    @Test
    void setScore() {
        messageDataTest.setScore(1);
        assertEquals(1, messageDataTest.getScore());
    }

    /**
     * verify if the messageData is bookmarked.
     */
    @Test
    void isBookmarked() {
        assertFalse(messageDataTest.isBookmarked());
        assertTrue(messageDataTest2.isBookmarked());
    }

    /**
     * set the bookmarked on the messageData, and verify if is applicated.
     */
    @Test
    void setBookmarked() {
        messageDataTest.setBookmarked(true);
        assertTrue(messageDataTest.isBookmarked());
    }

    /**
     * get the user id on the messageData, verify if it's the right user.
     */
    @Test
    void getUserId() {
        assertEquals("userTest", messageDataTest.getUserId());
        assertEquals("userTest2", messageDataTest2.getUserId());
    }

    /**
     * set the user id on the messageData, verify if it's the right user.
     */
    @Test
    void setUserId() {
        messageDataTest.setUserId("userTest3");
        assertEquals("userTest3", messageDataTest.getUserId());
    }

    /**
     * get the id of messageData, verify if it's the right id.
     */
    @Test
    void getMessageId() {
        assertEquals(1, messageDataTest.getMessageId());
        assertEquals(2, messageDataTest2.getMessageId());
    }
}
