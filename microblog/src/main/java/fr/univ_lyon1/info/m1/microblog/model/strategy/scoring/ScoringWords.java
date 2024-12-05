package fr.univ_lyon1.info.m1.microblog.model.strategy.scoring;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.*;


public class ScoringWords implements ScoringStrategy {


    /**
     * Represent the list of the badwords
     */
    String[] badWords = {"buzz", "lol"};

    /**
     * Verify if the string contains the badWords
     * @param content the content we verify
     * @return a booleean
     */
    public boolean badContent(String content) {
        for (String word : badWords) {
            if (content.toLowerCase().contains(word.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Set the scoring message at -1 if the message contain the badWords
     * @param messageDataList
     * @param messages
     */
    public void computeScores(final List<MessageData> messagesDataList,
                              final List<Message> messages) {
        if (!messagesDataList.isEmpty() && !messages.isEmpty()) {
            Set<String> bookmarkedWords = new HashSet<>();
            messagesDataList.forEach((MessageData d) -> {
                Message m = null;
                int messId = d.getMessageId();
                for (Message message : messages) {
                    if (message.getIdMessage() == messId) {
                        m = message;
                        break;
                    }
                }
                String[] w = m.getContent().toLowerCase().split("[^\\p{Alpha}]+");
                Set<String> words = new HashSet<>();
                words.addAll(Arrays.asList(w));
                d.setWords(words);
                if (d.isBookmarked()) {
                    bookmarkedWords.addAll(words);
                }
            });

            messagesDataList.forEach((MessageData d) -> {
                int score = 0;
                for (String x : d.getWords()) {
                    if (bookmarkedWords.contains(x)) {
                        score++;
                    }
                }
                d.setScore(score);
            });
            editWithWords(messagesDataList, messages);
        }
    }

    public void editWithWords(final List<MessageData> messagesDataList,
                             final List<Message> messages) {
        for (MessageData messageData : messagesDataList) {
            for (Message message : messages) {
                if (message.getIdMessage()==messageData.getMessageId()) {
                    if(badContent(message.getContent())){
                        messageData.setScore(-1);
                    }
                    break;
                }
            }
        }
    }

    public String toString() {return "Words Scoring";}

}
