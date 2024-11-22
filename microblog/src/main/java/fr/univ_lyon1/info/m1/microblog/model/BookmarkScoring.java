package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Scoring of messages based on bookmarks.
 */
public class BookmarkScoring {

    /**
     * Compute the score for all messages in messagesDataList.
     *
     * @param messagesDataList The messageData list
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
        }
    }
}

