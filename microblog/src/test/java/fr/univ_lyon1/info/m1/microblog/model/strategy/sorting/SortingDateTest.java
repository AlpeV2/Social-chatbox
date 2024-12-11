package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;


class SortingDateTest {

    private SortingDate sortingDate = new SortingDate();

    @Test
    void sortMessages() {
        Date date1 = new Date(System.currentTimeMillis() - 1000 * 60 * 60);
        Date date2 = new Date(System.currentTimeMillis() - 1000 * 60 * 60 * 24 * 3);
        Message message1 = new Message("content1", "userTest", date1, 99);
        Message message2 = new Message("content2", "userTest", date1, 100);
        Message message3 = new Message("content3", "userTest", date2, 101);

        List<Message> messageList = new ArrayList<>();
        messageList.add(message1);
        messageList.add(message2);
        messageList.add(message3);

        MessageData messageData1 = new MessageData(99, "userTest");
        MessageData messageData2 = new MessageData(100, "userTest");
        MessageData messageData3 = new MessageData(101, "userTest");

        List<MessageData> messageDataList1 = new ArrayList<MessageData>();
        messageDataList1.add(messageData1);
        messageDataList1.add(messageData2);
        messageDataList1.add(messageData3);

        List<MessageData> resultList = sortingDate.sortMessages(messageDataList1, messageList);

        assertThat(resultList.size(), is(3));
        assertThat(resultList.get(0), is(messageData1));
        assertThat(resultList.get(1), is(messageData2));
        assertThat(resultList.get(2), is(messageData3));

    }

    @Test
    void testToString() {
        assertThat(sortingDate.toString(), is("Date sorting"));
    }
}
