package current ;

// Main example of usage
public class GoodExample {
    public static void main(String[] args) {
        // Classe anonyme concrète pour instancier PersonHandler
        FXManager handler = new FXManager("HalfStack") {};
        handler.readCSV();
        //PeopleManager.displayPeople(handler.rawPeople);

        handler.sortByCountry();
        //System.out.println(handler.peopleByCountry);

        handler.firstWillVisitSecond(2023, "poland", "italy");
        handler.firstWillVisitSecond(2023, "germany", "italy");

        handler.firstWillVisitSecond(2024, "poland", "italy");
        handler.firstWillVisitSecond(2025, "germany", "italy");
        // handler.firstWillVisitSecond(2023, "japan", "iran");
        // handler.firstWillVisitSecond("germany", "morocco");
        handler.createVisits();
        for (CountryVisit visit : handler.countryVisits) {
            System.out.println(visit); 
        }
        handler.serializeExchanges();
        handler.exportCSV();

        // Mettre le noticing ?
        //System.out.println(PeopleManager.history);

        //handler.displayCurrentExchanges();
    }
}