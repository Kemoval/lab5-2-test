package com.example.lab5.controller;

import com.example.lab5.model.PerspectiveModel;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

/*
Gestionnaire de commandes - Patron Singleton
Gère l'historique des commandes PAR PERSPECTIVE pour permettre le undo/redo ciblé
 */
public class CommandManager {
    // Instance unique (Singleton)
    private static CommandManager instance;

    // Pile des commandes par perspective ciblé
    private Map<PerspectiveModel, Stack<Command>> undoStacks;
    private Map<PerspectiveModel, Stack<Command>> redoStacks;

    /*
    Constructeur privé (Singleton)
     */
    private CommandManager() {
        undoStacks = new HashMap<>();
        redoStacks = new HashMap<>();
    }

    public static CommandManager getInstance() {
        if (instance == null) {
            instance = new CommandManager();
        }
        return instance;
    }

    /*
    Initialise/Supprime les piles pour une nouvelle perspective
     */
    public void registerPerspective(PerspectiveModel perspective) {
        if (!undoStacks.containsKey(perspective)) {
            undoStacks.put(perspective, new Stack<>());
            redoStacks.put(perspective, new Stack<>());
        }
    }

    public void unregisterPerspective(PerspectiveModel perspective) {
        undoStacks.remove(perspective);
        redoStacks.remove(perspective);
    }

    /*
    Exécute une commande et l'ajoute à l'historique de la perspective concernée
     */
    public void executeCommand(Command command, PerspectiveModel perspective) {
        registerPerspective(perspective);
        command.execute();
        undoStacks.get(perspective).push(command);
        redoStacks.get(perspective).clear();
        System.out.println("Commande exécutée sur " + getPerspectiveName(perspective) + ": " + command.getDescription());
    }

    /*
    Annule la dernière commande sur la perspective 
     */
    public void undo(PerspectiveModel perspective) {
        if (perspective == null || !undoStacks.containsKey(perspective)) {
            System.out.println("Aucune perspective sélectionnée pour undo");
            return;
        }

        Stack<Command> undoStack = undoStacks.get(perspective);
        Stack<Command> redoStack = redoStacks.get(perspective);

        if (!undoStack.isEmpty()) {
            Command command = undoStack.pop();
            command.undo();
            redoStack.push(command);
            System.out.println("Undo sur " + getPerspectiveName(perspective) + ": " + command.getDescription());
        } else {
            System.out.println("Rien à annuler sur " + getPerspectiveName(perspective));
        }
    }

    /*
    Refait la dernière commande annulée sur une perspective spécifique
     */
    public void redo(PerspectiveModel perspective) {
        if (perspective == null || !redoStacks.containsKey(perspective)) {
            System.out.println("Aucune perspective sélectionnée pour redo");
            return;
        }

        Stack<Command> undoStack = undoStacks.get(perspective);
        Stack<Command> redoStack = redoStacks.get(perspective);

        if (!redoStack.isEmpty()) {
            Command command = redoStack.pop();
            command.execute();
            undoStack.push(command);
            System.out.println("Redo sur " + getPerspectiveName(perspective) + ": " + command.getDescription());
        } else {
            System.out.println("Rien à refaire sur " + getPerspectiveName(perspective));
        }
    }

    /*
    Vérifie si un undo est possible sur une perspective
     */
    public boolean canUndo(PerspectiveModel perspective) {
        return perspective != null && 
               undoStacks.containsKey(perspective) && 
               !undoStacks.get(perspective).isEmpty();
    }

    /*
    Vérifie si un redo est possible sur une perspective
     */
    public boolean canRedo(PerspectiveModel perspective) {
        return perspective != null && 
               redoStacks.containsKey(perspective) && 
               !redoStacks.get(perspective).isEmpty();
    }

    /*
    Retourne le nombre de commandes dans l'historique d'une perspective
     */
    public int getUndoStackSize(PerspectiveModel perspective) {
        if (perspective == null || !undoStacks.containsKey(perspective)) {
            return 0;
        }
        return undoStacks.get(perspective).size();
    }

    /*
    Efface tout l'historique de toutes les perspectives
     */
    public void clear() {
        undoStacks.clear();
        redoStacks.clear();
    }

    /*
    Efface l'historique d'une perspective spécifique
     */
    public void clear(PerspectiveModel perspective) {
        if (undoStacks.containsKey(perspective)) {
            undoStacks.get(perspective).clear();
        }
        if (redoStacks.containsKey(perspective)) {
            redoStacks.get(perspective).clear();
        }
    }

    private String getPerspectiveName(PerspectiveModel perspective) {
        // Pour le debug, on pourrait améliorer ceci
        return "Perspective@" + Integer.toHexString(perspective.hashCode());
    }
}