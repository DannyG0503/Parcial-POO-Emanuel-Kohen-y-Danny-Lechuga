/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package core;

import java.time.LocalDate;

/**
 *
 * @author dglechuga
 */
public class Text extends Publication {

    public Text(int id, User autor , LocalDate publicationDate, String descriptiveText) {
        super(id, autor, publicationDate, descriptiveText);
    }

    public String getType() {
        return "text";
    }

}
