package com.example.lab5.controller;

import com.example.lab5.model.PerspectiveModel;
import com.example.lab5.view.Observer;
import javafx.scene.image.Image;

import java.io.*;
import java.util.List;

/*
Contrôleur pour une perspective - Patron Command
 */

public class PerspectiveController {
    private PerspectiveModel perspective;
    private CommandManager commandManager;

    public PerspectiveController(PerspectiveModel perspective) {
        this.perspective = perspective;
        this.commandManager = CommandManager.getInstance();

        // Enregistrer la perspective dans le CommandManager

        this.commandManager.registerPerspective(perspective);
    }

    public void serializePerspective(String perspectiveName){
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(perspectiveName + ".ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOutputStream);
            out.writeObject(perspective);
            out.close();
            fileOutputStream.close();
            System.out.println("Serialized data in /tmp/" + perspectiveName + ".ser");
        } catch (IOException i){
            i.printStackTrace();
        }
    }

    public void deserializePerspective(String perspectiveName){
        PerspectiveModel deserializedPerspective = null;
        try {
            FileInputStream fileInputStream = new FileInputStream(perspectiveName + ".ser");
            ObjectInputStream objectInputStream = new ObjectInputStream(fileInputStream);
            deserializedPerspective = (PerspectiveModel) objectInputStream.readObject();
            objectInputStream.close();
            fileInputStream.close();
        } catch (IOException ioe){
            ioe.printStackTrace();
        } catch (ClassNotFoundException cnfe){
            cnfe.printStackTrace();
            System.out.println("L'objet perspective n'a pas été trouvé!");
        }
        assert deserializedPerspective != null;
        perspective.setOffsetX(deserializedPerspective.getOffsetX());
        perspective.setOffsetY(deserializedPerspective.getOffsetY());
        perspective.setScale(deserializedPerspective.getScale());
        perspective.setImageModel(deserializedPerspective.getImageModel());
    }

    public Image getImageFromURL() {
        return perspective.getImageModel().getImageFromURL();
    }

    public double getOffsetX() {
        return perspective.getOffsetX();
    }

    public double getOffsetY() {
        return perspective.getOffsetY();
    }

    public double getScale() {
        return perspective.getScale();
    }

    public PerspectiveModel getPerspective() {
        return perspective;
    }


    public void translate(double deltaX, double deltaY) {
        Command command = new TranslationCommand(perspective, deltaX, deltaY);
        commandManager.executeCommand(command, perspective);
    }

    public void zoom(double factor) {
        Command command = new ZoomCommand(perspective, factor);
        commandManager.executeCommand(command, perspective);
    }

    /*
    Annule la dernière commande sur cette perspective
     */
    public void undo() {
        commandManager.undo(perspective);
    }

    /*
    Refait la dernière commande annulée sur cette perspective
     */
    public void redo() {
        commandManager.redo(perspective);
    }

    /*
    Vérifie si undo est possible
     */
    public boolean canUndo() {
        return commandManager.canUndo(perspective);
    }

    /*
    Vérifie si redo est possible
     */
    public boolean canRedo() {
        return commandManager.canRedo(perspective);
    }

    public void setOffsetX(double offsetX) {
        perspective.setOffsetX(offsetX);
    }

    public void setOffsetY(double offsetY) {
        perspective.setOffsetY(offsetY);
    }

    public void setScale(double scale) {
        perspective.setScale(scale);
    }

    public void setImageFromURL(String url) {
        perspective.getImageModel().setImageURL(url);
    }
}