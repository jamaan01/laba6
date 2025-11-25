package ad241.pinyazenko;

import javafx.scene.control.Button;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

public class CenterButtons {

    private static class MyButton extends Button {
        MyButton(String text) {
            super(text);
            this.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
            this.setPrefSize(60, 40);
        }
    }

    public static GridPane create() {
        GridPane buttonGrid = new GridPane();
        buttonGrid.setHgap(5);
        buttonGrid.setVgap(5);
        buttonGrid.setPadding(new Insets(10));


        buttonGrid.add(new MyButton("Mod"), 0, 0);
        buttonGrid.add(new MyButton("A"), 3, 0);
        buttonGrid.add(new MyButton("MC"), 4, 0);
        buttonGrid.add(new MyButton("MR"), 5, 0);
        buttonGrid.add(new MyButton("MS"), 6, 0);
        buttonGrid.add(new MyButton("M+"), 7, 0);
        buttonGrid.add(new MyButton("M-"), 8, 0);


        buttonGrid.add(new MyButton("("), 0, 1);
        buttonGrid.add(new MyButton(")"), 1, 1);
        buttonGrid.add(new MyButton("B"), 3, 1);
        buttonGrid.add(new MyButton("←"), 4, 1);
        buttonGrid.add(new MyButton("CE"), 5, 1);
        buttonGrid.add(new MyButton("C"), 6, 1);
        buttonGrid.add(new MyButton("±"), 7, 1);
        buttonGrid.add(new MyButton("√"), 8, 1);


        buttonGrid.add(new MyButton("RoL"), 0, 2);
        buttonGrid.add(new MyButton("RoR"), 1, 2);
        buttonGrid.add(new MyButton("C"), 3, 2);
        buttonGrid.add(new MyButton("7"), 4, 2);
        buttonGrid.add(new MyButton("8"), 5, 2);
        buttonGrid.add(new MyButton("9"), 6, 2);
        buttonGrid.add(new MyButton("/"), 7, 2);
        buttonGrid.add(new MyButton("%"), 8, 2);


        buttonGrid.add(new MyButton("Or"), 0, 3);
        buttonGrid.add(new MyButton("Xor"), 1, 3);
        buttonGrid.add(new MyButton("D"), 3, 3);
        buttonGrid.add(new MyButton("4"), 4, 3);
        buttonGrid.add(new MyButton("5"), 5, 3);
        buttonGrid.add(new MyButton("6"), 6, 3);
        buttonGrid.add(new MyButton("*"), 7, 3);
        buttonGrid.add(new MyButton("1/x"), 8, 3);


        buttonGrid.add(new MyButton("Lsh"), 0, 4);
        buttonGrid.add(new MyButton("Rsh"), 1, 4);
        buttonGrid.add(new MyButton("E"), 3, 4);
        buttonGrid.add(new MyButton("1"), 4, 4);
        buttonGrid.add(new MyButton("2"), 5, 4);
        buttonGrid.add(new MyButton("3"), 6, 4);
        buttonGrid.add(new MyButton("-"), 7, 4);
        buttonGrid.add(new MyButton("="), 8, 4, 1, 2);


        buttonGrid.add(new MyButton("Not"), 0, 5);
        buttonGrid.add(new MyButton("And"), 1, 5);
        buttonGrid.add(new MyButton("F"), 3, 5);
        buttonGrid.add(new MyButton("0"), 4, 5, 2, 1);
        buttonGrid.add(new MyButton(","), 6, 5);
        buttonGrid.add(new MyButton("+"), 7, 5);

        for (int i = 0; i < 9; i++) {
            ColumnConstraints columnConstraint = new ColumnConstraints();
            columnConstraint.setHgrow(Priority.ALWAYS);
            columnConstraint.setFillWidth(true);
            buttonGrid.getColumnConstraints().add(columnConstraint);
        }

        return buttonGrid;
    }
}