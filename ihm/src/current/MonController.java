package current;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.input.MouseEvent;

import java.util.List;
import java.util.ArrayList;

public class MonController {
    @FXML
    private ListView<String> exchangeList;
    @FXML
    private Button prevButton;
    @FXML
    private Button nextButton;
    @FXML
    private Label detailsLabel;

    private List<Exchange> allExchanges; // Pour garder les objets Exchange
    private int currentPage = 0;
    private final int pageSize = 5;

    public void initialize() {
        PeopleManager manager = new PeopleManager("StackOfStudents");
        manager.updateLocalHistory();

        allExchanges = new ArrayList<>(PeopleManager.history);
        updatePage();

        exchangeList.setOnMouseClicked(this::handleExchangeClick);
    }

    private void updatePage() {
        int from = currentPage * pageSize;
        int to = Math.min(from + pageSize, allExchanges.size());
        ObservableList<String> sub = FXCollections.observableArrayList();
        for (int i = from; i < to; i++) {
            // Petite flèche ➔ devant chaque échange
            sub.add("➔ " + allExchanges.get(i).toString());
        }
        exchangeList.setItems(sub);
        prevButton.setDisable(currentPage == 0);
        nextButton.setDisable(to >= allExchanges.size());
        detailsLabel.setText("Sélectionnez un échange pour voir les détails.");
    }

    @FXML
    private void handlePrev() {
        if (currentPage > 0) {
            currentPage--;
            updatePage();
        }
    }

    @FXML
    private void handleNext() {
        if ((currentPage + 1) * pageSize < allExchanges.size()) {
            currentPage++;
            updatePage();
        }
    }

    private void handleExchangeClick(MouseEvent event) {
        int selectedIdx = exchangeList.getSelectionModel().getSelectedIndex();
        if (selectedIdx >= 0) {
            int realIdx = currentPage * pageSize + selectedIdx;
            Exchange selected = allExchanges.get(realIdx);
            detailsLabel.setText(selected.toBigString());
        }
    }
}