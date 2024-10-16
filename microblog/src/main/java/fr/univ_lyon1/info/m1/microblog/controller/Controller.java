package fr.univ_lyon1.info.m1.microblog.controller;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.Y;

/**
 * Controller of the application.
 */
public class Controller {

    /**
     * Represents the model.
     */
    private Y model;

    /**
     * Default constructor for Controller.
     *
     * @param y is the application.
     */
    public Controller(final Y y) {
        this.model = y;
    }

    /**
     * Publish a message.
     *
     * @param content the content of the message.
     * @param u       the user that publish the message.
     */
    public void publish(final String content, final User u) {
        model.add(new Message(content), u);
    }

    /**
     * Bookmark a message.
     *
     * @param bookmarked a boolean value indicating the desired bookmark status.
     * @param d          the message data to change.
     */
    public void bookmark(final boolean bookmarked, final MessageData d) {
        model.setBookmarked(bookmarked, d);
    }

    /**
     * Sort the messages for the user.
     *
     * @param u the user.
     */
    public void sortMessage(final User u) {
        model.sortMessages(u);
    }
}
