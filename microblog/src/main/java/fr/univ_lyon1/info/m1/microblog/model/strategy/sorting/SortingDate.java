package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Represent the sorting date.
 */
public class SortingDate implements SortingStrategy {

    /**
     * Sort the message by the date of publish.
     * @param messageDataList
     * @param messageList
     * @return
     */
    public List<MessageData> sortMessages(final List<MessageData> messageDataList,
                                          final List<Message> messageList) {
        List<Message> sortedMessages = messageList.stream()
                .sorted((m1, m2) -> m2.getDate().compareTo(m1.getDate()))
                .collect(Collectors.toList());

        Map<Integer, MessageData> messageDataMap = messageDataList.stream()
                .collect(Collectors.toMap(MessageData::getMessageId, md -> md));

        List<MessageData> sortedMessageDataList = sortedMessages.stream()
                .map(message -> messageDataMap.get(message.getIdMessage()))
                .collect(Collectors.toList());

        return sortedMessageDataList;
    }

    /**
     * Convert to string.
     * @return
     */
    public String toString() {
        return "Date sorting";
    }
}
