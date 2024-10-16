package fr.univ_lyon1.info.m1.microblog.model;

import java.util.LinkedHashMap;

/**
 * User of the application.
 */
public class User {
    /**
     * The id.
     */
    private String id;

    /**
     * The list of messages.
     */
    private LinkedHashMap<Message, MessageData> messages = new LinkedHashMap<>();

    /**
     * Add a message to the list.
     *
     * @param message the message to add
     */
    public void addMessages(final Message message) {
        this.messages.put(message, new MessageData());
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }

    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        User other = (User) obj;
        if (id == null) {
            if (other.id != null) {
                return false;
            }
        } else if (!id.equals(other.id)) {
            return false;
        }
        return true;
    }

    /**
     * Default constructor for User.
     *
     * @param ide must be a unique identifier.
     */
    public User(final String ide) {
        this.id = ide;
    }

    /**
     * The get of id.
     *
     * @return the id
     */
    public String getId() {
        return id;
    }

    /**
     * The get of messages.
     *
     * @return the messages
     */
    public LinkedHashMap<Message, MessageData> getMessages() {
        return messages;
    }

    /**
     * Replace the actual list by the one in parameter.
     *
     * @param list the new list
     */
    public void setMessage(final LinkedHashMap<Message, MessageData> list) {
        messages = list;
    }

    /**
     * The set of id.
     *
     * @param ide the id of user
     */
    public void setId(final String ide) {
        this.id = ide;
    }
}
