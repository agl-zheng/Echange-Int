package current;

public class Main {
    public static void main(String[] args) {
        // Classe anonyme concrète pour instancier PersonHandler
        PeopleManager handler = new PeopleManager("HalfStack") {};
        handler.readCSV();
        //PeopleManager.displayPeople(handler.rawPeople);

        handler.sortByCountry();
        //System.out.println(handler.peopleByCountry);

        handler.firstWillVisitSecond("spain", "poland");
        //handler.firstWillVisitSecond("germany", "morocco");
        System.out.println(handler.countriesAssociations);

        handler.createVisits();
        for (CountryVisit visit : handler.countriesVisits) {
            System.out.println(visit);
            System.out.println(visit.getBestExchangesBruteforce());
            System.out.println(visit.getBestExchangesGreedy());
        }

        //System.out.println(handler.exchangeValues);
    }
}