package fr.univ_lyon1.info.m1.microblog;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.view.JfxView;
import javafx.application.Application;
import javafx.stage.Stage;

/**
 * Main class for the application (structure imposed by JavaFX).
 */
public class App extends Application {
    /**
     *  Represents the widht of the appli.
     */
    private int width = 600;

    /**
     *  Represent the height.
     */
    private int height = 600;

    /**
     * With javafx, start() is called when the application is launched.
     */
    @Override
    public void start(final Stage stage) throws Exception {
        final Y y = new Y();
        JfxView v = new JfxView(y, stage, width, height);
        v.addMessage(new Message("Hello"));
        y.createExampleMessages(v);

        // Second view (uncomment to activate)
        // new JfxView(y, new Stage(), 400, 400);
    }

    /**
     * A main method in case the user launches the application using
     * App as the main class.
     * @param args Tableau
     */
    public static void main(final String[] args) {
        Application.launch(args);
    }
}
