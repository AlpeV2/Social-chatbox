package fr.univ_lyon1.info.m1.microblog.model;

import java.util.HashSet;
import java.util.Set;

/**
 * Piece of data associated to a message for a particular user.
 */
public class MessageData {

    private String userId;
    private Message message;

    /**
     * Constructor for MessageData.
     */
    public MessageData(final Message message, final String userId, final boolean isBookm, final int s) {
        this.userId = userId;
        this.message = message;
        this.isBookmarked = isBookm;
        this.score = s;
    }

    /**
     * Constructor for MessageData.
     */
    public MessageData(final Message message, final String userId) {
        this.userId = userId;
        this.message = message;
    }

    /**
     * Represents the data associated with a message.
     */
    private boolean isBookmarked = false;

    /**
     * Represents the score of the message.
     */
    private int score = -1;

    /**
     * Represents the words.
     */
    private Set<String> words = new HashSet<>();

    /**
     * Returns the set of words associated with the message.
     *
     * @return the set of words
     */
    public Set<String> getWords() {
        return words;
    }

    /**
     * Sets the set of words associated with the message.
     *
     * @param word the set of words
     */
    public void setWords(final Set<String> word) {
        this.words = word;
    }

    /**
     * Returns the score of the message.
     *
     * @return the score
     */
    public int getScore() {
        return score;
    }

    /**
     * Sets the score of the message.
     *
     * @param scores the score
     */
    public void setScore(final int scores) {
        this.score = scores;
    }

    /**
     * Returns whether the message is bookmarked or not.
     *
     * @return true if the message is bookmarked, false otherwise
     */
    public boolean isBookmarked() {
        return isBookmarked;
    }

    /**
     * Sets whether the message is bookmarked or not.
     *
     * @param bookmarked true if the message is bookmarked, false otherwise
     */
    public void setBookmarked(final boolean bookmarked) {
        this.isBookmarked = bookmarked;
    }

    /**
     * Compare two Messages metadata. Suitable for sorting.
     *
     * @param rightData the message
     * @return the result of compare
     */
    public int compare(final MessageData rightData) {
        int scoreLeft = getScore();
        int scoreRight = rightData.getScore();
        if (this.isBookmarked() == rightData.isBookmarked()) {
            if (scoreLeft < scoreRight) {
                return -1;
            } else if (scoreLeft == scoreRight) {
                return 0;
            } else if (scoreLeft > scoreRight) {
                return 1;
            }
        } else if (this.isBookmarked() && !rightData.isBookmarked()) {
            return 1;
        } else {
            return -1;
        }
        throw new AssertionError("Case not covered in comparision");
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(final String userId) {
        this.userId = userId;
    }

    public Message getMessage() {
        return message;
    }

    public void setMessage(final Message message) {
        this.message = message;
    }
}
