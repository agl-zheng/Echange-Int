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
    private ListView<String> listPaires;
    @FXML
    private Label pageNumber;
    @FXML
    private Pane home;
    @FXML
    private VBox echange;
    @FXML
    private VBox histo;
    @FXML
    private Label nomEchangeHisto;

    private ArrayList<String> listeEchange = new ArrayList<>();
    private ArrayList<String> listePairesARemplir = new ArrayList<>();

    public void initialize() {
        this.fillListEchange();
        this.fillListPaires();
        
        listHistoAccueil.setItems(FXCollections.observableList(listeEchange.subList(0, 4)));

        listHisto.setCellFactory(list -> new ExpandingCell(this));
        listHistoAccueil.setCellFactory(list -> new ExpandingCell(this));

        listPaires.setCellFactory(list -> new ExpandingCell(this));
        
        home.setVisible(true);
        echange.setVisible(false);
        histo.setVisible(false);
    }

    //Fonction temporaire à remplacer aavec les valeurs finals
    public void fillListEchange(){
        for(int i = 1; i < 40 ; i++){
            listeEchange.add("Echange "+ i);
        }
    }

    //Fonction temporaire à remplacer aavec les valeurs finals
    public void fillListPaires(){
        for(int i = 1; i < 40 ; i++){
            listePairesARemplir.add("Paire "+ i);
        }
    }
    
    public void buttonHome(ActionEvent event) {
        pageNumber.setText("1");
        home.setVisible(true);
        echange.setVisible(false);
        histo.setVisible(false);
    }

    public void buttonHisto(ActionEvent event) {
        pageNumber.setText("1");
        listHisto.setItems(FXCollections.observableList(listeEchange.subList(0, 10)));
        home.setVisible(false);
        echange.setVisible(false);
        histo.setVisible(true);
    }

    public void buttonEchange(ActionEvent event,String nomEchange){
        listPaires.setItems(FXCollections.observableList(listePairesARemplir.subList(0, 10)));
        pageNumber.setText("1");
        home.setVisible(false);
        echange.setVisible(true);
        histo.setVisible(false);
        nomEchangeHisto.setText(nomEchange);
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

    public void pressedButtonPlusEchange(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber.getText()) + 1;
        if(newValue*10 < listePairesARemplir.size()){
            pageNumber.setText("" + newValue);
            if(newValue*10 + 10 < listeEchange.size()){
                listPaires.setItems(FXCollections.observableList(listePairesARemplir.subList(newValue*10, newValue*10 + 10)));
            }else{
                listPaires.setItems(FXCollections.observableList(listePairesARemplir.subList(newValue*10, this.listeEchange.size())));
            }
        }
    }

    public void pressedButtonMinusEchange(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber.getText()) - 1;
        if(newValue*10 < listePairesARemplir.size() && newValue != 0){
            pageNumber.setText("" + newValue);
            if(newValue*10 + 10 < listeEchange.size()){
                listPaires.setItems(FXCollections.observableList(listePairesARemplir.subList((newValue-1)*10,(newValue-1)*10 + 10)));
            }
        }
    }
}
