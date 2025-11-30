package com.example.lab5.model;

import com.example.lab5.view.Observer;
import com.example.lab5.view.PerspectiveView;

import java.util.ArrayList;
import java.util.List;

/*
Modèle représentant une perspective sur une image
Contient les paramètres de transformation: offset (translation) et scale (zoom)
Implémente Subject pour le patron Observer
 */
public class PerspectiveModel implements Subject, java.io.Serializable {
    private double offsetX;
    private double offsetY;
    private double scale;
    private ImageModel imageModel;
    private transient List<Observer> observers;

    public PerspectiveModel(){
        offsetX = 0.0;
        offsetY = 0.0;
        scale = 0.0;
        imageModel = null;
        this.observers = new ArrayList<>();
    }

    public PerspectiveModel(double offsetX, double offsetY, double scale, ImageModel imageModel) {
        this.offsetX = offsetX;
        this.offsetY = offsetY;
        this.scale = scale;
        this.imageModel = imageModel;
        this.observers = new ArrayList<>();
    }

    public PerspectiveModel(double offsetX, double offsetY, ImageModel imageModel) {
        this(offsetX, offsetY, 1.0, imageModel);
    }

    public double getOffsetX() {
        return offsetX;
    }

    public double getOffsetY() {
        return offsetY;
    }

    public double getScale() {
        return scale;
    }

    public ImageModel getImageModel() {
        return imageModel;
    }

    public void setOffsetX(double offsetX) {
        this.offsetX = offsetX;
        notifyObservers();
    }

    public void setOffsetY(double offsetY) {
        this.offsetY = offsetY;
        notifyObservers();
    }

    public void setScale(double scale) {
        this.scale = scale;
        notifyObservers();
    }

    public void setImageModel(ImageModel imageModel){
        this.imageModel = imageModel;
    }

    public void applyTranslation(double deltaX, double deltaY) {
        this.offsetX += deltaX;
        this.offsetY += deltaY;
        notifyObservers();
    }

    public void applyZoom(double factor) {
        this.scale *= factor;
        notifyObservers();
    }

    // Application du patron memento
    public Memento saveMemento(){
        return new Memento(offsetX, offsetY, scale, imageModel);
    }

    public void restoreFromMemento(Memento perspectiveMemento){
        System.out.println("perspective" + Integer.toHexString(this.hashCode()));
        this.offsetX = perspectiveMemento.getOffsetX();
        this.offsetY = perspectiveMemento.getOffsetY();
        this.scale = perspectiveMemento.getScale();
        this.imageModel = perspectiveMemento.getImageModel();
        notifyObservers();
    }

    @Override
    public void attachObserver(Observer observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void detachObserver(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update();
        }
    }
}
