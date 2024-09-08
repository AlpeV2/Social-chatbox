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
    public Message(final String test) {

        this.content = test;
        date = new Date();
    }

    /**
     * Return the date.
     *
     * @return the date
     */
    public Date getDate() {
        return date;
    }
}
