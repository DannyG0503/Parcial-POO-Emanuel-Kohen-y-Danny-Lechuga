/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package core;

import java.util.ArrayList;

/**
 *
 * @author dglechuga
 */
public class ConnectUs {

    private ArrayList<User> users;
    private ArrayList<Publication> publications;

    public ConnectUs(ArrayList<User> users, ArrayList<Publication> publications) {
        this.users = users;
        this.publications = publications;
    }

    public boolean addUser(User user) {
        return users.add(user);
    }

    public boolean addPublication(Publication publication) {
        return publications.add(publication);
    }

    public User getUser(String username) {
        for (User u : users) {
            if (U.getUsername().equals(username)) return u{
                
            }
            {

            }
            {
            }
            return null;
        }
    

    

    public Publication getPublication(int id){
        return p{
        for (Publication p : publications) {
            if (p.getId() = id) return p{
                
            }
            
                return null;
            }

        }
    }
}
