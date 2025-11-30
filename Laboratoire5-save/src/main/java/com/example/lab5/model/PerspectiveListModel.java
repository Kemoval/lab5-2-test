package com.example.lab5.model;

import com.example.lab5.view.Observer;

import java.util.ArrayList;
import java.util.List;

/*
 Modèle contenant la liste de toutes les perspectives
Utilisé par MainView pour gérer l'ensemble des perspectives
 */
public class PerspectiveListModel implements Subject, java.io.Serializable {
    private List<PerspectiveModel> perspectives;
    private List<Observer> observers;

    public PerspectiveListModel(List<PerspectiveModel> perspectives) {
        this.perspectives = perspectives;
        this.observers = new ArrayList<>();
    }


    public void addPerspective(PerspectiveModel perspective) {
        perspectives.add(perspective);
        notifyObservers();
    }

    public void removePerspective(PerspectiveModel perspective) {
        perspectives.remove(perspective);
        notifyObservers();
    }

    /*
    Efface toutes les perspectives
     */
    public void clear() {
        perspectives.clear();
        notifyObservers();
    }

    public List<PerspectiveModel> getPerspectives() {
        return perspectives;
    }

    public PerspectiveModel getPerspectiveFromObject(PerspectiveModel perspective) {
        return perspectives.stream()
                .filter(p -> p.equals(perspective))
                .findFirst()
                .orElse(null);
    }

    public int size() {
        return perspectives.size();
    }

    // Patron Observer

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