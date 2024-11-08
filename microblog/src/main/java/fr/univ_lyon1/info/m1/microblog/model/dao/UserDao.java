package fr.univ_lyon1.info.m1.microblog.model.dao;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.User;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Date;

/**
 * Represent the class DAO.
 */
public class UserDao {

    private ArrayList<User> users = new ArrayList<>();

    public UserDao () {
        this.readJson();
    }

    public void readJson (){
        ObjectMapper mapper = new ObjectMapper();
        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream("user.json")) {
            if (inputStream == null) {
                System.err.println("File user.json not found");
                return;
            }
            JsonNode arrayNode = mapper.readTree(inputStream);
            for (JsonNode rootNode : arrayNode) {
                String idUser = rootNode.path("idUser").asText();
                users.add(new User(idUser));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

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
