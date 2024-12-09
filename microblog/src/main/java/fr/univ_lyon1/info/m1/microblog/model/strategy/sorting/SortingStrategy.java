package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.List;

/**
 * Represent the interface of sorting.
 */
public interface SortingStrategy {
    /**
     * Sort the message by the strategy.
     *
     * @param messageDataList
     * @param messageList
     * @return
     */
    List<MessageData> sortMessages(List<MessageData> messageDataList,
                                   List<Message> messageList);

    /**
     * Convert to string.
     *
     * @return
     */
    String toString();
}
