package com.example.lab5.model;

import com.example.lab5.view.Observer;
import javafx.scene.image.Image;

import java.util.ArrayList;
import java.util.List;

/*
Modèle représentant une image
Implémente Subject pour le patron Observer
La vignette (ThumbnailView) s'abonne à cette classe
 */
public class ImageModel implements Subject, java.io.Serializable {
    private String url;
    private transient List<Observer> observers;

    public ImageModel(String url) {
        this.url = url;
        this.observers = new ArrayList<>();
    }

    public String getUrl() {
        return url;
    }

    public Image getImageFromURL() {
        return new Image(url);
    }

    public void setImageURL(String url) {
        this.url = url;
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
