package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Represent the sorting bookmark.
 */
public class SortingBookmark implements SortingStrategy {


    /**
     * Sort the message by the bookmark.
     * @param messageDataList
     * @param messageList
     * @return
     */
    public List<MessageData> sortMessages(final List<MessageData> messageDataList,
                                          final List<Message> messageList) {
        return messageDataList.stream()
                .sorted((m1, m2) -> Boolean.compare(m2.isBookmarked(), m1.isBookmarked()))
                .collect(Collectors.toList());
    }

    /**
     * Convert to string.
     * @return
     */
    public String toString() {
        return "Bookmark sorting";
    }
}
