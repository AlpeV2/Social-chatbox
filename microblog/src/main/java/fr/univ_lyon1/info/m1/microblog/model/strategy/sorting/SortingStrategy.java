package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.List;

public interface SortingStrategy {
    public List<MessageData> sortMessages(final List<MessageData> messageDataList,
                                          final List<Message> messageList);

    public String toString();
}
