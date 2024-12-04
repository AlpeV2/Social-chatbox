package fr.univ_lyon1.info.m1.microblog;

import fr.univ_lyon1.info.m1.microblog.controller.AuthentificationController;
import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.view.AuthentificationView;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Main class for the application (structure imposed by JavaFX).
 */
public class App extends Application {

    /**
     * With javafx, start() is called when the application is launched.
     */
    @Override
    public void start(final Stage stage) throws Exception {
        final Y y = new Y();
        //final Controller c = new Controller(y);
        final AuthentificationController auth = new AuthentificationController(y);

        final int width = 600;
        final int height = 600;
        //JfxView v = new JfxView(y, c, stage, width, height);
        //JfxView v2 = new JfxView(y, c, new Stage(), width, height);
        //c.update();
        AuthentificationView v_auth = new AuthentificationView(stage, auth, width, height);
        //MainView v = new MainView(y, c, stage, width, height);
    }

    /**
     * A main method in case the user launches the application using
     * App as the main class.
     *
     * @param args Tableau
     */
    public static void main(final String[] args) {
        Application.launch(args);
    }
}
