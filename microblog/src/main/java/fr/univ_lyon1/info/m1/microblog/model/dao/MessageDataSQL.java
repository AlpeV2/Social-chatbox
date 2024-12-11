package fr.univ_lyon1.info.m1.microblog.model.dao;

import fr.univ_lyon1.info.m1.microblog.model.MessageData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.PreparedStatement;

import java.util.List;
import java.util.ArrayList;
import java.util.Optional;

/**
 * The DAO for MessageData.
 */
public class MessageDataSQL {

    /**
     * Default constructor for MessageDataSQL.
     */
    public MessageDataSQL() {
        try (Connection conn = this.connect(); Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS messageData ("
                    + "idUser TEXT NOT NULL, "
                    + "idMessage INTEGER, "
                    + "isBookmarked BOOLEAN, "
                    + "PRIMARY KEY (idUser, idMessage)"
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
     * Create a messageData in the database.
     *
     * @param messageId the id of the Message
     * @param userId    the id of the User
     */
    public void createMessageData(final int messageId, final String userId) {
        String sql = "INSERT INTO messageData (idUser, idMessage, isBookmarked) "
                + "VALUES(?, ?, ?)";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userId);
            pstmt.setInt(2, messageId);
            pstmt.setBoolean(3, false);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Delete the messageData on database.
     * @param id
     */
    public void deleteMessageData(final int id) {
        String sql = "DELETE FROM messageData WHERE idMessage = ?";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Create the messageData for the new user.
     * @param id
     * @param listIdMessage
     */
    public void createMessageDataForNewUser(final String id,
                                            final ArrayList<Integer> listIdMessage) {
        String sql = "INSERT INTO messageData (idUser, idMessage, isBookmarked) "
                + "VALUES(?, ?, ?)";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (int i : listIdMessage) {
                pstmt.setString(1, id);
                pstmt.setInt(2, i);
                pstmt.setBoolean(3, false);
                pstmt.executeUpdate();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }


    /**
     * Get all MessageData for one user.
     *
     * @param id the id of the User
     * @return all the MessageData for the User id
     */
    public List<MessageData> getMessageDataForUser(final String id) throws SQLException {
        List<MessageData> userMessages = new ArrayList<>();
        String sql = "SELECT idUser, idMessage, isBookmarked FROM "
                + "messageData WHERE idUser = ?";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                if (rs.getInt("idMessage") != 0 && rs.getString("idUser") != null) {
                    userMessages.add(new MessageData(
                            rs.getInt("idMessage"),
                            rs.getString("idUser"),
                            rs.getBoolean("isBookmarked"))
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return userMessages;
    }

    /**
     * Get one MessageData.
     *
     * @param userId    the id of the User
     * @param messageId the id of the Message
     * @return the MessageData
     */
    public Optional<MessageData> getOneMessageData(final int messageId,
                                                   final String userId) {
        String sql = "SELECT idUser, idMessage, isBookmarked FROM messageData "
                + "WHERE idUser = ? AND idMessage = ?";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, userId);
            pstmt.setInt(2, messageId);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                MessageData messageData = new MessageData(
                        rs.getInt("idMessage"),
                        rs.getString("idUser"),
                        rs.getBoolean("isBookmarked")
                );
                return Optional.of(messageData);
            } else {
                return Optional.empty();
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return Optional.empty();
        }
    }

    /**
     * Change bookmarked for a MessageData.
     *
     * @param md         the id of the User
     * @param bookmarked the boolean to set
     */
    public void setBookmarked(final MessageData md, final boolean bookmarked) {
        String sql = "UPDATE messageData SET isBookmarked = ? WHERE idUser = ? AND idMessage = ?";

        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setBoolean(1, bookmarked);
            pstmt.setString(2, md.getUserId());
            pstmt.setInt(3, md.getMessageId());
            int rs = pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Delete the MessageData for the user.
     * @param id
     */
    public void deleteMessageDataUser(final String id) {
        String sql = "DELETE FROM messageData WHERE idUser = ?";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    /**
     * Delete the MessageData for the users.
     * @param id
     */
    public void deleteMessageDataUsers(final int id) {
        String sql = "DELETE FROM messageData WHERE idMessage = ?";
        try (Connection conn = this.connect();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }



}
