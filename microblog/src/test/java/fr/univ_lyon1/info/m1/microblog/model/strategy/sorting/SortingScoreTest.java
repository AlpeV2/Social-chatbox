package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;

class SortingScoreTest {

    private SortingScore sortingScore = new SortingScore();

    @Test
    void sortMessages() {
        Message message1 = new Message("lol", "userTest", 99);
        Message message2 = new Message("content2", "userTest", 100);
        Message message3 = new Message("buzz", "userTest", 101);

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

        List<MessageData> resultList = sortingScore.sortMessages(messageDataList1, messageList);

        assertThat(resultList.size(), is(3));
        assertThat(resultList.get(0), is(messageData2));
        assertThat(resultList.get(1), is(messageData3));
        assertThat(resultList.get(2), is(messageData1));


    }

    @Test
    void testToString() {
        assertThat(sortingScore.toString(), is("Score sorting"));
    }
}
