package fr.univ_lyon1.info.m1.microblog.controller;

import fr.univ_lyon1.info.m1.microblog.model.DataManager;
import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.model.session.Context;
import fr.univ_lyon1.info.m1.microblog.view.MainView;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;

public class AuthentificationController {

    private DataManager interfaceDao = new DataManager();
    private Y model;

    public AuthentificationController(final Y y) throws SQLException {
        model = y;
    }

    public void tryLogIn(final String idUser, final String password, final Stage stage, final int width, final int height) {
        User u = interfaceDao.getUserByIdAndPassword(idUser, password);
        if (u != null) {
            switchToMainView(u, stage, width, height);
        }
    }

    public void trySignIn(final String idUser, final String password, final Stage stage, final int width, final int height) {
        User u = interfaceDao.createNewUser(idUser, password);
        if (u != null) {
            switchToMainView(u, stage, width, height);
        }
    }

    public void switchToMainView(final User u, Stage stage, int width, int height) {
        model.setSessionContext(new Context(u));
        try {
            MainView v = new MainView(model, new MainController(model), stage, width, height);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
