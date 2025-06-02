package current ;

import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MonController {
    @FXML
    private ListView<String> exchangeList;

    public void initialize() {
        // Désérialise l'historique si besoin
        PeopleManager manager = new PeopleManager("StackOfStudents");
        manager.updateLocalHistory();

        ObservableList<String> items = FXCollections.observableArrayList();
        for (Exchange e : PeopleManager.history) {
            items.add(e.toString()); // ou e.toBigString() pour plus de détails
        }
        exchangeList.setItems(items);
    }
}