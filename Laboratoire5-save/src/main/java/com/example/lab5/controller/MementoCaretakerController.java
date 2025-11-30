package com.example.lab5.controller;

import com.example.lab5.model.MementoCaretaker;
import com.example.lab5.model.PerspectiveModel;

public class MementoCaretakerController {
    MementoCaretaker mementoCaretaker;

    public MementoCaretakerController(MementoCaretaker mementoCaretaker){
        this.mementoCaretaker = mementoCaretaker;
    }

    public void saveMemento(){
        mementoCaretaker.save();
    }

    public void restoreMemento(){
        mementoCaretaker.restore();
    }
}
