package fr.univ_lyon1.info.m1.microblog.model.dao;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.User;

import java.util.LinkedHashMap;

/**
 * Represent the MessageDao.
 */
public class MessageDao {

    private LinkedHashMap<Message, User> messages = new LinkedHashMap<>();

    /**
     * Create the message with content for the user.
     */
    public Message createMessage(final String content, final User user) {
        Message message = new Message(content);
        messages.put(message, user);
        System.out.println("J'ajoute un message dans la BDD messageDatas \0");
        return message;
    }

    public LinkedHashMap<Message, User> getAllMessages() {
        return messages;
    }
}
