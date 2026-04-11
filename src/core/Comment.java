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
public class Comment {

    private ArrayList<User> author;
    private String text;
    private LocalDate date;
    private ArrayList<User> publication;
    private ArrayList<User> responses;

    public Comment(ArrayList<User> author, String text, LocalDate date, ArrayList<User> publication, ArrayList<User> responses) {
        this.author = author;
        this.text = text;
        this.date = date;
        this.publication = publication;
        this.responses = responses;
    }

}
