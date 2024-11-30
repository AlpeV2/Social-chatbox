package fr.univ_lyon1.info.m1.microblog.controller;
import fr.univ_lyon1.info.m1.microblog.model.DataManager;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.strategy.SortingBookmark;
import fr.univ_lyon1.info.m1.microblog.model.strategy.SortingDate;
import fr.univ_lyon1.info.m1.microblog.model.strategy.SortingStrategy;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Controller of the application.
 */
public class Controller {

    /**
     * Represents the model.
     */
    private Y model;

    /**
     * Represents the data manager.
     */
    private DataManager interfaceDao;

    /**
     * Default constructor for Controller.
     *
     * @param y is the application.
     */
    public Controller(final Y y) throws IOException {
        this.model = y;
        this.interfaceDao = new DataManager();
    }

    public List<SortingStrategy> getAllSortingStrategy () {
        return model.getAllSortingStartegy();
    }

    /*public void changeSorting (final User u, final SortingStrategy sortingStrategy ) {
        model.changeSorting(u,sortingStrategy);
    }*/

    /**
     * Create a user.
     *
     * @param id the id of the user
     */
    public void createUser(final String id) {
        interfaceDao.createUser(id);
        //model.update();
    }

    /**
     * Publish a message.
     *
     * @param content the content of the message.
     * @param u       the user that publish the message.
     */
    public void publish(final String content, final User u) {
        Message test = new Message(content,"test",99);
        if(!unauthorizedWords(test))
        {
            interfaceDao.publish(content, u);
            model.update();
        }

    }

    public void delete(final int id) {
        interfaceDao.delete(id);
        model.update();
    }


    public boolean unauthorizedWords(final Message d) {
        return d.bannedContent(d.getContent());
    }

    /**
     * Bookmark a message.
     *
     * @param bookmarked a boolean value indicating the desired bookmark status.
     * @param d          the message data to change.
     * @param user       the user that bookmark the message.
     */
    public void bookmark(final boolean bookmarked, final MessageData d, final User user) {
        interfaceDao.bookmark(bookmarked, d, user);
        model.update();
    }

    /**
     * Sort the messages for the user.
     *
     * @param u the user.
     * @return the list of MessageData sorted
     */
    public List<MessageData> sortMessage(final User u, final SortingStrategy sortingStrategy ) throws SQLException {
        return interfaceDao.sortMessage(u, sortingStrategy);
    }

    public void deleteMessage(final int id) {
        interfaceDao.deleteMessage(id);
        model.update();
    }

    /**
     * Get all the users.
     *
     * @return the list of User.
     */
    public List<User> getUsers() {
        return interfaceDao.getUsers();
    }

    /**
     * Get one message by his id.
     *
     * @param id the id of the message.
     * @return the message
     */
    public Message getMessageById(final int id) {
        return interfaceDao.getMessageById(id);
    }

    /**
     * Update the view.
     */
    public void update() {
        model.update();
    }
}
