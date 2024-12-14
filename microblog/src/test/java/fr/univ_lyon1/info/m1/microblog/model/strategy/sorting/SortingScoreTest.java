package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;

/**
 * The class of tests for SortingScore.
 */
class SortingScoreTest {

    private SortingScore sortingScoreTest = new SortingScore();

    /**
     * sort the message by the strategy of score word.
     * verify if the strategy is correctly applicated.
     */
    @Test
    void sortMessages() {
        Message messageTest1 = new Message("lol", "userTest", 99);
        Message messageTest2 = new Message("content2", "userTest", 100);
        Message messageTest3 = new Message("buzz", "userTest", 101);

        List<Message> messageListTest = new ArrayList<>();
        messageListTest.add(messageTest1);
        messageListTest.add(messageTest2);
        messageListTest.add(messageTest3);

        MessageData messageDataTest1 = new MessageData(99, "userTest");
        messageDataTest1.setScore(1);
        MessageData messageDataTest2 = new MessageData(100, "userTest");
        messageDataTest2.setScore(18);
        MessageData messageDataTest3 = new MessageData(101, "userTest");
        messageDataTest3.setScore(5);

        List<MessageData> messageDataListTest = new ArrayList<MessageData>();
        messageDataListTest.add(messageDataTest1);
        messageDataListTest.add(messageDataTest2);
        messageDataListTest.add(messageDataTest3);

        List<MessageData> resultList =
                sortingScoreTest.sortMessages(messageDataListTest, messageListTest);

        assertThat(resultList.size(), is(3));
        assertThat(resultList.get(0), is(messageDataTest2));
        assertThat(resultList.get(1), is(messageDataTest3));
        assertThat(resultList.get(2), is(messageDataTest1));
    }

    /**
     * return a string of the strategy.
     */
    @Test
    void testToString() {
        assertThat(sortingScoreTest.toString(), is("Relevance sorting"));
    }
}
