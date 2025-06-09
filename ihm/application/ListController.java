package application;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;

public class ListController {

    @FXML
    private ListView<String> listHisto;
    @FXML
    private ListView<String> listHistoAccueil;
    @FXML
    private ListView<String> listEnCoursAccueil;
    @FXML
    private ListView<String> listEnCours;
    @FXML
    private ListView<String> listPaires;
    @FXML
    private Label pageNumber;
    @FXML
    private Label pageNumber1;
    @FXML
    private Label pageNumber2;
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
    @FXML
    private Pane modifPage;
    @FXML
    private Button buttonModif;


    private ArrayList<String> listeEchange = new ArrayList<>();
    private ArrayList<String> listEchangeEnCours = new ArrayList<>();
    private ExpandingCell currentlyExpandedCell = null;
    private List<CountryVisit> CountryVisitList;

    private List<Exchange> listePairesExchanges = new ArrayList<>();
    private List<String> listePairesString = new ArrayList<>();

    public void initialize() {
        PeopleManager handler = new PeopleManager("StackOfStudents");
        PeopleManager.alwaysCheckCSVInputs = false;
        handler.readCSV();
        handler.sortByCountry();

        this.initStringList(handler);
        this.homeList();

        listHistoAccueil.setCellFactory(list -> new ExpandingCell(this, true));
        listEnCoursAccueil.setCellFactory(list -> new ExpandingCell(this, true));
        listHisto.setCellFactory(list -> new ExpandingCell(this, true));
        listPaires.setCellFactory(list -> new ExpandingCell(this, false ));
        listEnCours.setCellFactory(list -> new ExpandingCell(this, true ));


        home.setVisible(true);
        echange.setVisible(false);
        histo.setVisible(false);
        enCours.setVisible(false);
        modifPage.setVisible(false);
    }

    public void initStringList(PeopleManager handler){
        CountryVisitList = handler.getCountryVisitsFromHistory();

        for(CountryVisit temp : CountryVisitList){
            if(temp.getYear() == LocalDate.now().getYear()){
                listEchangeEnCours.add(temp.toSimpleString());
            }else{
                listeEchange.add(temp.toSimpleString());
            }
        }
    }

    public void homeList(){
        if(listeEchange.size()<3){
            listHistoAccueil.setItems(FXCollections.observableList(listeEchange.subList(0, listeEchange.size())));
        }else{
            listHistoAccueil.setItems(FXCollections.observableList(listeEchange.subList(0, 3)));
        }
        if(listEchangeEnCours.size()<3){
            listEnCoursAccueil.setItems(FXCollections.observableList(listEchangeEnCours.subList(0, listEchangeEnCours.size())));
        }else{
            listEnCoursAccueil.setItems(FXCollections.observableList(listEchangeEnCours.subList(0, 3)));
        }
    }

    
    public void buttonHome(ActionEvent event) {
        home.setVisible(true);
        echange.setVisible(false);
        histo.setVisible(false);
        enCours.setVisible(false);
        modifPage.setVisible(false);
        resetExpendingCell(currentlyExpandedCell);
        homeList();
    }

    public void buttonHisto(ActionEvent event) {
        pageNumber.setText("0");
        this.pressedButtonPlusHisto(event);
        home.setVisible(false);
        echange.setVisible(false);
        histo.setVisible(true);
        enCours.setVisible(false);
        modifPage.setVisible(false);
        resetExpendingCell(currentlyExpandedCell);
    }

    public void buttonEnCours(ActionEvent event) {
        pageNumber2.setText("0");
        pressedButtonPlusEnCours(event);
        home.setVisible(false);
        echange.setVisible(false);
        histo.setVisible(false);
        enCours.setVisible(true);
        modifPage.setVisible(false);
        resetExpendingCell(currentlyExpandedCell);
    }

