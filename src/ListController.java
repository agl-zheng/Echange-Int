package src;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;

public class ListController {

    @FXML
    private ListView<String> listView;
    @FXML
    private Label pageNumber;
    @FXML
    private Pane home;
    @FXML
    private VBox liste1;
    @FXML
    private VBox histo;
    @FXML
    private Label nomEchangeHisto;

    public void initialize() {
        listView.setItems(FXCollections.observableArrayList("Échange 1", "Échange 2", "Échange 2"));
        listView.setCellFactory(list -> new ExpandingCell());
        home.setVisible(true);
        liste1.setVisible(false);
        histo.setVisible(false);
    }

    
    public void buttonHome(ActionEvent event) {
        home.setVisible(true);
        liste1.setVisible(false);
        histo.setVisible(false);
    }

    public void buttonListe1(ActionEvent event) {
        home.setVisible(false);
        liste1.setVisible(true);
        histo.setVisible(false);
    }

    public void pressedButtonPlus(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber.getText()) + 1;
        pageNumber.setText("" + newValue);
    }

    public void pressedButtonMinus(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber.getText()) - 1;
        if(newValue>0){
            pageNumber.setText("" + newValue);
        }
    }

    public void buttonHisto(ActionEvent event,String nomEchange){
        home.setVisible(false);
        liste1.setVisible(false);
        histo.setVisible(true);
        nomEchangeHisto.setText(nomEchange);
    }
    
    private class ExpandingCell extends ListCell<String> {
        private VBox cellContainer = new VBox();
        private HBox header = new HBox();
        private Label titleLabel = new Label();
        private VBox detailsBox = new VBox();
        private Label detailsLabel = new Label();
        private Button actionButton = new Button("Action");
        private boolean expanded = false;

        

        public ExpandingCell() {
            super();

            // Configure header
            header.getChildren().add(titleLabel);
            header.setOnMouseClicked(e -> toggleExpanded());

            // Configure details
            detailsLabel.setStyle("-fx-text-fill: gray;");
            actionButton.setOnAction(e -> buttonHisto(e,titleLabel.getText()));

            detailsBox.setStyle("-fx-padding: 0 0 0 20;");
            detailsBox.setSpacing(5);
            detailsBox.getChildren().addAll(detailsLabel, actionButton);

            cellContainer.getChildren().add(header);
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
}
