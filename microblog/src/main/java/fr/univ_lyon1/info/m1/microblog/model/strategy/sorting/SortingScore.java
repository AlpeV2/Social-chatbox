package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;


import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Represent the sorting score strategy.
 */
public class SortingScore implements SortingStrategy {

    /**
     * Sort the message by the score of the messages.
     * @param messageDataList
     * @param messageList
     * @return
     */
    public List<MessageData> sortMessages(final List<MessageData> messageDataList,
                                          final List<Message> messageList) {
        return messageDataList.stream()
                .sorted(Comparator.comparingInt(MessageData::getScore).reversed())
                .collect(Collectors.toList());
    }

    /**
     * Convert to string.
     * @return
     */
    public String toString() {
        return "Score sorting";
    }
}

