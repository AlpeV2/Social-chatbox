package fr.univ_lyon1.info.m1.microblog.view;

import fr.univ_lyon1.info.m1.microblog.controller.AuthentificationController;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.SQLException;

/**
 * Represents the authenticator for the view.
 */
public class AuthentificationView {

    private VBox root;
    private TextArea textLogInIdUser;
    private PasswordField textLogInPassword;
    private TextArea textSignInIdUser;
    private PasswordField textSignInPassword;
    private AuthentificationController controller;
    private Stage stage;
    private int width;
    private int height;

    /**
     * The constructor for the class.
     *
     * @param s
     * @param auth
     * @param width
     * @param height
     * @throws SQLException
     */
    public AuthentificationView(final Stage s, final AuthentificationController auth,
                                final int width, final int height) throws SQLException {
        this.stage = s;
        this.width = width;
        this.height = height;
        stage.setTitle("Authentification");
        controller = auth;
        root = new VBox(10);
        root.getStyleClass().add("root");

        HBox split = new HBox();
        split.getStyleClass().add("split-box");
        split.getChildren().add(createSignInInput());
        split.getChildren().add(createLogInInput());
        //split.setAlignment(Pos.CENTER);

        root.getChildren().add(split);

        // Everything's ready: add it to the scene and display it
        final Scene scene = new Scene(root, width, height);
        scene.getStylesheets().add("file:src/main/resources/authentification.css");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * Create input for the sign in.
     *
     * @return VBox
     */
    public VBox createSignInInput() {
        VBox signInBox = new VBox();
        signInBox.getStyleClass().add("signIn-box");

        Label signInLabel = new Label("Sign in:");
        signInLabel.getStyleClass().add("split-label");
        signInBox.getChildren().add(signInLabel);

        HBox boxIdUser = new HBox();
        Label labelIdUser = new Label("Name: ");
        textSignInIdUser = new TextArea();
        textSignInIdUser.setMaxSize(150, 20);
        textSignInIdUser.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER && e.isControlDown()) {
                trySignIn(textSignInIdUser.getText(), textSignInPassword.getText());
                textSignInPassword.clear();
                textSignInIdUser.clear();
            }
        });
        boxIdUser.getChildren().addAll(labelIdUser, textSignInIdUser);

        HBox boxPassword = new HBox();
        Label labelPassword = new Label("Password: ");
        textSignInPassword = new PasswordField();
        textSignInPassword.setMaxSize(150, 20);
        textSignInPassword.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER && e.isControlDown()) {
                trySignIn(textSignInIdUser.getText(), textSignInPassword.getText());
                textSignInPassword.clear();
                textSignInIdUser.clear();
            }
        });
        boxPassword.getChildren().addAll(labelPassword, textSignInPassword);

        signInBox.getChildren().addAll(boxIdUser, boxPassword);

        Button buttonConnect = new Button("Sign in");
        buttonConnect.setOnAction(
                e -> trySignIn(textSignInIdUser.getText(), textSignInPassword.getText()));
        signInBox.getChildren().add(buttonConnect);

        return signInBox;
    }

    /**
     * Create input for the login.
     *
     * @return VBox
     */
    public VBox createLogInInput() {
        VBox logInBox = new VBox();
        logInBox.getStyleClass().add("logIn-box");

        Label logInLabel = new Label("Log in:");
        logInLabel.getStyleClass().add("split-label");
        logInBox.getChildren().add(logInLabel);

        HBox boxIdUser = new HBox();
        Label labelIdUser = new Label("Name: ");
        textLogInIdUser = new TextArea();
        textLogInIdUser.setMaxSize(150, 20);
        textLogInIdUser.setText("bar"); // a enlever
        textLogInIdUser.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER && e.isControlDown()) {
                tryLogIn(textLogInIdUser.getText(), textLogInPassword.getText());
                textLogInPassword.clear();
                textLogInIdUser.clear();
            }
        });
        boxIdUser.getChildren().addAll(labelIdUser, textLogInIdUser);

        HBox boxPassword = new HBox();
        Label labelPassword = new Label("Password: ");
        textLogInPassword = new PasswordField();
        textLogInPassword.setMaxSize(150, 20);
        textLogInPassword.setText("password"); // a enlever
        textLogInPassword.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER && e.isControlDown()) {
                tryLogIn(textLogInIdUser.getText(), textLogInPassword.getText());
                textLogInPassword.clear();
                textLogInIdUser.clear();
            }
        });
        boxPassword.getChildren().addAll(labelPassword, textLogInPassword);

        logInBox.getChildren().addAll(boxIdUser, boxPassword);

        Button buttonConnect = new Button("Log in");
        buttonConnect.setOnAction(
                e -> tryLogIn(textLogInIdUser.getText(), textLogInPassword.getText()));
        logInBox.getChildren().add(buttonConnect);

        return logInBox;
    }

    /**
     * Try login the user.
     *
     * @param idUser
     * @param password
     */
    public void tryLogIn(final String idUser, final String password) {
        controller.tryLogIn(idUser, password, stage, height);
    }

    /**
     * Try to sign in the user.
     *
     * @param idUser
     * @param password
     */
    public void trySignIn(final String idUser, final String password) {
        controller.trySignIn(idUser, password, stage, height);
    }
}
