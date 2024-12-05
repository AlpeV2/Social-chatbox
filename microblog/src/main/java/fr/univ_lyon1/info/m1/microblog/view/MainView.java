package fr.univ_lyon1.info.m1.microblog.view;

import fr.univ_lyon1.info.m1.microblog.controller.MainController;
import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.Y;
import fr.univ_lyon1.info.m1.microblog.model.strategy.scoring.ScoringStrategy;
import fr.univ_lyon1.info.m1.microblog.model.strategy.sorting.SortingStrategy;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Main class of the View (GUI) of the application.
 */
public final class MainView implements Observer {

    /**
     * Represents the controller.
     */
    private MainController controller;

    private VBox root;

    /**
     * Represents the message numbers of the message.
     */
    private final int box = 10;

    /**
     * Set the min for the width.
     */
    private final int minwidth = 300;

    /**
     * Set the width for the box write.
     */
    private final int widthwrite = 150;

    /**
     * Set the lenght for the box write.
     */
    private final int lenghtwrite = 200;

    /**
     * Main view of the application.
     *
     * @param y      the site
     * @param stage  the stage
     * @param width  set the widht
     * @param height set the height
     */
    public MainView(final Y y, final MainController c, final Stage stage,
                    final int width, final int height) {
        stage.setTitle("Y Microblogging");

        this.controller = c;

        root = new VBox(10);

        // final Pane search = createSearchWidget();
        // root.getChildren().add(search);

        //users = new HBox(box);
        //root.getChildren().add(users);

        createUsersPanes();

        y.addObserver(this);
        try {
            sortMessages();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        // Everything's ready: add it to the scene and display it
        final Scene scene = new Scene(root, width, height);
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Create the pane containing all user's.
     */
    public void createUsersPanes() {
        root.getChildren().clear();
        User u = controller.getUserFromSession();
        ScrollPane p = new ScrollPane();
        VBox userBox = new VBox();
        p.setMinWidth(minwidth);
        p.setContent(userBox);
        root.getChildren().add(p);

        HBox strategies = new HBox();

        ComboBox<SortingStrategy> sortingStrategies = new ComboBox<>();
        sortingStrategies.getItems().addAll(
                controller.getAllSortingStrategy()
        );
        System.out.println(controller.getAllSortingStrategy());

        sortingStrategies.getSelectionModel().selectFirst();
        sortingStrategies.setOnAction(event -> {
            SortingStrategy selected = sortingStrategies.getValue();
            if (selected != null) {
                try {
                    controller.setSortingStrategy(selected);
                    sortMessages();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        ComboBox<ScoringStrategy> scoringStrategies = new ComboBox<>();
        scoringStrategies.getItems().addAll(
                controller.getAllScoringStrategy()
        );
        System.out.println(controller.getAllScoringStrategy());

        scoringStrategies.getSelectionModel().selectFirst();
        scoringStrategies.setOnAction(event -> {
            ScoringStrategy selected = scoringStrategies.getValue();
            if (selected != null) {
                try {
                    controller.setScoringStrategy(selected);
                    sortMessages();
                } catch (SQLException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        strategies.getChildren().addAll(sortingStrategies,scoringStrategies);

        VBox userMsgBox = new VBox();
        Label userID = new Label(u.getId());

        Pane textBox = createInputWidget(u);

        userBox.getChildren().addAll(userID, strategies, userMsgBox, textBox);
    }



    void setMessageList(final List<MessageData> messagesData,
                        final User user) {
        if (!messagesData.isEmpty()) {
            Node u = root.getChildren().get(0);
            ScrollPane scroll = (ScrollPane) u;
            VBox userBox = (VBox) scroll.getContent();
            Label userID = (Label) userBox.getChildren().get(0);
            if (userID.getText().equals(user.getId())) {
                VBox userMsg = (VBox) userBox.getChildren().get(2);
                userMsg.getChildren().clear();
                for (MessageData m : messagesData) {
                    Message mess = controller.getMessageById(m.getMessageId());


                    if(m.getScore() == 0 )
                    {
                        //controller.deleteMessage(m.getMessageId());
                    }
                    userMsg.getChildren().add(createMessageWidget(mess, m, user));
                }
                //break;
            }
        }
    }

    /**
     * Define the message style.
     */
    static final String MSG_STYLE = "-fx-background-color: white; "
            + "-fx-border-color: black; -fx-border-width: 1;"
            + "-fx-border-radius: 10px;" + "-fx-background-radius: 10px;"
            + "-fx-padding: 8px; " + "-fx-margin: 5px; ";


    private VBox createMessageWidget(final Message m, final MessageData d, final User user) {
        VBox msgBox = new VBox();

        HBox authorButtonBox = new HBox();
        HBox authorBox = new HBox();
        HBox buttonBox = new HBox();

        final Label labelAuthor = new Label("@" + m.getIdUser());
        labelAuthor.setStyle("-fx-font-size: 15px; -fx-font-weight: bold;");
        authorBox.getChildren().add(labelAuthor);

        String bookmarkText;
        boolean bookmarked = d.isBookmarked();
        if (bookmarked) {
            bookmarkText = "⭐";
        } else {
            bookmarkText = "Bookmark";
        }
        Button bookButton = new Button(bookmarkText);
        bookButton.setOnAction(e -> {
            if (bookButton.getText().equals("Bookmark")) {
                controller.bookmark(true, d, user);
                bookButton.setText("⭐");
                //bookButton.setStyle("-fx-text-fill: yellow;");
            } else {
                controller.bookmark(false, d, user);
                bookButton.setText("Bookmark");
                //bookButton.setStyle("-fx-text-fill: black;");
            }
        });
        buttonBox.getChildren().add(bookButton);

        if (m.getIdUser().equals(user.getId())) {
            Button deleteButton = new Button("x");
            deleteButton.setStyle("-fx-text-fill: red;");
            deleteButton.setOnAction(e -> {
                controller.deleteMessage(d.getMessageId());
            });
            buttonBox.getChildren().add(deleteButton);
        }

        authorButtonBox.getChildren().add(authorBox);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        authorButtonBox.getChildren().add(spacer);
        authorButtonBox.getChildren().add(buttonBox);

        msgBox.getChildren().add(authorButtonBox);

        final Label label = new Label(m.getContent());
        msgBox.getChildren().add(label);


        Date da = m.getDate();
        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
        String dateformat = format.format(da);

        final Label date = new Label(dateformat);
        date.setTextFill(Color.LIGHTGRAY);
        msgBox.getChildren().add(date);

        final Label score = new Label("Score : " + d.getScore());
        score.setTextFill(Color.LIGHTGRAY);
        msgBox.getChildren().add(score);

        msgBox.setStyle(MSG_STYLE);
        return msgBox;
    }

    private Pane createInputWidget(final User u) {
        final Pane input = new HBox();
        TextArea t = new TextArea();
        t.setMaxSize(lenghtwrite, widthwrite);
        t.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER && e.isControlDown()) {
                controller.publish(t.getText(), u);
                t.clear();
            }
        });
        Button s = new Button("Publish");
        s.setOnAction(e -> {
            controller.publish(t.getText(), u);
            t.clear();
        });
        input.getChildren().addAll(t, s);
        return input;
    }

    private void sortMessages() throws SQLException {
        User u = controller.getUserFromSession();
        List<MessageData> md = controller.computeScore(u,controller.getScoringStrategy());
        setMessageList(controller.sortMessage(u, controller.getSortingStrategy(), md), u);
    }

    @Override
    public void update(final Observable o, final Object arg) {
        try {
            sortMessages();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
