package fr.univ_lyon1.info.m1.microblog.controller;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.model.dao.MessageDao;
import fr.univ_lyon1.info.m1.microblog.model.dao.MessageDataDao;
import fr.univ_lyon1.info.m1.microblog.model.dao.UserDao;

import java.util.List;
import java.util.Optional;

/**
 * Controller of the application.
 */
public class Controller {

    /**
     * Represents the model.
     */
    private Y model;

    /**
     * Represents the userDao.
     */
    private UserDao usersDao = new UserDao();

    /**
     * Represents the messageDao.
     */
    private MessageDao messagesDao = new MessageDao();

    /**
     * Represents the messageDataDao.
     */
    private MessageDataDao messageDataDao = new MessageDataDao();


    /**
     * Default constructor for Controller.
     *
     * @param y is the application.
     */
    public Controller(final Y y) {
        this.model = y;
        createUser("foo");
        createUser("bar");
    }

    /**
     * Create a user.
     *
     * @param id the id of the user
     */
    public void createUser(final String id) {
        User u = usersDao.createUser(id);
    }

    /**
     * Create example messages.
     *
     */
    public void createExampleMessages() {
        publish("Hello, world!", usersDao.getUserById("foo"));
        publish("What is this message?", usersDao.getUserById("foo"));
        publish("Good bye, world!", usersDao.getUserById("foo"));
        publish("Hello, you!", usersDao.getUserById("foo"));
        publish("Hello hello, world world world.", usersDao.getUserById("foo"));
        publish("Le seul message de bar.", usersDao.getUserById("bar"));
    }

    /**
     * Publish a message.
     *
     * @param content the content of the message.
     * @param u       the user that publish the message.
     */
    public void publish(final String content, final User u) {
        final Message message = messagesDao.createMessage(content, u);
        for (final User us : usersDao.getAllUsers()) {
            messageDataDao.createMessageData(message, us.getId());
        }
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
        Optional<MessageData> mData =
                messageDataDao.getOneMessageData(d.getMessage(), user.getId());
        if (mData.isPresent()) {
            mData.get().setBookmarked(bookmarked);
            model.update();
        }
    }

    /**
     * Sort the messages for the user.
     *
     * @param u the user.
     * @return the list of MessageData sorted
     */
    public List<MessageData> sortMessage(final User u) {
        return u.sortMessages(messageDataDao.getMessageDataForUser(u.getId()));
    }

    /**
     * Get all the users.
     *
     * @return the list of User.
     */
    public List<User> getUsers() {
        return usersDao.getAllUsers();
    }
}
