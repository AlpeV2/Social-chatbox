package fr.univ_lyon1.info.m1.microblog.model.strategy.scoring;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The class of tests for ScoringWords.
 */
class ScoringWordsTest {

    private ScoringWords scoringWordsTest = new ScoringWords();

    /**
     * verify is the word is a bad content.
     */
    @Test
    void badContent() {
        assertTrue(scoringWordsTest.badContent("lol"));
        assertTrue(scoringWordsTest.badContent("buzz"));
        assertFalse(scoringWordsTest.badContent("alpe"));
    }

    /**
     * compute the score of the message by the strategy of the scoring words.
     * verify if is the good score.
     */
    @Test
    void computeScores() {
        Message messageTest1 = new Message("lol", "userTest", 99);
        Message messageTest2 = new Message("content2", "userTest", 100);
        Message messageTest3 = new Message("buzz", "userTest", 101);

        List<Message> messageListTest = new ArrayList<>();
        messageListTest.add(messageTest1);
        messageListTest.add(messageTest2);
        messageListTest.add(messageTest3);

        MessageData messageDataTest1 = new MessageData(99, "userTest");
        messageDataTest1.setScore(18);
        MessageData messageDataTest2 = new MessageData(100, "userTest", true);
        messageDataTest2.setScore(3);
        MessageData messageDataTest3 = new MessageData(101, "userTest");
        messageDataTest3.setScore(5);

        List<MessageData> messageDataListTest = new ArrayList<MessageData>();
        messageDataListTest.add(messageDataTest1);
        messageDataListTest.add(messageDataTest2);
        messageDataListTest.add(messageDataTest3);

        assertThat(messageDataListTest.get(0).getScore(), is(18));
        assertThat(messageDataListTest.get(1).getScore(), is(3));
        assertThat(messageDataListTest.get(2).getScore(), is(5));

        scoringWordsTest.computeScores(messageDataListTest, messageListTest);

        assertThat(messageDataListTest.get(0).getScore(), is(-1));
        assertThat(messageDataListTest.get(1).getScore(), is(2));
        assertThat(messageDataListTest.get(2).getScore(), is(-1));

    }

    /**
     * compute the score of the message by the strategy of the scoring words.
     * verify if is condition of the bad words is applicated.
     */
    @Test
    void editWithWords() {
        Message messageTest1 = new Message("lol", "userTest", 99);
        Message messageTest2 = new Message("content2", "userTest", 100);
        Message messageTest3 = new Message("buzz", "userTest", 101);

        List<Message> messageListTest = new ArrayList<>();
        messageListTest.add(messageTest1);
        messageListTest.add(messageTest2);
        messageListTest.add(messageTest3);

        MessageData messageDataTest1 = new MessageData(99, "userTest");
        messageDataTest1.setScore(18);
        MessageData messageDataTest2 = new MessageData(100, "userTest");
        messageDataTest2.setScore(3);
        MessageData messageDataTest3 = new MessageData(101, "userTest");
        messageDataTest3.setScore(5);

        List<MessageData> messageDataListTest = new ArrayList<MessageData>();
        messageDataListTest.add(messageDataTest1);
        messageDataListTest.add(messageDataTest2);
        messageDataListTest.add(messageDataTest3);

        assertThat(messageDataListTest.get(0).getScore(), is(18));
        assertThat(messageDataListTest.get(1).getScore(), is(3));
        assertThat(messageDataListTest.get(2).getScore(), is(5));

        scoringWordsTest.editWithWords(messageDataListTest, messageListTest);

        assertThat(messageDataListTest.get(0).getScore(), is(-1));
        assertThat(messageDataListTest.get(1).getScore(), is(3));
        assertThat(messageDataListTest.get(2).getScore(), is(-1));

    }

    /**
     * return a string of the scoring.
     */
    @Test
    void testToString() {
        assertThat(scoringWordsTest.toString(), is("Words Scoring"));
    }
}
