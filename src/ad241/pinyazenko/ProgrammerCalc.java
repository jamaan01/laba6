package ad241.pinyazenko;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class ProgrammerCalc extends Application {

    @Override
    public void start(Stage primaryStage) throws Exception {

        BorderPane mainLayout = new BorderPane();
        mainLayout.setStyle("-fx-background-color: #EDF0F2;");

        MenuBar topMenuBar = CalcMenuBar.create();
        mainLayout.setTop(topMenuBar);

        VBox contentContainer = new VBox(10);

        StackPane displayField = ResultArea.create();
        contentContainer.getChildren().add(displayField);

        HBox controlsPanel = new HBox(10);
        VBox leftSidePanel = LeftPanel.create();
        GridPane centerButtonsGrid = CenterButtons.create();
        VBox rightSidePanel = RightPanel.create();

        controlsPanel.getChildren().addAll(leftSidePanel, centerButtonsGrid, rightSidePanel);

        contentContainer.getChildren().add(controlsPanel);
        mainLayout.setCenter(contentContainer);

        Scene mainScene = new Scene(mainLayout);

        primaryStage.setTitle("Калькулятор");
        primaryStage.setScene(mainScene);
        primaryStage.setResizable(false);
        primaryStage.sizeToScene();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}