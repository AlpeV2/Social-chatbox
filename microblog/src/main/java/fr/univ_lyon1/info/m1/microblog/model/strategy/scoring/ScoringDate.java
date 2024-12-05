package fr.univ_lyon1.info.m1.microblog.model.strategy.scoring;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.*;
import java.util.concurrent.TimeUnit;

public class ScoringDate implements ScoringStrategy {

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
            editWithDate(messagesDataList, messages);
        }
    }

    public void editWithDate(final List<MessageData> messagesDataList,
                              final List<Message> messages) {

        LocalDateTime date = LocalDateTime.now();
        for (MessageData messageData : messagesDataList) {
            for (Message message : messages) {
                if (message.getIdMessage()==messageData.getMessageId()) {
                    Date current = new Date();
                    int dateCalcul = (int) (current.getTime() - message.getDate().getTime());
                    int jour = (int) TimeUnit.MILLISECONDS.toDays(dateCalcul);
                    int heure = (int) (TimeUnit.MILLISECONDS.toHours(dateCalcul) - (jour * 24));

                    if (heure < 24 && jour < 1) {
                        messageData.setScore(messageData.getScore() + 2);
                    } else if (jour >= 1 && jour < 7) {
                        messageData.setScore(messageData.getScore() + 1);
                    }
                    break;
                }
            }
        }
    }


    public String toString() {return "Date Scoring";}

}
