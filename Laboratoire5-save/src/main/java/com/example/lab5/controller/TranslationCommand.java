package com.example.lab5.controller;

import com.example.lab5.model.PerspectiveModel;

/*
Commande concrète pour l'opération de translation (déplacement)
Stocke l'état précédent pour permettre le undo
 */
public class TranslationCommand implements Command {
    private PerspectiveModel perspective;
    private double deltaX;
    private double deltaY;
    private double previousOffsetX;
    private double previousOffsetY;

    public TranslationCommand(PerspectiveModel perspective, double deltaX, double deltaY) {
        this.perspective = perspective;
        this.deltaX = deltaX;
        this.deltaY = deltaY;
        this.previousOffsetX = perspective.getOffsetX();
        this.previousOffsetY = perspective.getOffsetY();
    }

    @Override
    public void execute() {
        perspective.setOffsetX(previousOffsetX + deltaX);
        perspective.setOffsetY(previousOffsetY + deltaY);
    }

    @Override
    public void undo() {
        perspective.setOffsetX(previousOffsetX);
        perspective.setOffsetY(previousOffsetY);
    }

    @Override
    public String getDescription() {
        return "Translation (dx=" + String.format("%.1f", deltaX) + ", dy=" + String.format("%.1f", deltaY) + ")";
    }
}