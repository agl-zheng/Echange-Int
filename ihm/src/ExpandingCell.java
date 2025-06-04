package src;

import java.lang.ModuleLayer.Controller;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ExpandingCell extends ListCell<String> {
        private VBox cellContainer = new VBox();
        private HBox header = new HBox();
        private Label titleLabel = new Label();
        private VBox detailsBox = new VBox();
        private Label detailsLabel = new Label();
        private Button actionButton = new Button("Action");
        private boolean expanded = false;
        private final ListController controller;
        

        public ExpandingCell(ListController controller) {
            super();

            // Configure header
            header.getChildren().add(titleLabel);
            header.setOnMouseClicked(e -> toggleExpanded());

            // Configure details
            detailsLabel.setStyle("-fx-text-fill: gray;");
            actionButton.setOnAction(e -> controller.buttonEchange(e, titleLabel.getText()));

            detailsBox.setStyle("-fx-padding: 0 0 0 20;");
            detailsBox.setSpacing(5);
            detailsBox.getChildren().addAll(detailsLabel, actionButton);

            cellContainer.getChildren().add(header);
            this.controller = controller;
        }

        private void toggleExpanded() {
            expanded = !expanded;
            if (expanded) {
                if (!cellContainer.getChildren().contains(detailsBox)) {
                    cellContainer.getChildren().add(detailsBox);
                }
            } else {
                cellContainer.getChildren().remove(detailsBox);
            }
        }

        @Override
        protected void updateItem(String item, boolean empty) {
            super.updateItem(item, empty);
            if (empty || item == null) {
                setGraphic(null);
            } else {
                titleLabel.setText(item);
                detailsLabel.setText("Détails pour " + item);
                if (!expanded && cellContainer.getChildren().contains(detailsBox)) {
                    cellContainer.getChildren().remove(detailsBox);
                }
                setGraphic(cellContainer);
            }
        }
    }
