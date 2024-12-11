package fr.univ_lyon1.info.m1.microblog.model;

import fr.univ_lyon1.info.m1.microblog.model.dao.MessageDataSQL;
import fr.univ_lyon1.info.m1.microblog.model.dao.MessageSQL;
import fr.univ_lyon1.info.m1.microblog.model.dao.UserSQL;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;


import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Data manager of the application.
 */
public class DataManager {

    /**
     * Represents the userDao.
     */
    private UserSQL usersDao;

    /**
     * Represents the messageDao.
     */
    private MessageSQL messagesDao;

    /**
     * Represents the messageDataDao.
     */
    private MessageDataSQL messageDataDao;

    /**
     * Default constructor for DataManager.
     */
    public DataManager() {
        this.usersDao = new UserSQL();
        this.messagesDao = new MessageSQL();
        this.messageDataDao = new MessageDataSQL();
    }

    /**
     * Create a user.
     *
     * @param id the id of the user
     */
    public User createNewUser(final String id, final String password) {
        if (usersDao.getUserById(id) == null) {
            User u = usersDao.createUser(id, password);
            messageDataDao.createMessageDataForNewUser(id, messagesDao.getAllMessagesId());
            return u;
        }
        return null;
    }

    /**
     * Publish a message.
     *
     * @param content the content of the message.
     * @param u       the user that publish the message.
     */
    public void publish(final String content, final User u) {
        final Message message = messagesDao.createMessage(content, u.getId());
        for (final User us : usersDao.getAllUsers()) {

            messageDataDao.createMessageData(message.getIdMessage(), us.getId());
        }
    }

    /**
     * Get the user by the Id and the password.
     *
     * @param idUser
     * @param password
     * @return the user
     */
    public User getUserByIdAndPassword(final String idUser, final String password) {
        return usersDao.getUserByIdAndPassword(idUser, password);
    }

    /**
     * Bookmark a message.
     *
     * @param bookmarked a boolean value indicating the desired bookmark status.
     * @param d          the message data to change.
     * @param user       the user that bookmark the message.
     */
    public void bookmark(final boolean bookmarked, final MessageData d, final User user) {
        Optional<MessageData> mData =
                messageDataDao.getOneMessageData(d.getMessageId(), user.getId());
        if (mData.isPresent()) {
            mData.get().setBookmarked(bookmarked);
            messageDataDao.setBookmarked(mData.get(), bookmarked);
        }
    }

    /**
     * Sort the messages for the user.
     *
     * @param u the user.
     * @return the list of MessageData sorted
     */
    public List<MessageData> sortMessage(final User u, final SortingStrategy sortingStrategy,
                                         final List<MessageData> messagesData) {
        return u.sortMessages(messagesData, messagesDao.getAllMessages(), sortingStrategy);
    }

    /**
     * Get all the users.
     *
     * @return the list of User.
     */
    public List<User> getUsers() {
        return usersDao.getAllUsers();
    }

    /**
     * Get one message by his id.
     *
     * @param id the id of the message.
     * @return the message
     */
    public Message getMessageById(final int id) {
        return messagesDao.getMessageById(id);
    }

    /**
     * Delete the message.
     *
     * @param id
     */
    public void deleteMessage(final int id) {
        messageDataDao.deleteMessageData(id);
        messagesDao.deleteMessage(id);
    }

    /**
     * Computes the score for each message.
     *
     * @param u
     * @param strategy
     * @return the score of each message.
     */
    public List<MessageData> computeScore(final User u, final ScoringStrategy strategy) {
        try {
            List<MessageData> md = messageDataDao.getMessageDataForUser(u.getId());
            strategy.computeScores(md, messagesDao.getAllMessages());
            return md;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Clean all the database for one User (only for tests and messages).
     *
     * @param u
     */
    public void cleanAllForUser(final User u) {
        List<Integer> idMessageDelete = messagesDao.getAllMessagesIdByIdUser(u.getId());
        for (Integer id : idMessageDelete) {
            messageDataDao.deleteMessageDataUsers(id);
        }
        usersDao.deleteUserById(u.getId());
        messageDataDao.deleteMessageDataUser(u.getId());
        messagesDao.deleteMessageByIdUser(u.getId());
    }

    /**
     * Get one id of the message by the user(only for tests and one message).
     *
     * @param u the user.
     * @return the id of the message
     */
    public int getIdMessageByIdUser(final User u) {
        return messagesDao.getIdMessageIdByUser(u.getId());
    }
}
