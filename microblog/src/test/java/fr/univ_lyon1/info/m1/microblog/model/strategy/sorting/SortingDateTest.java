package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * The class of tests for SortingDate.
 */
class SortingDateTest {

    private SortingDate sortingDateTest = new SortingDate();

    /**
     * sort the message by the strategy of sorting date.
     * verify if the strategy is correctly applicated.
     */
    @Test
    void sortMessages() {
        Date dateTest1 = new Date(System.currentTimeMillis() - 1000 * 60 * 60);
        Date dateTest2 = new Date(System.currentTimeMillis() - 1000 * 60 * 60 * 24 * 3);
        Message messageTest1 = new Message("content1", "userTest", dateTest1, 99);
        Message messageTest2 = new Message("content2", "userTest", dateTest1, 100);
        Message messageTest3 = new Message("content3", "userTest", dateTest2, 101);

        List<Message> messageListTest = new ArrayList<>();
        messageListTest.add(messageTest1);
        messageListTest.add(messageTest2);
        messageListTest.add(messageTest3);

        MessageData messageDataTest1 = new MessageData(99, "userTest");
        MessageData messageDataTest2 = new MessageData(100, "userTest");
        MessageData messageDataTest3 = new MessageData(101, "userTest");

        List<MessageData> messageDataListTest = new ArrayList<MessageData>();
        messageDataListTest.add(messageDataTest1);
        messageDataListTest.add(messageDataTest2);
        messageDataListTest.add(messageDataTest3);

        List<MessageData> resultList =
                sortingDateTest.sortMessages(messageDataListTest, messageListTest);

        assertThat(resultList.size(), is(3));
        assertThat(resultList.get(0), is(messageDataTest1));
        assertThat(resultList.get(1), is(messageDataTest2));
        assertThat(resultList.get(2), is(messageDataTest3));

    }

    /**
     * return a string of the strategy.
     */
    @Test
    void testToString() {
        assertThat(sortingDateTest.toString(), is("Date sorting"));
    }
}
