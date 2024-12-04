package fr.univ_lyon1.info.m1.microblog.model.strategy.scoring;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.time.temporal.Temporal;
import java.util.*;

public class ScoringDate implements ScoringStrategy {

    public void computeScores(final List<MessageData> messagesDataList,
                              final List<Message> messages) {

        LocalDateTime date = LocalDateTime.now();
        for (MessageData messageData : messagesDataList) {
            for (Message message : messages) {
                if (message.getIdMessage()==messageData.getMessageId()) {
                    int jour = (int) ChronoUnit.DAYS.between((Temporal) message.getDate(), date);
                    int heure = (int) ChronoUnit.HOURS.between((Temporal) message.getDate(), date);
                    if (heure < 24 && jour < 1) {
                        messageData.setScore(2);
                    } else if (jour >= 1 && jour < 7) {
                        messageData.setScore(1);
                    }
                    break;
                }
            }
        }
    }

}
