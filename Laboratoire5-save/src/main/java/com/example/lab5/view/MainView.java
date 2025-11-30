package com.example.lab5.view;

import com.example.lab5.controller.MementoCaretakerController;
import com.example.lab5.controller.PerspectiveController;
import com.example.lab5.controller.PerspectiveListController;
import com.example.lab5.model.ImageModel;
import com.example.lab5.model.MementoCaretaker;
import com.example.lab5.model.PerspectiveModel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Separator;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class MainView extends VBox implements Observer {
    private PerspectiveListController perspectiveListController;
    
    // Conteneurs pour les vues
    private HBox thumbnailContainer;
    private HBox perspectiveContainer;
    
    // Références aux vues actuelles
    private ThumbnailView currentThumbnail;
    private PerspectiveView perspectiveView1;
    private PerspectiveView perspectiveView2;
    
    // Références aux modèles actuels
    private ImageModel currentImageModel;
    private PerspectiveModel currentPerspective1 = new PerspectiveModel();
    private PerspectiveModel currentPerspective2 = new PerspectiveModel();



    public MainView(PerspectiveListController perspectiveListController) {
        this.perspectiveListController = perspectiveListController;
        setupLayout();
    }

    private void setupLayout() {
        this.setPadding(new Insets(10));
        this.setSpacing(15);

        // Section vignette
        Label thumbnailLabel = new Label("Vignette");
        thumbnailLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        thumbnailContainer = new HBox(10);
        thumbnailContainer.setPadding(new Insets(10));
        thumbnailContainer.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: #f5f5f5;");
        thumbnailContainer.setMinHeight(130);

        // Section perspectives
        Label perspectiveLabel = new Label("Perspectives");
        perspectiveLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        perspectiveContainer = new HBox(20);
        perspectiveContainer.setPadding(new Insets(10));
        perspectiveContainer.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-background-color: #fafafa;");

        VBox.setVgrow(perspectiveContainer, Priority.ALWAYS);

        // Message initial
        Label placeholderLabel = new Label("Aucune image chargée. Utilisez Fichier → Ouvrir une image...");
        placeholderLabel.setStyle("-fx-text-fill: #888888; -fx-font-style: italic;");
        perspectiveContainer.getChildren().add(placeholderLabel);

        this.getChildren().addAll(
                thumbnailLabel,
                thumbnailContainer,
                perspectiveLabel,
                perspectiveContainer
        );
    }

    /*
    Crée le panneau de boutons pour une perspective
     */
    private HBox createButtonPanel(String perspectiveName, PerspectiveController controller, MementoCaretakerController mementoCaretakerController) {
        HBox buttonPanel = new HBox(5);
        buttonPanel.setAlignment(Pos.CENTER);
        buttonPanel.setPadding(new Insets(5, 0, 0, 0));

        // Bouton Undo
        Button undoButton = new Button("↶ Undo");
        undoButton.setStyle("-fx-font-size: 10px;");
        undoButton.setOnAction(e -> controller.undo());

        // Bouton Redo
        Button redoButton = new Button("↷ Redo");
        redoButton.setStyle("-fx-font-size: 10px;");
        redoButton.setOnAction(e -> controller.redo());

        // Séparateur visuel
        Separator separator = new Separator();
        separator.setOrientation(javafx.geometry.Orientation.VERTICAL);

        // Bouton Snapshot
        Button snapShotButton = new Button("Prendre Snapshot");
        snapShotButton.setStyle("-fx-font-size: 10px;");
        snapShotButton.setOnAction(e -> mementoCaretakerController.saveMemento());

        // Bouton RestoreSnapshot
        Button restoreSnapShotButton = new Button("Restaurer snapshot");
        restoreSnapShotButton.setStyle("-fx-font-size: 10px;");
        restoreSnapShotButton.setOnAction(e -> mementoCaretakerController.restoreMemento());


        // MenuButton Copier avec options de stratégie
        MenuButton copyMenuButton = new MenuButton("Copier");
        copyMenuButton.setStyle("-fx-font-size: 10px;");

        MenuItem copyZoomOnly = new MenuItem("Zoom seulement");
        copyZoomOnly.setOnAction(e -> {
            System.out.println("Copier zoom seulement depuis " + perspectiveName);
        });

        MenuItem copyTranslationOnly = new MenuItem("Translation seulement");
        copyTranslationOnly.setOnAction(e -> {
            System.out.println("Copier translation seulement depuis " + perspectiveName);
        });

        MenuItem copyBoth = new MenuItem("Zoom et Translation");
        copyBoth.setOnAction(e -> {
            System.out.println("Copier zoom et translation depuis " + perspectiveName);
        });

        MenuItem copyNothing = new MenuItem("Rien");
        copyNothing.setOnAction(e -> {
            System.out.println("Copier rien depuis " + perspectiveName);
        });

        copyMenuButton.getItems().addAll(copyZoomOnly, copyTranslationOnly, copyBoth, copyNothing);

        // Bouton Coller
        Button pasteButton = new Button("Coller");
        pasteButton.setStyle("-fx-font-size: 10px;");
        pasteButton.setOnAction(e -> {
            System.out.println("Coller vers " + perspectiveName);
        });

        buttonPanel.getChildren().addAll(undoButton, redoButton, separator, snapShotButton, restoreSnapShotButton, copyMenuButton, pasteButton);
        return buttonPanel;
    }

    /*
    Charge une nouvelle image en remplaçant l'image actuelle
     */
    public void loadImage(ImageModel imageModel, PerspectiveModel perspective1, PerspectiveModel perspective2) {
        clearCurrentImage();

        currentImageModel = imageModel;
        currentPerspective1 = perspective1;
        currentPerspective2 = perspective2;

        PerspectiveController controller1 = new PerspectiveController(perspective1);
        PerspectiveController controller2 = new PerspectiveController(perspective2);

        MementoCaretaker mementoCaretaker1 = new MementoCaretaker(perspective1);
        MementoCaretaker mementoCaretaker2 = new MementoCaretaker(perspective2);

        MementoCaretakerController mementoCaretakerController1 = new MementoCaretakerController(mementoCaretaker1);
        MementoCaretakerController mementoCaretakerController2 = new MementoCaretakerController(mementoCaretaker2);

        //  VIGNETTE 
        currentThumbnail = new ThumbnailView(controller1);
        imageModel.attachObserver(currentThumbnail);
        thumbnailContainer.getChildren().add(currentThumbnail);

        //  PERSPECTIVE 1 
        VBox perspective1Box = new VBox(5);
        perspective1Box.setAlignment(Pos.TOP_CENTER);
        
        Label label1 = new Label("Perspective 1");
        label1.setStyle("-fx-font-weight: bold; -fx-font-size: 12px; -fx-text-fill: #333333;");
        
        perspectiveView1 = new PerspectiveView(controller1);
        perspective1.attachObserver(perspectiveView1);
        
        HBox buttonPanel1 = createButtonPanel("Perspective 1", controller1, mementoCaretakerController1);
        
        Label hint1 = new Label("Clic droit = Undo | Ctrl+Z/Y quand focusé");
        hint1.setStyle("-fx-font-size: 9px; -fx-text-fill: #999999;");
        
        perspective1Box.getChildren().addAll(label1, perspectiveView1, buttonPanel1, hint1);
        HBox.setHgrow(perspective1Box, Priority.ALWAYS);

        //  PERSPECTIVE 2 
        VBox perspective2Box = new VBox(5);
        perspective2Box.setAlignment(Pos.TOP_CENTER);
        
        Label label2 = new Label("Perspective 2");
        label2.setStyle("-fx-font-weight: bold; -fx-font-size: 12px; -fx-text-fill: #333333;");
        
        perspectiveView2 = new PerspectiveView(controller2);
        perspective2.attachObserver(perspectiveView2);
        
        HBox buttonPanel2 = createButtonPanel("Perspective 2", controller2, mementoCaretakerController2);
        
        Label hint2 = new Label("Clic droit = Undo | Ctrl+Z/Y quand focusé");
        hint2.setStyle("-fx-font-size: 9px; -fx-text-fill: #999999;");
        
        perspective2Box.getChildren().addAll(label2, perspectiveView2, buttonPanel2, hint2);
        HBox.setHgrow(perspective2Box, Priority.ALWAYS);

        perspectiveContainer.getChildren().addAll(perspective1Box, perspective2Box);
    }

    private void clearCurrentImage() {
        if (currentImageModel != null && currentThumbnail != null) {
            currentImageModel.detachObserver(currentThumbnail);
        }
        if (currentPerspective1 != null && perspectiveView1 != null) {
            currentPerspective1.detachObserver(perspectiveView1);
        }
        if (currentPerspective2 != null && perspectiveView2 != null) {
            currentPerspective2.detachObserver(perspectiveView2);
        }

        thumbnailContainer.getChildren().clear();
        perspectiveContainer.getChildren().clear();

        currentThumbnail = null;
        perspectiveView1 = null;
        perspectiveView2 = null;
        currentImageModel = null;
        currentPerspective1 = null;
        currentPerspective2 = null;
    }

    public boolean hasImage() {
        return currentImageModel != null;
    }


    @Override
    public void update() {
        System.out.println("MainView mise à jour");
    }
}