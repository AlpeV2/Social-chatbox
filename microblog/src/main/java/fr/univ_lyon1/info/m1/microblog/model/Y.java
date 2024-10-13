package fr.univ_lyon1.info.m1.microblog.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Observable;

import fr.univ_lyon1.info.m1.microblog.view.JfxView;
import javafx.beans.InvalidationListener;

/**
 * Toplevel class for the Y microbloging application's model.
 */
public class Y extends Observable {
    /**
     * The list of users.
     *
     */
    private List<User> users = new ArrayList<>();

    public Y(){
        User foo = createUser("foo");
        User bar = createUser("bar");
    }

    /** Create a user and add it to the user's registry.
     * @param id the user id
     *
     * @return u the new User
     * */
    public User createUser(final String id) {
        User u = new User(id);
        users.add(u);
        return u;
    }

    /**
     * Create an example set of users and messages, for testing.
     */
    public void createExampleMessages() {
        add(new Message("Hello, world!"),users.get(0));
        add(new Message("What is this message?"),users.get(0));
        add(new Message("Good bye, world!"),users.get(0));
        add(new Message("Hello, you!"),users.get(0));
        add(new Message("Hello hello, world world world."),users.get(0));
        add(new Message("Le seul message de bar."),users.get(1));
    }

    /** Get the users in the registry.
     *
     *
     * @return the users
     * */
    public Collection<User> getUsers() {
        return users;
    }

    /** Post a message.
     * @param message the message
     * */
    public void add(final Message message, final User u) {
        u.addMessages(message);
        setChanged();
        notifyObservers(message);
    }
}
