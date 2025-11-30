package com.example.lab5.model;

public class Memento {
    private double offsetX;
    private double offsetY;
    private double scale;
    private ImageModel imageModel;

    public Memento(double offsetX, double offsetY, double scale, ImageModel imageModel){
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.scale = scale;
        this.imageModel = imageModel;
    }

    public double getOffsetX() {
        return offsetX;
    }

    public double getOffsetY(){
        return offsetY;
    }

    public double getScale(){
        return scale;
    }

    public ImageModel getImageModel() {
        return imageModel;
    }
}
