package com.example.lab5.controller;

import com.example.lab5.model.PerspectiveModel;

/*
Commande concrète pour l'opération de zoom
Stocke l'état précédent pour permettre le undo
 */
public class ZoomCommand implements Command {
    private PerspectiveModel perspective;
    private double zoomFactor;
    private double previousScale;

    public ZoomCommand(PerspectiveModel perspective, double zoomFactor) {
        this.perspective = perspective;
        this.zoomFactor = zoomFactor;
        this.previousScale = perspective.getScale();
    }

    @Override
    public void execute() {
        double newScale = previousScale * zoomFactor;
        // Limiter le zoom entre 0.1x et 10x
        newScale = Math.max(0.1, Math.min(10.0, newScale));
        perspective.setScale(newScale);
    }

    @Override
    public void undo() {
        perspective.setScale(previousScale);
    }

    @Override
    public String getDescription() {
        return "Zoom " + (zoomFactor > 1 ? "avant" : "arrière") + " (x" + String.format("%.2f", zoomFactor) + ")";
    }
}