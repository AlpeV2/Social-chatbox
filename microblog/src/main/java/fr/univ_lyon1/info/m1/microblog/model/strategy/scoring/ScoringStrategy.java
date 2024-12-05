package fr.univ_lyon1.info.m1.microblog.model.strategy.scoring;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.List;

public interface ScoringStrategy {

    public void computeScores(final List<MessageData> messagesDataList,
                              final List<Message> messages);

    public String toString();
}
