package fr.univ_lyon1.info.m1.microblog.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import fr.univ_lyon1.info.m1.microblog.model.User;

/**
 * The DAO for User.
 */
public class UserSQL {

    /**
     * Default constructor for UserSQL.
     */
    public UserSQL() {
        try (Connection conn = this.connect(); Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS user ("
                    + "idUser TEXT PRIMARY KEY"
                    + ");";
            stmt.execute(sql);
        } catch (SQLException e) {
            System.out.println("Erreur lors de la création de la table : " + e.getMessage());
        }
    }

    /**
     * Connect with the database.
     *
     * @return the Connection
     */
    private Connection connect() {
        String url = "jdbc:sqlite:src/main/resources/database.db";
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(url);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return connection;
    }

    /**
     * Add a user to the database (if not exists).
     *
     * @param id the id of the user
     */
    public void createUser(final String id) {
        String verifSql = "SELECT idUser FROM user WHERE idUser = ?";
        String insertSql = "INSERT INTO user (idUser) VALUES(?)";
        try (Connection conn = this.connect();
             PreparedStatement checkStmt = conn.prepareStatement(verifSql);
             PreparedStatement insertStmt = conn.prepareStatement(insertSql)) {
            checkStmt.setString(1, id);
            ResultSet rs = checkStmt.executeQuery();
            if (rs.next()) {
                return;
            }
            insertStmt.setString(1, id);
            insertStmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Erreur lors de la création de l'utilisateur : " + e.getMessage());
        }
    }

    /**
     * Get on user from his id.
     *
     * @param id the id of the user
     * @return the user
     */
    public User getUserById(final String id) {
        String sql = "SELECT idUser FROM user WHERE idUser = ?";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return new User(rs.getString("idUser"));
            } else {
                return null;
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la récupération de l'utilisateur : "
                    + e.getMessage());
            return null;
        }
    }

    /**
     * Get all users from the database.
     *
     * @return all the users
     */
    public ArrayList<User> getAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        String sql = "SELECT idUser FROM user";
        try (Connection conn = this.connect();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                users.add(new User(rs.getString("idUser")));
            }
        } catch (SQLException e) {
            System.out.println("Erreur lors de la récupération des utilisateurs : "
                    + e.getMessage());
        }
        return users;
    }


}
