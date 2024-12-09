package fr.univ_lyon1.info.m1.microblog.model.strategy.scoring;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.List;

/**
 * Represent the interface of each scoring strategy.
 */
public interface ScoringStrategy {

    /**
     * Computes socre of each message by the strategy.
     *
     * @param messagesDataList
     * @param messages
     */
    void computeScores(List<MessageData> messagesDataList, List<Message> messages);

    /**
     * Convert to string.
     *
     * @return
     */
    String toString();
}
