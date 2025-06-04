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
    private ListView<String> listEnCoursAccueil1;
    @FXML
    private ListView<String> listEnCours;
    @FXML
    private ListView<String> listPaires;
    @FXML
    private Label pageNumber;
    @FXML
    private Label pageNumber1;
    @FXML
    private Pane home;
    @FXML
    private VBox echange;
    @FXML
    private VBox histo;
    @FXML
    private VBox enCours;
    @FXML
    private Label nomEchange;

    private ArrayList<String> listeEchange = new ArrayList<>();
    private ArrayList<String> listePairesARemplir = new ArrayList<>();
    private ExpandingCell currentlyExpandedCell = null;

    public void initialize() {
        this.fillListEchange();
        this.fillListPaires();
        
        listHistoAccueil.setItems(FXCollections.observableList(listeEchange.subList(0, 4)));
        listEnCoursAccueil1.setItems(FXCollections.observableList(listeEchange.subList(0, 4)));


        listHistoAccueil.setCellFactory(list -> new ExpandingCell(this, true));
        listEnCoursAccueil1.setCellFactory(list -> new ExpandingCell(this, true));
        listHisto.setCellFactory(list -> new ExpandingCell(this, true));
        listPaires.setCellFactory(list -> new ExpandingCell(this, false ));
        listEnCours.setCellFactory(list -> new ExpandingCell(this, true ));


        home.setVisible(true);
        echange.setVisible(false);
        histo.setVisible(false);
        enCours.setVisible(false);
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
        home.setVisible(true);
        echange.setVisible(false);
        histo.setVisible(false);
        enCours.setVisible(false);
        resetExpendingCell(currentlyExpandedCell);
        listHistoAccueil.setItems(FXCollections.observableList(listeEchange.subList(0, 4)));
        listEnCoursAccueil1.setItems(FXCollections.observableList(listeEchange.subList(0, 4)));
    }

    public void buttonHisto(ActionEvent event) {
        pageNumber.setText("1");
        listHisto.setItems(FXCollections.observableList(listeEchange.subList(0, 10)));
        home.setVisible(false);
        echange.setVisible(false);
        histo.setVisible(true);
        enCours.setVisible(false);
        resetExpendingCell(currentlyExpandedCell);
    }

    public void buttonEnCours(ActionEvent event) {
        pageNumber.setText("1");
        listEnCours.setItems(FXCollections.observableList(listeEchange.subList(0, 10)));//TODO à modifier
        home.setVisible(false);
        echange.setVisible(false);
        histo.setVisible(false);
        enCours.setVisible(true);
        resetExpendingCell(currentlyExpandedCell);
    }

    public void buttonEchange(ActionEvent event,String nomEchangeSelect){
        listPaires.setItems(FXCollections.observableList(listePairesARemplir.subList(0, 10)));
        pageNumber1.setText("1");
        home.setVisible(false);
        echange.setVisible(true);
        histo.setVisible(false);
        enCours.setVisible(false);
        nomEchange.setText(nomEchangeSelect);
        resetExpendingCell(currentlyExpandedCell);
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
        resetExpendingCell(currentlyExpandedCell);
    }

    public void pressedButtonMinusHisto(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber.getText()) - 1;
        if(newValue*10 < listeEchange.size() && newValue != 0){
            pageNumber.setText("" + newValue);
            if(newValue*10 + 10 < listeEchange.size()){
                listHisto.setItems(FXCollections.observableList(listeEchange.subList((newValue-1)*10,(newValue-1)*10 + 10)));
            }
        }
        resetExpendingCell(currentlyExpandedCell);
    }

    public void pressedButtonPlusEchange(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber1.getText()) + 1;
        if(newValue*10 < listePairesARemplir.size()){
            pageNumber1.setText("" + newValue);
            if(newValue*10 + 10 < listeEchange.size()){
                listPaires.setItems(FXCollections.observableList(listePairesARemplir.subList(newValue*10, newValue*10 + 10)));
            }else{
                listPaires.setItems(FXCollections.observableList(listePairesARemplir.subList(newValue*10, this.listeEchange.size())));
            }
        }
        resetExpendingCell(currentlyExpandedCell);
    }

    public void pressedButtonMinusEchange(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber1.getText()) - 1;
        if(newValue*10 < listePairesARemplir.size() && newValue != 0){
            pageNumber1.setText("" + newValue);
            if(newValue*10 + 10 < listeEchange.size()){
                listPaires.setItems(FXCollections.observableList(listePairesARemplir.subList((newValue-1)*10,(newValue-1)*10 + 10)));
            }
        }
        resetExpendingCell(currentlyExpandedCell);
    }

    public void registerExpandedCell(ExpandingCell cell) {
        if (currentlyExpandedCell != null && currentlyExpandedCell != cell) {
            currentlyExpandedCell.unToggleExpanded(); // Ferme l’ancienne cellule
        }
        currentlyExpandedCell = cell;
    }
    
    public void resetExpendingCell(ExpandingCell cell){
        if (currentlyExpandedCell != null) {
            currentlyExpandedCell.unToggleExpanded(); // Ferme l’ancienne cellule
        }
    }
}
