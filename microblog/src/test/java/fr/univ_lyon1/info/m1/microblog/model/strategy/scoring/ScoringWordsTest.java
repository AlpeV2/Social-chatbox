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


class ScoringWordsTest {

    private ScoringWords scoringWords = new ScoringWords();

    @Test
    void badContent() {
        assertTrue(scoringWords.badContent("lol"));
        assertTrue(scoringWords.badContent("buzz"));
        assertFalse(scoringWords.badContent("alpe"));
    }

    @Test
    void computeScores() {
        Message message1 = new Message("lol", "userTest", 99);
        Message message2 = new Message("content2", "userTest", 100);
        Message message3 = new Message("buzz", "userTest", 101);

        List<Message> messageList = new ArrayList<>();
        messageList.add(message1);
        messageList.add(message2);
        messageList.add(message3);

        MessageData messageData1 = new MessageData(99, "userTest");
        messageData1.setScore(18);
        MessageData messageData2 = new MessageData(100, "userTest", true);
        messageData2.setScore(3);
        MessageData messageData3 = new MessageData(101, "userTest");
        messageData3.setScore(5);

        List<MessageData> messageDataList1 = new ArrayList<MessageData>();
        messageDataList1.add(messageData1);
        messageDataList1.add(messageData2);
        messageDataList1.add(messageData3);

        assertThat(messageDataList1.get(0).getScore(), is(18));
        assertThat(messageDataList1.get(1).getScore(), is(3));
        assertThat(messageDataList1.get(2).getScore(), is(5));

        scoringWords.computeScores(messageDataList1, messageList);

        assertThat(messageDataList1.get(0).getScore(), is(-1));
        assertThat(messageDataList1.get(1).getScore(), is(1));
        assertThat(messageDataList1.get(2).getScore(), is(-1));

    }

    @Test
    void editWithWords() {
        Message message1 = new Message("lol", "userTest", 99);
        Message message2 = new Message("content2", "userTest", 100);
        Message message3 = new Message("buzz", "userTest", 101);

        List<Message> messageList = new ArrayList<>();
        messageList.add(message1);
        messageList.add(message2);
        messageList.add(message3);

        MessageData messageData1 = new MessageData(99, "userTest");
        messageData1.setScore(18);
        MessageData messageData2 = new MessageData(100, "userTest");
        messageData2.setScore(3);
        MessageData messageData3 = new MessageData(101, "userTest");
        messageData3.setScore(5);

        List<MessageData> messageDataList1 = new ArrayList<MessageData>();
        messageDataList1.add(messageData1);
        messageDataList1.add(messageData2);
        messageDataList1.add(messageData3);

        assertThat(messageDataList1.get(0).getScore(), is(18));
        assertThat(messageDataList1.get(1).getScore(), is(3));
        assertThat(messageDataList1.get(2).getScore(), is(5));

        scoringWords.editWithWords(messageDataList1, messageList);

        assertThat(messageDataList1.get(0).getScore(), is(-1));
        assertThat(messageDataList1.get(1).getScore(), is(3));
        assertThat(messageDataList1.get(2).getScore(), is(-1));

    }

    @Test
    void testToString() {
        assertThat(scoringWords.toString(), is("Words Scoring"));
    }
}
