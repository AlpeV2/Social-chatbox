package fr.univ_lyon1.info.m1.microblog.model.dao;

import fr.univ_lyon1.info.m1.microblog.model.User;

import java.util.ArrayList;

/**
 * Represent the class DAO.
 */
public class UserDao {

    private ArrayList<User> users = new ArrayList<>();

    /**
     * Create a user and add it to the registry.
     *
     * @param id the user id
     */
    public User createUser(final String id) {
        User u = new User(id);
        users.add(u);
        return u;
    };

    /**
     * return the User by the ID.
     */
    public User getUserById(final String id) {
        for (User u : users) {
            if (u.getId().equals(id)) {
                return u;
            }
        }
        return null;
    };

    public ArrayList<User> getAllUsers() {
        return users;
    };

}
