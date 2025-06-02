package current ;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class MonController {
    @FXML
    Label monLabel;

    public void initialize() {
        // Création de deux personnes vides
        Person alice = new Person("Alice", "Smith");
        Person bob = new Person("Bob", "Marley");
        Exchange e = new Exchange(alice, bob);

        // Affichage de l'échange dans le label
        monLabel.setText(e.toString());
    }

    // public void pressedButtonPlus(ActionEvent event) {
    //     int newValue = Integer.parseInt(monLabel.getText()) + 1;
    //     monLabel.setText("" + newValue);
    // }
}