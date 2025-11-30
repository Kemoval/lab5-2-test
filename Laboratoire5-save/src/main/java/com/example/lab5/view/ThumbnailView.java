package com.example.lab5.view;

import com.example.lab5.controller.PerspectiveController;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;

/*
 Vue vignette (thumbnail) d'une image
 Affiche une version réduite de l'image
 S'abonne à l'ImageModel (pas à la Perspective) - ne change que si l'image change
 */
public class ThumbnailView extends VBox implements Observer {
    private PerspectiveController perspectiveController;
    private ImageView imageView;
    
    private static final double THUMBNAIL_SIZE = 100;

    public ThumbnailView(PerspectiveController perspectiveController) {
        this.perspectiveController = perspectiveController;
        
        setupView();
    }

    private void setupView() {
        this.setStyle("-fx-border-color: gray; -fx-border-width: 1; -fx-padding: 5;");
        
        imageView = new ImageView(perspectiveController.getImageFromURL());
        imageView.setFitWidth(THUMBNAIL_SIZE);
        imageView.setFitHeight(THUMBNAIL_SIZE);
        imageView.setPreserveRatio(true);
        
        this.getChildren().add(imageView);
    }

    @Override
    public void update() {
        imageView.setImage(perspectiveController.getImageFromURL());
        System.out.println("ThumbnailView mise à jour");
    }
}
