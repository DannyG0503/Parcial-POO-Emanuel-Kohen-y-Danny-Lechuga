/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package core;

import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 *
 * @author dglechuga
 */
public class Image extends Publication {

    private int resolution;
    private String filePath;

    public Image(int id, User author, LocalDate publicationDate, String descriptiveText, int resolution, int filePath) {
        super(id, author, publicationDate, descriptiveText);
        this.resolution = resolution;
        this.filePath = filePath;
    }

        

    

    public int getResolution() {
        return resolution;
    }

    public String getFilePath() {
        return filePath;
    }

    public int getId() {
        return id;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public String getDescriptiveText() {
        return descriptiveText;
    }

}
