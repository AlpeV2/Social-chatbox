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


class SortingSearchBarTest {

    private SortingSearchBar sortingSearchBar = new SortingSearchBar();

    @Test
    void sortMessages() {
        Message message1 = new Message("lol what a content", "userTest", 99);
        Message message2 = new Message("i dont care  abt u", "userTest", 100);
        Message message3 = new Message("content if a missing point", "userTest", 101);

        List<Message> messageList = new ArrayList<>();
        messageList.add(message1);
        messageList.add(message2);
        messageList.add(message3);

        MessageData messageData1 = new MessageData(99, "userTest");
        messageData1.setScore(1);
        MessageData messageData2 = new MessageData(100, "userTest");
        messageData2.setScore(18);
        MessageData messageData3 = new MessageData(101, "userTest");
        messageData3.setScore(5);

        List<MessageData> messageDataList1 = new ArrayList<MessageData>();
        messageDataList1.add(messageData1);
        messageDataList1.add(messageData2);
        messageDataList1.add(messageData3);

        sortingSearchBar.setResearch("content");
        List<MessageData> resultList = sortingSearchBar.sortMessages(messageDataList1, messageList);

        assertThat(resultList.size(), is(2));
        assertTrue(resultList.contains(messageData1));
        assertTrue(resultList.contains(messageData3));
        assertFalse(resultList.contains(messageData2));

    }

    @Test
    void setResearch() {
        sortingSearchBar.setResearch("test");

        assertThat(sortingSearchBar.getResearch().get(0), is("test"));
        assertThat(sortingSearchBar.getResearch().size(), is(1));
    }

    @Test
    void testWords() {
        sortingSearchBar.setResearch("test");

        assertTrue(sortingSearchBar.testWords("test"));
        assertFalse(sortingSearchBar.testWords("content"));
    }

    @Test
    void getResearch() {
        sortingSearchBar.setResearch("test");

        assertThat(sortingSearchBar.getResearch().get(0), is("test"));
        assertThat(sortingSearchBar.getResearch().size(), is(1));
    }
}
