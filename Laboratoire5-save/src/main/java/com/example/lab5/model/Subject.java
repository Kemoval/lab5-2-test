package com.example.lab5.model;

import com.example.lab5.view.Observer;

public interface Subject {
    public void attachObserver(Observer observer);
    public void detachObserver(Observer observer);
    public void notifyObservers();
}
