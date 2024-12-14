package fr.univ_lyon1.info.m1.microblog.model.strategy.scoring;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.CoreMatchers.is;

/**
 * The class of tests for ScoringDate.
 */
class ScoringDateTest {

    private ScoringDate scoringDate = new ScoringDate();

    /**
     * compute the score of the message by the strategy of the scoring date.
     * verify if is the good score.
     */
    @Test
    void computeScores() {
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

        assertThat(messageDataList1.get(0).getScore(), is(-1));
        assertThat(messageDataList1.get(1).getScore(), is(-1));
        assertThat(messageDataList1.get(2).getScore(), is(-1));

        scoringDate.computeScores(messageDataList1, messageList);

        assertThat(messageDataList1.get(0).getScore(), is(2));
        assertThat(messageDataList1.get(1).getScore(), is(2));
        assertThat(messageDataList1.get(2).getScore(), is(1));

    }

    /**
     * return a string of the scoring.
     */
    @Test
    void testToString() {
        assertThat(scoringDate.toString(), is("Date Scoring"));
    }
}