    public void buttonEchange(ActionEvent event,String nomEchangeSelect){
        CountryVisit cv = ProcessPooIhm.retriveCountryVisitOfSimpleString(nomEchangeSelect, CountryVisitList);
        listePairesExchanges = PeopleManager.getExchangeOfCountryvisit(cv);
        listePairesString = ProcessPooIhm.exchListToStrings(listePairesExchanges);
        pageNumber1.setText("0");
        pressedButtonPlusEchange(event);
        home.setVisible(false);
        echange.setVisible(true);
        histo.setVisible(false);
        enCours.setVisible(false);
        modifPage.setVisible(false);

        nomEchange.setText(nomEchangeSelect);
        if(cv.getYear() == LocalDate.now().getYear()){// à remplacer par une foction qui verifie si c'est un echange en cours
             buttonModif.setVisible(true);
        }else{
            buttonModif.setVisible(false);
        }
        resetExpendingCell(currentlyExpandedCell);
    }

    public void buttonRetour(ActionEvent event){
        pageNumber1.setText("0");
        pressedButtonPlusEchange(event);
        home.setVisible(false);
        echange.setVisible(true);
        histo.setVisible(false);
        enCours.setVisible(false);
        modifPage.setVisible(false);

        nomEchange.setText(currentlyExpandedCell.getTitleLabel());
    }

    public void buttonModifier(ActionEvent event){
        home.setVisible(false);
        echange.setVisible(false);
        histo.setVisible(false);
        enCours.setVisible(false);
        modifPage.setVisible(true);
    }

    public void pressedButtonPlusHisto(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber.getText());
        if(newValue*10 < listeEchange.size()){
            pageNumber.setText("" + (newValue + 1));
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
        if(newValue*10 < listeEchange.size() && newValue > 0){
            pageNumber.setText("" + newValue);
            if(newValue*10 + 10 < listeEchange.size()){
                listHisto.setItems(FXCollections.observableList(listeEchange.subList((newValue)*10 - 10,(newValue)*10)));
            }
        }
        resetExpendingCell(currentlyExpandedCell);
    }

    public void pressedButtonPlusEnCours(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber2.getText());
        if(newValue*10 < listEchangeEnCours.size()){
            pageNumber2.setText("" + (newValue + 1));
            if(newValue*10 + 10 < listEchangeEnCours.size()){
                listEnCours.setItems(FXCollections.observableList(listEchangeEnCours.subList(newValue*10, newValue*10 + 10)));
            }else{
                listEnCours.setItems(FXCollections.observableList(listEchangeEnCours.subList(newValue*10, this.listEchangeEnCours.size())));
            }
        }
        resetExpendingCell(currentlyExpandedCell);
    }

    public void pressedButtonMinusEnCours(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber2.getText()) - 1;
        if(newValue*10 < listEchangeEnCours.size() && newValue > 0){
            pageNumber2.setText("" + newValue);
            if(newValue*10 + 10 < listEchangeEnCours.size()){
                listEnCours.setItems(FXCollections.observableList(listEchangeEnCours.subList((newValue)*10 - 10,(newValue)*10)));
            }
        }
        resetExpendingCell(currentlyExpandedCell);
    }

    public void pressedButtonPlusEchange(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber1.getText());
        if(newValue*10 < listePairesExchanges.size()){
            pageNumber1.setText("" + (newValue + 1));
            if(newValue*10 + 10 < listePairesExchanges.size()){
                listPaires.setItems(FXCollections.observableList(listePairesString.subList(newValue*10, newValue*10 + 10)));
            }else{
                listPaires.setItems(FXCollections.observableList(listePairesString.subList(newValue*10, this.listePairesString.size())));
            }
        }
        resetExpendingCell(currentlyExpandedCell);
    }

    public void pressedButtonMinusEchange(ActionEvent event) {
        int newValue = Integer.parseInt(pageNumber1.getText()) - 1;
        if(newValue*10 < listePairesExchanges.size() && newValue > 0){
            pageNumber1.setText("" + newValue);
            if(newValue*10 + 10 < listePairesExchanges.size()){
                listPaires.setItems(FXCollections.observableList(listePairesString.subList((newValue)*10 - 10,(newValue)*10)));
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
