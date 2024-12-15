package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * The class of tests for SortingSearchBar.
 */
class SortingSearchBarTest {

    private SortingSearchBar sortingSearchBarTest = new SortingSearchBar();

    /**
     * sort the message by the strategy of searching word.
     * verify if the strategy is correctly applicated.
     */
    @Test
    void sortMessages() {
        Message messageTest1 = new Message("lol what a content", "userTest", 99);
        Message messageTest2 = new Message("i dont care  abt u", "userTest", 100);
        Message messageTest3 = new Message("content if a missing point", "userTest", 101);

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

        sortingSearchBarTest.setResearch("content");
        List<MessageData> resultList =
                sortingSearchBarTest.sortMessages(messageDataListTest, messageListTest);

        assertThat(resultList.size(), is(2));
        assertTrue(resultList.contains(messageDataTest1));
        assertTrue(resultList.contains(messageDataTest3));
        assertFalse(resultList.contains(messageDataTest2));

    }

    /**
     * set the word to search on the bar research, verify if is the right word.
     */
    @Test
    void setResearch() {
        sortingSearchBarTest.setResearch("test");

        assertThat(sortingSearchBarTest.getResearch().get(0), is("test"));
        assertThat(sortingSearchBarTest.getResearch().size(), is(1));
    }

    /**
     * verify if the word wanted is present.
     */
    @Test
    void testWords() {
        sortingSearchBarTest.setResearch("test");

        assertTrue(sortingSearchBarTest.testWords("test"));
        assertFalse(sortingSearchBarTest.testWords("content"));
    }


    /**
     * return the word wanted on the research list, verify if is the good word.
     */
    @Test
    void getResearch() {
        sortingSearchBarTest.setResearch("test");

        assertThat(sortingSearchBarTest.getResearch().get(0), is("test"));
        assertThat(sortingSearchBarTest.getResearch().size(), is(1));
    }
}
