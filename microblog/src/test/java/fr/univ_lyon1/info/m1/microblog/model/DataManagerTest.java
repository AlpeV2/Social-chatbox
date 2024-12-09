package fr.univ_lyon1.info.m1.microblog.model;
import fr.univ_lyon1.info.m1.microblog.model.dao.MessageDataSQL;
import fr.univ_lyon1.info.m1.microblog.model.dao.MessageSQL;
import fr.univ_lyon1.info.m1.microblog.model.dao.UserSQL;

import org.junit.jupiter.api.Test;

import java.sql.SQLException;


class DataManagerTest {

    private DataManager dataManager;
    private UserSQL mockUserSQL;
    private MessageSQL mockMessageSQL;
    private MessageDataSQL mockMessageDataSQL;


    DataManagerTest() throws SQLException {
    }

    @Test
    void createNewUser() {
    }

    @Test
    void publish() {
    }

    @Test
    void getUserByIdAndPassword() {
    }

    @Test
    void bookmark() {
    }

    @Test
    void sortMessage() {
    }

    @Test
    void getUsers() {
    }

    @Test
    void getMessageById() {
    }

    @Test
    void deleteMessage() {
    }

    @Test
    void computeScore() {
    }
}
