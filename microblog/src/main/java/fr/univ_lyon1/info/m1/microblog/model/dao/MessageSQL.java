package fr.univ_lyon1.info.m1.microblog.model.dao;

import fr.univ_lyon1.info.m1.microblog.model.Message;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Date;

import java.util.ArrayList;


/**
 * The DAO for Message.
 */
public class MessageSQL {

    /**
     * Default constructor for MessageSQL.
     */
    public MessageSQL() {
        try (Connection conn = this.connect(); Statement stmt = conn.createStatement()) {
            String sql =
                    "CREATE TABLE IF NOT EXISTS message (" + "idMessage INTEGER PRIMARY KEY, "
                            + "content TEXT NOT NULL, " + "idUser TEXT NOT NULL, "
                            + "date DATE NOT NULL" + ");";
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
     * Add a message in the database.
     *
     * @param content the content of the message.
     * @param user    the user id that publish the message.
     */
    public Message createMessage(final String content, final String user) {
        String sql = "INSERT INTO message (content, idUser, date, idMessage) VALUES(?, ?, ?, ?)";
        Message message = new Message(content, user, this.getNextId());
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, content);
            pstmt.setString(2, user);
            java.util.Date dateJava = message.getDate();
            Date dateSQL = new java.sql.Date(dateJava.getTime());
            pstmt.setDate(3, dateSQL);
            pstmt.setInt(4, message.getIdMessage());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return message;
    }

    /**
     * Delete the message on the database.
     *
     * @param id
     */
    public void deleteMessage(final int id) {
        String sql = "DELETE FROM message WHERE idMessage = ?";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }

    /**
     * Delete the message on the database.
     *
     * @param id
     */
    public void deleteMessageByIdUser(final String id) {
        String sql = "DELETE FROM message WHERE idUser = ?";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

    }


    /**
     * Get the next id available in the database.
     *
     * @return the next id available in the database
     */
    public int getNextId() {
        String sql = "SELECT MAX(idMessage) AS maxId FROM message";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Integer maxId = (Integer) rs.getObject("maxId");
                if (maxId != null) {
                    return maxId + 1;
                }
            }
            return 1;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return 0;
        }
    }

    /**
     * Get all the Messages in the database.
     *
     * @return all the Messages
     */
    public ArrayList<Message> getAllMessages() {
        ArrayList<Message> messages = new ArrayList<>();
        String sql = "SELECT content, idUser, date, idMessage FROM message";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                if (rs.getString("idUser") != null && rs.getInt("idMessage") != 0) {
                    java.sql.Date dateSQL = rs.getDate("date");
                    java.util.Date dateJava = new java.util.Date(dateSQL.getTime());
                    messages.add(
                            new Message(rs.getString("content"), rs.getString("idUser"), dateJava,
                                    rs.getInt("idMessage")));
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return messages;
    }

    /**
     * Get all message Id on the database.
     *
     * @return the list of id
     */
    public ArrayList<Integer> getAllMessagesId() {
        ArrayList<Integer> messages = new ArrayList<>();
        String sql = "SELECT idMessage FROM message";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                messages.add(rs.getInt("idMessage"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return messages;
    }

    /**
     * Get a message from the database.
     *
     * @param id the id of the message
     * @return the message
     */
    public Message getMessageById(final int id) {
        String sql = "SELECT * FROM message WHERE idMessage=?";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                java.sql.Date dateSQL = rs.getDate("date");
                java.util.Date dateJava = new java.util.Date(dateSQL.getTime());
                return new Message(rs.getString("content"), rs.getString("idUser"), dateJava,
                        rs.getInt("idMessage"));
            }
            return null;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    /**
     * Return the idMessage by the user only for the test.
     *
     * @param idUser
     * @return
     */
    public int getIdMessageIdByUser(final String idUser) {
        String sql = "SELECT idMessage FROM message WHERE idUser=?";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idUser);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("idMessage");
            }
            return -1;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return -1;
        }
    }


    /**
     * Get all message Id on the database for one id user only for the test.
     *
     * @return the list of id
     */
    public ArrayList<Integer> getAllMessagesIdByIdUser(final String idUser) {
        ArrayList<Integer> messages = new ArrayList<>();
        String sql = "SELECT idMessage FROM message WHERE idUser=?";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, idUser); // Passer le paramètre idUser dans la requête
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                messages.add(rs.getInt("idMessage"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return messages;
    }

}
