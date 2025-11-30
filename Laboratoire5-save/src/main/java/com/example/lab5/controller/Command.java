package com.example.lab5.controller;

/*
 Interface Command pour le patron Command
 Permet d'encapsuler une action et de la défaire (undo)
 */
public interface Command {

    void execute();

    void undo();

    String getDescription();
}