package application;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class ExpandingCellForEx extends ListCell<Exchange> implements ExpandingCell{
        private VBox cellContainer = new VBox();
        private HBox header = new HBox();
        private Label titleLabel = new Label();
        private VBox detailsBox = new VBox();
        private Label detailsLabel = new Label();
        private Button actionButton = null;
        private boolean expanded = false;
        private final ListController controller;
        

        public ExpandingCellForEx(ListController controller,boolean haveButton) {
            super();

            this.header.getChildren().add(titleLabel);
            this.header.setOnMouseClicked(e -> toggleExpanded());
            
            this.detailsBox.setStyle("-fx-padding: 0 0 0 20;");
            this.detailsBox.setSpacing(10);

            this.detailsBox.getChildren().add(detailsLabel);

            cellContainer.getChildren().add(header);
            this.controller = controller;
        }

        private void toggleExpanded() {
            if (!this.expanded) {
                controller.registerExpandedCell(this);
            }
            this.expanded = !this.expanded;
            if (this.expanded) {
                if (!this.cellContainer.getChildren().contains(this.detailsBox)) {
                    this.cellContainer.getChildren().add(this.detailsBox);
                }
            } else {
                this.cellContainer.getChildren().remove(this.detailsBox);
            }
        }


        @Override
        protected void updateItem(Exchange ex, boolean empty) {
            super.updateItem(ex, empty);
            if (empty || ex == null) {
                setGraphic(null);
            } else {
                this.titleLabel.setText(ex.toGraphicalString());
                this.detailsLabel.setText(ex.criteriaThatMatteredToString());
                if (!this.expanded && this.cellContainer.getChildren().contains(this.detailsBox)) {
                    this.cellContainer.getChildren().remove(this.detailsBox);
                }
                setGraphic(this.cellContainer);
            }
        }

        public void unToggleExpanded() {
            expanded = false;
            cellContainer.getChildren().remove(detailsBox);
        }
    
        public String getTitleLabel(){
            return this.titleLabel.getText();
        }
    }