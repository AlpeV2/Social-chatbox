package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class SortingBookmark implements SortingStrategy {


    public List<MessageData> sortMessages(final List<MessageData> messageDataList,
                                          final List<Message> messageList) {
        return messageDataList.stream().sorted(MessageData::compare).collect(Collectors.toList())
                .reversed();
    }

    public String toString() {
        return "Bookmark sorting";
    }
}
