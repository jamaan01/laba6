package ad241.pinyazenko;

import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.geometry.Insets;

public class RightPanel {

    public static VBox create() {
        VBox calculationPanel = new VBox(10);
        calculationPanel.setPadding(new Insets(10));
        calculationPanel.setPrefWidth(250);
        calculationPanel.setStyle("-fx-border-color: gray; -fx-border-width: 1;");

        Label headerLabel = new Label("Виберіть значення для обчислення");
        headerLabel.setWrapText(true);

        ComboBox<String> calculationTypeDropdown = new ComboBox<>();
        calculationTypeDropdown.getItems().addAll(
                "Регулярний платіж",
                "Вартість оренди",
                "Термін оренди",
                "Річна зарплата",
                "Залишкова вартість",
                "Процентна ставка (%)"
        );
        calculationTypeDropdown.setValue("Регулярний платіж");
        calculationTypeDropdown.setMaxWidth(Double.MAX_VALUE);

        GridPane inputFieldsGrid = new GridPane();
        inputFieldsGrid.setHgap(10);
        inputFieldsGrid.setVgap(5);

        Label rentalCostLabel = new Label("Вартість оренди");
        TextField rentalCostInput = new TextField("Введення значення");

        Label rentalTermLabel = new Label("Термін оренди");
        TextField rentalTermInput = new TextField("Введення значення");

        Label annualSalaryLabel = new Label("Річна зарплата");
        TextField annualSalaryInput = new TextField("Введення значення");

        Label residualValueLabel = new Label("Залишкова вартість");
        TextField residualValueInput = new TextField("Введення значення");

        Label interestRateLabel = new Label("Процентна ставка (%)");
        TextField interestRateInput = new TextField("Введення значення");

        inputFieldsGrid.add(rentalCostLabel, 0, 0);
        inputFieldsGrid.add(rentalCostInput, 1, 0);
        inputFieldsGrid.add(rentalTermLabel, 0, 1);
        inputFieldsGrid.add(rentalTermInput, 1, 1);
        inputFieldsGrid.add(annualSalaryLabel, 0, 2);
        inputFieldsGrid.add(annualSalaryInput, 1, 2);
        inputFieldsGrid.add(residualValueLabel, 0, 3);
        inputFieldsGrid.add(residualValueInput, 1, 3);
        inputFieldsGrid.add(interestRateLabel, 0, 4);
        inputFieldsGrid.add(interestRateInput, 1, 4);

        Button calculateButton = new Button("Обчислити");
        calculateButton.setMaxWidth(Double.MAX_VALUE);

        calculationPanel.getChildren().addAll(
                headerLabel,
                calculationTypeDropdown,
                new Separator(),
                inputFieldsGrid,
                calculateButton
        );

        return calculationPanel;
    }
}