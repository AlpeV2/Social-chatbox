package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

/**
 * The class of tests for SortingBookmark.
 */
class SortingBookmarkTest {

    private SortingBookmark sortingBookmarkTest = new SortingBookmark();

    /**
     * sort the message by the strategy of sorting bookmark.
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

        MessageData messageDataTest1 = new MessageData(99, "userTest", false);
        messageDataTest1.setScore(18);
        MessageData messageDataTest2 = new MessageData(100, "userTest", true);
        messageDataTest2.setScore(3);
        MessageData messageDataTest3 = new MessageData(101, "userTest", false);
        messageDataTest3.setScore(5);

        List<MessageData> messageDataListTest = new ArrayList<MessageData>();
        messageDataListTest.add(messageDataTest1);
        messageDataListTest.add(messageDataTest2);
        messageDataListTest.add(messageDataTest3);

        List<MessageData> resultList =
                sortingBookmarkTest.sortMessages(messageDataListTest, messageListTest);

        assertThat(resultList.get(0), is(messageDataTest2));
        assertThat(resultList.get(1), is(messageDataTest1));
        assertThat(resultList.get(2), is(messageDataTest3));

    }

    /**
     * return a string of the strategy.
     */
    @Test
    void testToString() {
        assertThat(sortingBookmarkTest.toString(), is("Bookmark sorting"));
    }
}

