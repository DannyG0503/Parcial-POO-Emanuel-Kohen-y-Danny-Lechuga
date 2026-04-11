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
public class Video extends Publication {

    private int duration;
    private int resolution;
    private int filePath;

    public Video(int id, User author, LocalDate publicationDate, String descriptiveText, int duration, int resolution, int filePath) {
        super(id, author, publicationDate, descriptiveText);
        this.duration = duration;
        this.resolution = resolution;
        this.filePath = filePath;
    }

    public int getDuration() {
        return duration;
    }

    public int getResolution() {
        return resolution;
    }

    public int getFilePath() {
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
