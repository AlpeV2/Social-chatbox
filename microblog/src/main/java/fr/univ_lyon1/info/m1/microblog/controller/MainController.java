package fr.univ_lyon1.info.m1.microblog.controller;

import fr.univ_lyon1.info.m1.microblog.model.DataManager;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;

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
    public List<MessageData> sortMessage(final User u, final SortingStrategy sortingStrategy,
                                         final List<MessageData> messagesData) {
        return interfaceDao.sortMessage(u, sortingStrategy, messagesData);
    }

    /**
     * Delete the messsage.
     *
     * @param id
     */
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

    /**
     * Set the sorting strategy for the model.
     *
     * @param selected
     */
    public void setSortingStrategy(final SortingStrategy selected) {
        model.setSortingStrategy(selected);
    }

    /**
     * Set the scoring strategy for the model.
     *
     * @param s
     */
    public void setSortingStrategy(final String s) {
        model.setSortingStrategy(s);
    }

    /**
     * Get the sorting strategy of the model.
     *
     * @return
     */
    public SortingStrategy getSortingStrategy() {
        return model.getSortingStrategy();
    }

    /**
     * Set the scoring strategy of the model.
     *
     * @param selected
     */
    public void setScoringStrategy(final ScoringStrategy selected) {
        model.setScoringStrategy(selected);
    }

    /**
     * Get the scoring strategy of the model.
     *
     * @return
     */
    public ScoringStrategy getScoringStrategy() {
        return model.getScoringStrategy();
    }

    /**
     * Compute the scoring message.
     *
     * @param u
     * @param strategy
     * @return the compute list of the message.
     */
    public List<MessageData> computeScore(final User u, final ScoringStrategy strategy) {
        return interfaceDao.computeScore(u, strategy);
    }

    /**
     * CLean all the database for user (Only for the tests).
     *
     * @param u
     */
    public void cleanAllForUser(final User u) {
        interfaceDao.cleanAllForUser(u);
    }

    /**
     * Get the datamanager (only for the tests).
     *
     * @return
     */
    public DataManager getInterfaceDao() {
        return interfaceDao;
    }
}
