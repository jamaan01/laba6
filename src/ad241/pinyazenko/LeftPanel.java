package ad241.pinyazenko;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;

public class LeftPanel {

    public static VBox create() {
        VBox systemPanel = new VBox(10);
        systemPanel.setPadding(new Insets(10));

        ToggleGroup numberSystemGroup = new ToggleGroup();

        RadioButton hexOption = new RadioButton("Hex");
        RadioButton decOption = new RadioButton("Dec");
        RadioButton octOption = new RadioButton("Oct");
        RadioButton binOption = new RadioButton("Bin");

        hexOption.setToggleGroup(numberSystemGroup);
        decOption.setToggleGroup(numberSystemGroup);
        octOption.setToggleGroup(numberSystemGroup);
        binOption.setToggleGroup(numberSystemGroup);

        decOption.setSelected(true);

        ToggleGroup byteModeGroup = new ToggleGroup();

        RadioButton byte8Mode = new RadioButton("8 байт");
        RadioButton byte4Mode = new RadioButton("4 байта");
        RadioButton byte2Mode = new RadioButton("2 байта");
        RadioButton byte1Mode = new RadioButton("1 байт");

        byte8Mode.setToggleGroup(byteModeGroup);
        byte4Mode.setToggleGroup(byteModeGroup);
        byte2Mode.setToggleGroup(byteModeGroup);
        byte1Mode.setToggleGroup(byteModeGroup);

        byte8Mode.setSelected(true);

        systemPanel.getChildren().addAll(
                hexOption, decOption, octOption, binOption,
                new Separator(),
                byte8Mode, byte4Mode, byte2Mode, byte1Mode
        );

        return systemPanel;
    }
}