/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package animationlab;

import javafx.animation.FadeTransition;
import javafx.animation.ParallelTransition;
import javafx.animation.PathTransition;
import javafx.animation.PathTransition.OrientationType;
import javafx.animation.RotateTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.SequentialTransition;
import javafx.animation.Timeline;
import javafx.animation.TranslateTransition;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.ClosePath;
import javafx.scene.shape.CubicCurveTo;
import javafx.scene.shape.LineTo;
import javafx.scene.shape.MoveTo;
import javafx.scene.shape.Path;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.util.Duration;

/**
 *
 * @author david hernandez
 * repository https://github.com/davidhernandez94/AnimationLab
 */
public class AnimationLab extends Application {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        
        // transition A
        
        Circle circle = new Circle(150, 150, 20);
        circle.setFill(Color.VIOLET);
        
        Rectangle rect = new Rectangle(150, 150, 600, 600);
        rect.setFill(Color.TRANSPARENT);
        rect.setStroke(Color.BLACK);
        
        Path path = new Path(
            new MoveTo(150, 150),
            new LineTo(750, 150),
            new LineTo(750, 750),
            new LineTo(150, 750),
            new LineTo(150, 150),
            new ClosePath()
        );

        PathTransition transA = new PathTransition();
        
        transA.setDuration(new Duration(10000));
        transA.setNode(circle);
        transA.setPath(path);
        
        // transition B
        
        Polygon triangle = new Polygon(500, 500, 500, 550, 550, 500);
        triangle.setFill(Color.DARKSLATEBLUE);
        FadeTransition fadeTrans = new FadeTransition(new Duration(3000), triangle);
        ScaleTransition scaleTrans = new ScaleTransition(new Duration(2000), triangle);
        RotateTransition rotateTrans = new RotateTransition(new Duration(2000), triangle);
        TranslateTransition translateTrans = new TranslateTransition(new Duration(3000), triangle);
        fadeTrans.setFromValue(1);
        fadeTrans.setToValue(.1);
        scaleTrans.setFromX(1);
        scaleTrans.setToX(3);
        rotateTrans.setFromAngle(0);
        rotateTrans.setToAngle(360);
        translateTrans.setFromY(0);
        translateTrans.setToY(200);
        
        SequentialTransition transB = new SequentialTransition(fadeTrans, scaleTrans, rotateTrans, translateTrans);
        
        ParallelTransition both = new ParallelTransition(transA, transB);
        both.setCycleCount(Timeline.INDEFINITE);
        
        BorderPane root = new BorderPane();
        root.getChildren().add(rect);
        root.getChildren().add(circle);
        root.getChildren().add(triangle);
        
        // Buttons
        
        Button start = new Button("start");
        Button reset = new Button("reset");
        Button exit = new Button("exit");
        start.setMinWidth(60);
        reset.setMinWidth(60);
        exit.setMinWidth(60);
        
        start.setOnMouseClicked(eh -> both.play());
        reset.setOnMouseClicked(eh -> {
            both.jumpTo(Duration.ZERO);
            both.pause();
                });
        exit.setOnMouseClicked(eh -> stage.close());
        
        VBox vbox = new VBox(start, reset, exit);
        root.getChildren().add(vbox);
        vbox.setLayoutX(450);
        vbox.setLayoutY(800);
        
        Scene scene = new Scene(root, 1000, 1000);
        stage.setScene(scene);
        stage.show();
    }
}
