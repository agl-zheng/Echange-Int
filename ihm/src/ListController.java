package src;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;

public class ListController {

    @FXML
    private ListView<String> listHisto;
    @FXML
    private ListView<String> listHistoAccueil;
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

    private ArrayList<String> listeEchange = new ArrayList<>();

    public void initialize() {
        this.fillListEchange();
        
        listHistoAccueil.setItems(FXCollections.observableList(listeEchange.subList(0, 4)));
        listHisto.setCellFactory(list -> new ExpandingCell(this));
        listHistoAccueil.setCellFactory(list -> new ExpandingCell(this));
        home.setVisible(true);
        liste1.setVisible(false);
        histo.setVisible(false);
    }
    
    //Fonction temporaire à remplacer aavec les valeurs finals
    public void fillListEchange(){
        for(int i = 1; i < 40 ; i++){
            listeEchange.add("Echange "+ i);
        }
    }
    
    public void buttonHome(ActionEvent event) {
        home.setVisible(true);
        liste1.setVisible(false);
        histo.setVisible(false);
    }

    public void buttonHisto(ActionEvent event) {
        listHisto.setItems(FXCollections.observableList(listeEchange.subList(0, 10)));
        home.setVisible(false);
        liste1.setVisible(true);
        histo.setVisible(false);
    }

    public void pressedButtonPlusHisto(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber.getText()) + 1;
        if(newValue*10 < listeEchange.size()){
            pageNumber.setText("" + newValue);
            if(newValue*10 + 10 < listeEchange.size()){
                listHisto.setItems(FXCollections.observableList(listeEchange.subList(newValue*10, newValue*10 + 10)));
            }else{
                listHisto.setItems(FXCollections.observableList(listeEchange.subList(newValue*10, this.listeEchange.size())));
            }
        }
    }

    public void pressedButtonMinusHisto(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber.getText()) - 1;
        if(newValue*10 < listeEchange.size() && newValue != 0){
            pageNumber.setText("" + newValue);
            if(newValue*10 + 10 < listeEchange.size()){
                listHisto.setItems(FXCollections.observableList(listeEchange.subList((newValue-1)*10,(newValue-1)*10 + 10)));
            }
        }
    }

    public void buttonEchange(ActionEvent event,String nomEchange){
        home.setVisible(false);
        liste1.setVisible(false);
        histo.setVisible(true);
        nomEchangeHisto.setText(nomEchange);
    }
}
