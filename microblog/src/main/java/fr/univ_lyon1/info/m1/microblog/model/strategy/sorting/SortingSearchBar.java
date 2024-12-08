package fr.univ_lyon1.info.m1.microblog.model.strategy.sorting;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.*;
import java.util.stream.Collectors;

public class SortingSearchBar implements SortingStrategy {

    List<String> research = new ArrayList<String>();

    public List<MessageData> sortMessages(final List<MessageData> messageDataList,
                                          final List<Message> messageList) {
        List<MessageData> selectedMessages = new ArrayList<>();
        for (MessageData messageData : messageDataList) {
            for (Message message : messageList) {
                if (message.getIdMessage()==messageData.getMessageId()) {
                    if(testWords(message.getContent()) || testWords(message.getIdUser())){
                        selectedMessages.add(messageData);
                    }
                }
            }
        }
        return selectedMessages;
    }

    public void setResearch(final String s) {
        research.clear();
        String[] allWords = s.split("\\s+");
        research.addAll(Arrays.asList(allWords));
    }

    /**
     * Verify if the string contains the words in research
     * @param content the content we verify
     * @return a booleean
     */
    public boolean testWords (String content) {
        for (String word : research) {
            if (content.toLowerCase().contains(word.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

}
