package fr.univ_lyon1.info.m1.microblog.model;

import java.util.ArrayList;
import java.util.List;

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
     *
     */
    private List<Message> messages = new ArrayList<>();

    /**
     * Add a message to the list.
     *
     * @param message the message to add
     */
    public void addMessages(final Message message) {
        this.messages.add(message);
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
     * The set of id.
     *
     * @param ide the id of user
     */
    public void setId(final String ide) {
        this.id = ide;
    }
}
