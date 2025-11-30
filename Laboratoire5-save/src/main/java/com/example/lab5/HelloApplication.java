package com.example.lab5;

import com.example.lab5.controller.CommandManager;
import com.example.lab5.controller.PerspectiveListController;
import com.example.lab5.model.ImageModel;
import com.example.lab5.model.PerspectiveListModel;
import com.example.lab5.model.PerspectiveModel;
import com.example.lab5.view.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.SeparatorMenuItem;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyCodeCombination;
import javafx.scene.input.KeyCombination;
import javafx.scene.layout.BorderPane;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.awt.*;
import java.io.File;
import java.util.ArrayList;

public class HelloApplication extends Application {

    private PerspectiveListModel perspectiveListModel;
    private PerspectiveListController perspectiveListController;
    private MainView mainView;
    private CommandManager commandManager;

    @Override
    public void start(Stage stage) {
        commandManager = CommandManager.getInstance();

        perspectiveListModel = new PerspectiveListModel(new ArrayList<>());
        perspectiveListController = new PerspectiveListController(perspectiveListModel);

        mainView = new MainView(perspectiveListController);

        MenuBar menuBar = createMenuBar(stage);

        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setCenter(mainView);

        Scene scene = new Scene(root, 1000, 750);

        stage.setTitle("Laboratoire 5 - Visualiseur d'images");
        stage.setScene(scene);
        stage.show();
    }

    private MenuBar createMenuBar(Stage stage) {
        MenuBar menuBar = new MenuBar();

        // Menu Fichier
        Menu fileMenu = new Menu("Fichier");

        MenuItem openItem = new MenuItem("Ouvrir une image...");
        openItem.setAccelerator(new KeyCodeCombination(KeyCode.O, KeyCombination.SHORTCUT_DOWN));
        openItem.setOnAction(e -> openImage(stage));

        MenuItem saveItem = new MenuItem("Sauvegarder");
        saveItem.setAccelerator(new KeyCodeCombination(KeyCode.S, KeyCombination.SHORTCUT_DOWN));
        saveItem.setOnAction(e -> saveState(stage));

        MenuItem loadItem = new MenuItem("Charger");
        loadItem.setOnAction(e -> loadState(stage));

        MenuItem exitItem = new MenuItem("Quitter");
        exitItem.setOnAction(e -> stage.close());

        fileMenu.getItems().addAll(openItem, new SeparatorMenuItem(), saveItem, loadItem, new SeparatorMenuItem(), exitItem);

        // Menu Édition 
        Menu editMenu = new Menu("Édition");
        
        MenuItem undoInfo = new MenuItem("Annuler (Ctrl+Z sur la perspective)");
        undoInfo.setDisable(true);
        
        MenuItem redoInfo = new MenuItem("Refaire (Ctrl+Shift+Z sur la perspective)");
        redoInfo.setDisable(true);
        
        MenuItem helpItem = new MenuItem("Aide: Cliquez sur une perspective puis utilisez Ctrl+Z/Y");
        helpItem.setDisable(true);

        editMenu.getItems().addAll(undoInfo, redoInfo, new SeparatorMenuItem(), helpItem);

        menuBar.getMenus().addAll(fileMenu, editMenu);
        return menuBar;
    }

    private void openImage(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Ouvrir une image");
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Images", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp")
        );

        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            String imageUrl = file.toURI().toString();

            commandManager.clear();
            perspectiveListModel.clear();

            ImageModel imageModel = new ImageModel(imageUrl);

            PerspectiveModel perspective1 = new PerspectiveModel(0, 0, 1.0, imageModel);
            PerspectiveModel perspective2 = new PerspectiveModel(0, 0, 1.0, imageModel);

            perspectiveListController.addPerspective(perspective1);
            perspectiveListController.addPerspective(perspective2);

            mainView.loadImage(imageModel, perspective1, perspective2);

            System.out.println("Image chargée: " + file.getName());
        }
    }


    private void saveState(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Sauvegarder l'état");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Perspectives sérialisées (*.ser)", "*.ser")
        );
        File file = fileChooser.showSaveDialog(stage);
        if (file != null) {
            perspectiveListController.serializePerspectiveList(file);
        }
    }

    private void loadState(Stage stage) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Charger un état");
        fileChooser.getExtensionFilters().add(
            new FileChooser.ExtensionFilter("Perspectives sérialisées (*.ser)", "*.ser")
        );
        File file = fileChooser.showOpenDialog(stage);
        if (file != null) {
            PerspectiveListModel deserializedPerspectiveList = perspectiveListController.deserializePerspectiveList(file);
            commandManager.clear();
            perspectiveListModel.clear();

            PerspectiveModel deserializedPerspective1 = deserializedPerspectiveList.getPerspectives().getFirst();
            PerspectiveModel deserializedPerspective2 = deserializedPerspectiveList.getPerspectives().getLast();

            mainView.loadImage(new ImageModel(deserializedPerspective1.getImageModel().getUrl()), new PerspectiveModel(deserializedPerspective1.getOffsetX(), deserializedPerspective1.getOffsetY(), deserializedPerspective1.getImageModel()) , new PerspectiveModel(deserializedPerspective2.getOffsetX(), deserializedPerspective2.getOffsetY(), deserializedPerspective2.getImageModel()));
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}