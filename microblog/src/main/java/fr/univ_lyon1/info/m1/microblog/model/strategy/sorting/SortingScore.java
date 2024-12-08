package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.*;
import java.util.stream.Collectors;

public class SortingScore implements SortingStrategy {


    public List<MessageData> sortMessages(final List<MessageData> messageDataList,
                                          final List<Message> messageList) {
        return messageDataList.stream()
                .sorted(Comparator.comparingInt(MessageData::getScore).reversed())
                .collect(Collectors.toList());
    }

    public String toString() {
        return "Score sorting";
    }
}

