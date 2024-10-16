package fr.univ_lyon1.info.m1.microblog.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Observable;

/**
 * Toplevel class for the Y microbloging application's model.
 */
public class Y extends Observable {
    /**
     * The list of users.
     */
    private List<User> users = new ArrayList<>();

    /**
     * The default constructor of Y.
     */
    public Y() {
        User foo = createUser("foo");
        User bar = createUser("bar");
    }

    /**
     * Create a user and add it to the user's registry.
     *
     * @param id the user id
     * @return u the new User
     */
    public User createUser(final String id) {
        User u = new User(id);
        users.add(u);
        return u;
    }

    /**
     * Create an example set of users and messages, for testing.
     */
    public void createExampleMessages() {
        add(new Message("Hello, world!"), users.get(0));
        add(new Message("What is this message?"), users.get(0));
        add(new Message("Good bye, world!"), users.get(0));
        add(new Message("Hello, you!"), users.get(0));
        add(new Message("Hello hello, world world world."), users.get(0));
        add(new Message("Le seul message de bar."), users.get(1));
    }

    /**
     * Get the users in the registry.
     *
     * @return the users
     */
    public Collection<User> getUsers() {
        return users;
    }

    /**
     * Bookmark a message.
     *
     * @param bookmarked a boolean value indicating the desired bookmark status.
     * @param d          the message data to change.
     */
    public void setBookmarked(final boolean bookmarked, final MessageData d) {
        d.setBookmarked(bookmarked);
        setChanged();
        notifyObservers();
    }

    /**
     * Sort the list of messages for the user u.
     *
     * @param u the user
     */
    public void sortMessages(final User u) {
        LinkedHashMap<Message, MessageData> messageList = u.getMessages();
        LinkedHashMap<Message, MessageData> sortedMessagesList = new LinkedHashMap<>();
        new BookmarkScoring().computeScores(messageList);
        LinkedHashMap<Message, MessageData> sortedMessageList =
                new LinkedHashMap<>();
        messageList.entrySet().stream().sorted(Collections.reverseOrder(
                (Map.Entry<Message, MessageData> left,
                 Map.Entry<Message, MessageData> right) -> {
                    return left.getValue().compare(right.getValue());
                })).forEach((Map.Entry<Message, MessageData> e) -> {
            sortedMessageList.put(e.getKey(), e.getValue());
        });
        u.setMessage(sortedMessageList);
    }

    /**
     * Post a message.
     *
     * @param message the message
     */
    public void add(final Message message, final User u) {
        for (User us : users) {
            us.addMessages(message);
        }
        setChanged();
        notifyObservers(message);
    }

    /**
     * Return the message list of the user.
     * @param user the user
     * @return the message list
     */
    public LinkedHashMap<Message, MessageData> getMessageList(final User user) {
        if (users.contains(user)) {
            return user.getMessages();
        } else {
            return null;
        }
    }
}
