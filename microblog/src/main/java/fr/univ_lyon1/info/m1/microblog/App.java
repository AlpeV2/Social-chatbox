package fr.univ_lyon1.info.m1.microblog;

import fr.univ_lyon1.info.m1.microblog.controller.Controller;
import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.view.JfxView;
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
        final Controller c = new Controller(y);

        final int width = 600;
        final int height = 600;
        JfxView v = new JfxView(y, c, stage, width, height);
        JfxView v2 = new JfxView(y, c, new Stage(), width, height);

        y.addObserver(v); //peut mettre dans le constructeur de la view
        y.addObserver(v2);

        y.createExampleMessages();


        // Second view (uncomment to activate)
        // new JfxView(y, new Stage(), 400, 400);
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
