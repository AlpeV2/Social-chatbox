package fr.univ_lyon1.info.m1.microblog.model;

import java.util.Date;

/**
 * Message and its own data.
 */
public class Message {
    /**
     * Represent the content of the message.
     */
    private String content;

    /**
     * Represent the date of the message.
     */
    private Date date;

    /**
     * Represent the id of the message.
     */
    private int idMessage;

    /**
     * Represent the id of the author.
     */
    private String idUser;

    /**
     * Get the content of the message.
     *
     * @return the content
     */
    public String getContent() {
        return content;
    }

    /**
     * Build a Message object from it's (String) content.
     *
     * @param test the content of the message
     */
    public Message(final String test, final String author, final int id) {
        this.content = test;
        this.idUser = author;
        this.idMessage = id;
        date = new Date();
    }

    /**
     * Build a Message object from it's content, date, id, author.
     *
     * @param test the content of the message
     */
    public Message(final String test, final String author, final Date d, final int id) {
        this.content = test;
        this.idUser = author;
        this.date = d;
        this.idMessage = id;
    }

    /**
     * Return the date.
     *
     * @return the date
     */
    public Date getDate() {
        return date;
    }

    public int getIdMessage() {
        return idMessage;
    }

    public String getIdUser() {
        return idUser;
    }

    public void setIdUser(final String idUser) {
        this.idUser = idUser;
    }

    public boolean bannedContent(String content) {
        String[] banneddWords = {"buzz", "lol"};
        for (String word : banneddWords) {
            if (content.toLowerCase().contains(word.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

}
