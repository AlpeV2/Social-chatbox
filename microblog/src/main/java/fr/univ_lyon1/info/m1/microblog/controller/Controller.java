package fr.univ_lyon1.info.m1.microblog.controller;

import fr.univ_lyon1.info.m1.microblog.model.Message;
import fr.univ_lyon1.info.m1.microblog.model.MessageData;
import fr.univ_lyon1.info.m1.microblog.model.User;
import fr.univ_lyon1.info.m1.microblog.model.Y;

public class Controller {
    private Y model;

    public Controller(Y y){
        this.model = y;
    }

    public void publish(String content,final User u){
        model.add(new Message(content),u);
    }

    public void bookmark(final boolean bookmarked, MessageData d) {
        d.setBookmarked(bookmarked);
    }
}
