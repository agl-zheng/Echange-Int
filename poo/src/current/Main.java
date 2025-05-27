package current;

public class Main {
    public static void main(String[] args) {
        // Classe anonyme concrète pour instancier PersonHandler
        PeopleManager handler = new PeopleManager("HalfStack") {};
        handler.readCSV();
        //PeopleManager.displayPeople(handler.rawPeople);

        handler.sortByCountry();
        //System.out.println(handler.peopleByCountry);

        handler.firstWillVisitSecond("denmark", "japan");
        //handler.firstWillVisitSecond("germany", "morocco");
        System.out.println(handler.countriesAssociations);

        handler.associateScores();
        for (CountryVisit visit : handler.countriesVisits) {
            System.out.println(visit);
            System.out.println(visit.getBestExchanges());
        }

        //System.out.println(handler.exchangeValues);
    }
}