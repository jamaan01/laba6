package ad241.pinyazenko;

import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.TextAlignment;
import javafx.scene.layout.StackPane;
import javafx.geometry.Pos;

public class ResultArea {

    public static StackPane create() {
        StackPane displayContainer = new StackPane();
        displayContainer.setPrefHeight(150);
        displayContainer.setStyle("-fx-background-color: #FFFFFF; -fx-border-color: #CCCCCC; -fx-border-width: 1; -fx-padding: 10;");

        Text displayText = new Text("0");
        displayText.setTextAlignment(TextAlignment.RIGHT);
        displayText.setFont(new Font(40));

        displayContainer.getChildren().add(displayText);
        StackPane.setAlignment(displayText, Pos.BOTTOM_RIGHT);

        return displayContainer;
    }
}