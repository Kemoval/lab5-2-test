package com.example.lab5.view;

import com.example.lab5.controller.PerspectiveController;
import javafx.geometry.Pos;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;

/*
 Vue perspective modifiable
 Permet le zoom (molette) et la translation (drag souris)
 Supporte le undo/redo via clic droit ou raccourcis clavier quand focusé
 */
public class PerspectiveView extends StackPane implements Observer {
    private PerspectiveController perspectiveController;
    private ImageView imageView;
    private Rectangle clipRect;
    
    // Variables pour le drag (translation)
    private double lastMouseX;
    private double lastMouseY;
    
    // Taille maximale
    private static final double MAX_WIDTH = 400;
    private static final double MAX_HEIGHT = 400;

    public PerspectiveView(PerspectiveController perspectiveController) {
        this.perspectiveController = perspectiveController;
        
        setupView();
        setupMouseHandlers();
        setupKeyboardHandlers();
    }

    private void setupView() {
        this.setStyle("-fx-border-color: black; -fx-border-width: 2; -fx-background-color: #f0f0f0;");
        this.setAlignment(Pos.CENTER);
        
        // Permettre le focus pour les raccourcis clavier
        this.setFocusTraversable(true);

        Image image = perspectiveController.getImageFromURL();
        imageView = new ImageView(image);
        imageView.setPreserveRatio(true);
        
        double imageWidth = image.getWidth();
        double imageHeight = image.getHeight();
        
        double displayWidth;
        double displayHeight;
        
        if (imageWidth > MAX_WIDTH || imageHeight > MAX_HEIGHT) {
            double ratioWidth = MAX_WIDTH / imageWidth;
            double ratioHeight = MAX_HEIGHT / imageHeight;
            double ratio = Math.min(ratioWidth, ratioHeight);
            
            displayWidth = imageWidth * ratio;
            displayHeight = imageHeight * ratio;
        } else {
            displayWidth = imageWidth;
            displayHeight = imageHeight;
        }
        
        imageView.setFitWidth(displayWidth);
        imageView.setFitHeight(displayHeight);
        
        this.setPrefSize(displayWidth, displayHeight);
        this.setMinSize(displayWidth, displayHeight);
        this.setMaxSize(displayWidth, displayHeight);
        
        clipRect = new Rectangle(displayWidth, displayHeight);
        this.setClip(clipRect);

        this.getChildren().add(imageView);
        
        updateTransform();
    }

    private void setupMouseHandlers() {
        // Prendre le focus au clic
        this.setOnMouseClicked(event -> {
            this.requestFocus();
            
            // Clic droit = undo
            if (event.getButton() == MouseButton.SECONDARY) {
                perspectiveController.undo();
            }
        });

        // Gestion du drag pour la translation
        this.setOnMousePressed(event -> {
            this.requestFocus();
            if (event.getButton() == MouseButton.PRIMARY) {
                lastMouseX = event.getX();
                lastMouseY = event.getY();
            }
        });

        this.setOnMouseDragged(event -> {
            if (event.getButton() == MouseButton.PRIMARY) {
                double deltaX = event.getX() - lastMouseX;
                double deltaY = event.getY() - lastMouseY;

                perspectiveController.translate(deltaX, deltaY);

                lastMouseX = event.getX();
                lastMouseY = event.getY();
            }
        });

        // Gestion du scroll pour le zoom
        this.setOnScroll(event -> {
            double zoomFactor = event.getDeltaY() > 0 ? 1.1 : 0.9;
            perspectiveController.zoom(zoomFactor);
        });
    }

    private void setupKeyboardHandlers() {
        // Raccourcis clavier quand la vue a le focus
        this.setOnKeyPressed(event -> {
            if (event.isControlDown() || event.isMetaDown()) {
                if (event.getCode() == KeyCode.Z) {
                    if (event.isShiftDown()) {
                        perspectiveController.redo();
                    } else {
                        perspectiveController.undo();
                    }
                    event.consume();
                } else if (event.getCode() == KeyCode.Y) {
                    perspectiveController.redo();
                    event.consume();
                }
            }
        });
    }

    private void updateTransform() {
        double offsetX = perspectiveController.getOffsetX();
        double offsetY = perspectiveController.getOffsetY();
        double scale = perspectiveController.getScale();

        imageView.setTranslateX(offsetX);
        imageView.setTranslateY(offsetY);
        imageView.setScaleX(scale);
        imageView.setScaleY(scale);
    }

    /*
     Retourne le contrôleur associé à cette vue
     */
    public PerspectiveController getController() {
        return perspectiveController;
    }

    @Override
    public void update() {
        updateTransform();
    }
}