package current ;

// Main example of usage
public class Main {
    public static void main(String[] args) {
        PeopleManager handler = new PeopleManager("HalfStack") {};
        handler.updateLocalHistory(); // 1. Charger l'historique AVANT tout
        handler.readCSV();
        handler.sortByCountry();

        handler.firstWillVisitSecond(2023, "poland", "italy");
        handler.firstWillVisitSecond(2023, "germany", "italy");
        handler.firstWillVisitSecond(2024, "poland", "italy");
        handler.firstWillVisitSecond(2025, "germany", "italy");

        handler.createVisits(); // 2. Calculs avec historique figé
        
        handler.serializeExchanges(); // 3. Mise à jour de l'historique APRÈS tous les calculs
        handler.exportCSV();
    }
}