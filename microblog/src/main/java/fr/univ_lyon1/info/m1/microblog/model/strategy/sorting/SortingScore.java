package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represent the sorting score strategy.
 */
public class SortingScore implements SortingStrategy {

    private int seuil = 0;

    /**
     * Sort the message by the score of the messages.
     *
     * @param messageDataList
     * @param messageList
     * @return
     */
    public List<MessageData> sortMessages(final List<MessageData> messageDataList,
                                          final List<Message> messageList) {
        Map<Integer, Date> map = messageList.stream()
                .collect(Collectors.toMap(Message::getIdMessage, Message::getDate));

        return messageDataList.stream()
                .filter(messageData -> messageData.getScore() > seuil)
                .sorted((md1, md2) -> {
                    int comparaison = Integer.compare(md2.getScore(), md1.getScore());
                    if (comparaison != 0) {
                        return comparaison;
                    }
                    Date date1 = map.get(md1.getMessageId());
                    Date date2 = map.get(md2.getMessageId());
                    return date1.compareTo(date2);
                })
                .collect(Collectors.toList());
    }

    /**
     * Convert to string.
     *
     * @return
     */
    public String toString() {
        return "Relevance sorting";
    }
}
