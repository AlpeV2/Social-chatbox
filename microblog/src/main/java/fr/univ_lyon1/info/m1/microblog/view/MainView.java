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
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.ScrollPane;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Observable;
import java.util.Observer;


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
    public MainView(final Y y, final MainController c, final Stage stage, final int width,
                    final int height) {
        stage.setTitle("Y Microblogging");
        this.controller = c;
        root = new VBox(10);
        root.getStyleClass().add("root");
        createUsersPanes();
        y.addObserver(this);
        sortMessages();
        // Everything's ready: add it to the scene and display it
        final Scene scene = new Scene(root, width, height);
        scene.getStylesheets().add("file:src/main/resources/style.css");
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
        p.getStyleClass().add("scrollpane");
        VBox userBox = new VBox();
        userBox.getStyleClass().add("vbox");
        p.setMinWidth(minwidth);
        p.setContent(userBox);
        root.getChildren().add(p);

        final HBox strategies = createStrategySelector();
        final Pane searchBox = createSearchBar(strategies);

        VBox userMsgBox = new VBox();
        userMsgBox.getStyleClass().add("vbox");
        Label userID = new Label(u.getId());
        userID.getStyleClass().add("label");

        Pane textBox = createInputWidget(u);

        userBox.getChildren().addAll(userID, strategies, searchBox, userMsgBox, textBox);
    }

    /**
     * Create the search bar.
     *
     * @param strategies
     * @return
     */
    public Pane createSearchBar(final HBox strategies) {
        Pane searchBox = new HBox();
        searchBox.getStyleClass().add("input-widget");
        TextArea searchBar = new TextArea();
        searchBar.getStyleClass().add("text-area");
        searchBar.setMaxSize(245, 5);
        searchBar.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER && e.isControlDown()) {
                if (searchBar.getText().length() == 0) {
                    controller.setSortingStrategy(
                            ((ComboBox<SortingStrategy>) strategies.getChildren()
                                    .get(0)).getValue());
                    sortMessages();
                } else {
                    controller.setSortingStrategy(searchBar.getText());
                    sortMessages();
                }
            }
        });
        Button s = new Button("Search");
        s.setOnAction(e -> {
            if (searchBar.getText().length() == 0) {
                controller.setSortingStrategy(
                        ((ComboBox<SortingStrategy>) strategies.getChildren().get(0)).getValue());
                sortMessages();
            } else {
                controller.setSortingStrategy(searchBar.getText());
                sortMessages();
            }
        });
        searchBox.getChildren().addAll(searchBar, s);
        return searchBox;
    }

    /**
     * Create the strategy selector.
     *
     * @return
     */
    public HBox createStrategySelector() {
        HBox strategies = new HBox();

        ComboBox<SortingStrategy> sortingStrategies = new ComboBox<>();
        sortingStrategies.getStyleClass().add("combo-box");
        sortingStrategies.getItems().addAll(controller.getAllSortingStrategy());
        sortingStrategies.getSelectionModel().selectFirst();
        sortingStrategies.setOnAction(event -> {
            SortingStrategy selected = sortingStrategies.getValue();
            if (selected != null) {
                controller.setSortingStrategy(selected);
                sortMessages();
            }
        });

        ComboBox<ScoringStrategy> scoringStrategies = new ComboBox<>();
        scoringStrategies.getStyleClass().add("combo-box");
        scoringStrategies.getItems().addAll(controller.getAllScoringStrategy());
        scoringStrategies.getSelectionModel().selectFirst();
        scoringStrategies.setOnAction(event -> {
            ScoringStrategy selected = scoringStrategies.getValue();
            if (selected != null) {
                controller.setScoringStrategy(selected);
                sortMessages();
            }
        });

        strategies.getChildren().addAll(sortingStrategies, scoringStrategies);
        return strategies;
    }

    void setMessageList(final List<MessageData> messagesData, final User user) {
        Node u = root.getChildren().get(0);
        ScrollPane scroll = (ScrollPane) u;
        VBox userBox = (VBox) scroll.getContent();
        Label userID = (Label) userBox.getChildren().get(0);
        if (userID.getText().equals(user.getId())) {
            VBox userMsg = (VBox) userBox.getChildren().get(3);
            userMsg.getChildren().clear();
            for (MessageData m : messagesData) {
                Message mess = controller.getMessageById(m.getMessageId());
                userMsg.getChildren().add(createMessageWidget(mess, m, user));
            }
        }
    }

    private VBox createMessageWidget(final Message m, final MessageData d, final User user) {
        VBox msgBox = new VBox();

        HBox authorButtonBox = new HBox();
        HBox authorBox = new HBox();
        HBox buttonBox = new HBox();

        final Label labelAuthor = new Label("@" + m.getIdUser());
        labelAuthor.getStyleClass().add("author");
        authorBox.getChildren().add(labelAuthor);

        String bookmarkText;
        boolean bookmarked = d.isBookmarked();
        if (bookmarked) {
            bookmarkText = "⭐";
        } else {
            bookmarkText = "Bookmark";
        }
        Button bookButton = new Button(bookmarkText);
        bookButton.getStyleClass().add("bookmark");
        bookButton.setOnAction(e -> {
            if (bookButton.getText().equals("Bookmark")) {
                controller.bookmark(true, d, user);
                bookButton.setText("⭐");
            } else {
                controller.bookmark(false, d, user);
                bookButton.setText("Bookmark");
            }
        });
        buttonBox.getChildren().add(bookButton);

        if (m.getIdUser().equals(user.getId())) {
            Button deleteButton = new Button("x");
            deleteButton.getStyleClass().add("delete");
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
        label.getStyleClass().add("content");
        msgBox.getChildren().add(label);


        Date da = m.getDate();
        SimpleDateFormat format = new SimpleDateFormat("dd-MM-yyyy");
        String dateformat = format.format(da);

        final Label date = new Label(dateformat);
        date.getStyleClass().add("date");
        msgBox.getChildren().add(date);

        final Label score = new Label("Score : " + d.getScore());
        score.getStyleClass().add("score");
        msgBox.getChildren().add(score);

        msgBox.getStyleClass().add("message-box");
        return msgBox;
    }

    private Pane createInputWidget(final User u) {
        final Pane input = new HBox();
        input.getStyleClass().add("input-widget");
        TextArea t = new TextArea();
        t.getStyleClass().add("text-area");
        t.setMaxSize(lenghtwrite, widthwrite);
        t.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER && e.isControlDown()) {
                controller.publish(t.getText(), u);
                t.clear();
            }
        });
        Button s = new Button("Publish");
        s.getStyleClass().add("button");
        s.setOnAction(e -> {
            controller.publish(t.getText(), u);
            t.clear();
        });
        input.getChildren().addAll(t, s);
        return input;
    }

    private void sortMessages() {
        User u = controller.getUserFromSession();
        List<MessageData> md = controller.computeScore(u, controller.getScoringStrategy());
        setMessageList(controller.sortMessage(u, controller.getSortingStrategy(), md), u);
    }

    @Override
    public void update(final Observable o, final Object arg) {
        sortMessages();
    }
}
