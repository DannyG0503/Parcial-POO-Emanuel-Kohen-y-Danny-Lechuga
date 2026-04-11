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
public class User {

    private ConnectUs net;
    private String usurname;
    private String fullname;
    private String email;
    private LocalDate Date;
    private ArrayList<User> followers;
    private ArrayList<User> following;
    private ArrayList<Publication> publications;
    private ArrayList<Comment> comments;
    private ArrayList<Reaction> reactions;

    public User(ConnectUs net, String username, String fullname, String email, LocalDate Date) {
        this.net = net;
        this.usurname = usurname;
        this.fullname = fullname;
        this.email = email;
        this.Date = Date;
        this.followers = new ArrayList<>();
        this.following = new ArrayList<>();
        this.publications = new ArrayList<>();
        this.comments = new ArrayList<>();
        this.reactions = new ArrayList<>();
    }

    
    public ConnectUs getNet() {
        return net;
    }

    public void setNet(ConnectUs net) {
        this.net = net;
    }

    public String getUsurname() {
        return usurname;
    }

    public void setUsurname(String usurname) {
        this.usurname = usurname;
    }

    public String getFullname() {
        return fullname;
    }

    public void setFullname(String fullname) {
        this.fullname = fullname;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDate() {
        return Date;
    }

    public void setDate(LocalDate Date) {
        this.Date = Date;
    }

    public ArrayList<User> getFollowers() {
        return followers;
    }

    public void setFollowers(ArrayList<User> followers) {
        this.followers = followers;
    }


    public ArrayList<Publication> getPublications() {
        return publications;
    }

    public void setPublications(ArrayList<Publication> publications) {
        this.publications = publications;
    }

    public ArrayList<Comment> getComments() {
        return comments;
    }

    public void setComments(ArrayList<Comment> comments) {
        this.comments = comments;
    }

    public ArrayList<Reaction> getReactions() {
        return reactions;
    }

    public void setReactions(ArrayList<Reaction> reactions) {
        this.reactions = reactions;
    }
    
    
    

}
