package com.example.lab5.model;

import com.example.lab5.view.Observer;

import java.util.EmptyStackException;
import java.util.Stack;

public class MementoCaretaker {
    PerspectiveModel perspectiveOriginator;
    Stack<Memento> history;

    public MementoCaretaker(PerspectiveModel perspectiveOriginator){
        this.perspectiveOriginator = perspectiveOriginator;
        history = new Stack<>();

    }

    public void save(){
        Memento perspectiveSaved =  perspectiveOriginator.saveMemento();
        System.out.println(perspectiveSaved);
        history.push(perspectiveSaved);
    }

    public void restore(){
        try{
            Memento objectToRestore = history.pop();
            perspectiveOriginator.restoreFromMemento(objectToRestore);
        } catch (EmptyStackException ese){
            System.out.println(ese.getMessage());
        }
    }
}
