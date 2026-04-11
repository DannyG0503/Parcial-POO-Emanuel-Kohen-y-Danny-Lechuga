/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package core;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author dglechuga
 */
public abstract class Publication {

    protected int id;
    protected ArrayList<User> author;
    protected LocalDate publicationDate;
    protected String descriptiveText;
    protected ArrayList<Reaction> reactions;
    protected ArrayList<Comment> comments;

    public Publication(int id, User author, LocalDate publicationDate, String descriptiveText) {
        this.id = id;
        this.author = author;
        this.publicationDate = publicationDate;
        this.descriptiveText = descriptiveText;
        this.reactions = new ArrayList<>();
        this.comments = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public ArrayList<User> getAuthor() {
        return author;
    }

    public void setAuthor(ArrayList<User> author) {
        this.author = author;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    public String getDescriptiveText() {
        return descriptiveText;
    }

    public void setDescriptiveText(String descriptiveText) {
        this.descriptiveText = descriptiveText;
    }

    public ArrayList<Reaction> getReactions() {
        return reactions;
    }

    public void setReactions(ArrayList<Reaction> reactions) {
        this.reactions = reactions;
    }

    public ArrayList<Comment> getComments() {
        return comments;
    }

    public void setComments(ArrayList<Comment> comments) {
        this.comments = comments;
    }
    
}
