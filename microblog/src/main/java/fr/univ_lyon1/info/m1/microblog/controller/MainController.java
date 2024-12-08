package fr.univ_lyon1.info.m1.microblog.controller;

import fr.univ_lyon1.info.m1.microblog.model.*;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

/**
 * Controller of the application.
 */
public class MainController {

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
    public MainController(final Y y) {
        this.model = y;
        this.interfaceDao = new DataManager();
    }

    public List<SortingStrategy> getAllSortingStrategy() {
        return model.getAllSortingStartegy();
    }

    public List<ScoringStrategy> getAllScoringStrategy() {
        return model.getAllScoringStrategy();
    }



    /**
     * Publish a message.
     *
     * @param content the content of the message.
     * @param u       the user that publish the message.
     */
    public void publish(final String content, final User u) {
            interfaceDao.publish(content, u);
            model.update();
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
    public List<MessageData> sortMessage(final User u, final SortingStrategy sortingStrategy, List<MessageData> messagesData) {
        return interfaceDao.sortMessage(u, sortingStrategy, messagesData);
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

    public User getUserFromSession() {
        return model.getUser();
    }

    /**
     * Update the view.
     */
    public void update() {
        model.update();
    }

    public void setSortingStrategy(final SortingStrategy selected) {
        model.setSortingStrategy(selected);
    }

    public void setSortingStrategy(final String s) {
        model.setSortingStrategy(s);
    }

    public SortingStrategy getSortingStrategy() {
        return model.getSortingStrategy();
    }

    public void setScoringStrategy(final ScoringStrategy selected) {
        model.setScoringStrategy(selected);
    }

    public ScoringStrategy getScoringStrategy() {
        return model.getScoringStrategy();
    }

    public List<MessageData> computeScore (final User u, final ScoringStrategy strategy) {
        return interfaceDao.computeScore(u, strategy);
    }
}
