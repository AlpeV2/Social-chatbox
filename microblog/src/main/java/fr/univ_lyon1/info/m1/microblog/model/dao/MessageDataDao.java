package fr.univ_lyon1.info.m1.microblog.model.dao;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Represent the MessageDataDao.
 */
public class MessageDataDao {

    private List<MessageData> messageData = new ArrayList<>();

    /**
     * Add the message on the DAO.
     * param message the message
     */
    public void createMessageData(final Message message, final String userId) {
        messageData.add(new MessageData(message, userId));
    }

    /**
     *  Get the message for the userID.
     *  return the message for user
     */
    public List<MessageData> getMessageDataForUser(final String id) {
        List<MessageData> userMessages = new ArrayList<>();
        for (MessageData data : messageData) {
            if (data.getUserId().equals(id)) {
                userMessages.add(data);
            }
        }
        return userMessages;
    }

    /**
     * return one message.
     */
    public Optional<MessageData> getOneMessageData(final Message message,
                                                         final String userId) {
        return messageData.stream()
                .filter(data -> data.getUserId() == userId && data.getMessage() == message)
                .findFirst();
    }
}
