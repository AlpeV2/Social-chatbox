package fr.univ_lyon1.info.m1.microblog.model.strategy.scoring;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


/**
 * Represent the scoringWords strategy class.
 */
public class ScoringWords implements ScoringStrategy {


    /**
     * Represent the list of the badwords.
     */
    private String[] badWords = {"buzz", "lol"};

    /**
     * Verify if the string contains the badWords.
     *
     * @param content the content we verify
     * @return a booleean
     */
    public boolean badContent(final String content) {
        for (String word : badWords) {
            if (content.toLowerCase().contains(word.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Set the scoring message at -1 if the message contain the badWords.
     *
     * @param messagesDataList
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
                int score = 1;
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

    /**
     * Set the score by the strategy words.
     * @param messagesDataList
     * @param messages
     */
    public void editWithWords(final List<MessageData> messagesDataList,
                              final List<Message> messages) {
        for (MessageData messageData : messagesDataList) {
            for (Message message : messages) {
                if (message.getIdMessage() == messageData.getMessageId()) {
                    if (badContent(message.getContent())) {
                        messageData.setScore(-1);
                    }
                    break;
                }
            }
        }
    }

    /**
     * Convert to string.
     *
     * @return
     */
    public String toString() {
        return "Words Scoring";
    }

}
