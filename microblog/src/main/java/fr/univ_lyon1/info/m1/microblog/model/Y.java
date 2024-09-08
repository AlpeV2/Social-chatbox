package fr.univ_lyon1.info.m1.microblog.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import fr.univ_lyon1.info.m1.microblog.view.JfxView;

/**
 * Toplevel class for the Y microbloging application's model.
 */
public class Y {
    /**
     * The list of users.
     *
     */
    private List<User> users = new ArrayList<>();

    /**
     *  Represents the view.
     *
     */
    private JfxView view;

    /**
     *
     * Set the view.
     * @param viewe the view
     */
    public void setView(final JfxView viewe) {
        this.view = viewe;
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
     * @param v the view
     */
    public void createExampleMessages(final JfxView v) {
        User foo = createUser("foo");
        User bar = createUser("bar");
        setView(v);
        view.createUsersPanes();
        Message m1 = new Message("Hello, world!");
        add(m1);
        Message m2 = new Message("What is this message?");
        add(m2);
        add(new Message("Good bye, world!"));
        add(new Message("Hello, you!"));
        add(new Message("Hello hello, world world world."));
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
    public void add(final Message message) {
        view.addMessage(message);
    }
}
