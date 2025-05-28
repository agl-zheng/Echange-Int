package current;

public class Main {
    public static void main(String[] args) {
        // Classe anonyme concrète pour instancier PersonHandler
        PeopleManager handler = new PeopleManager("StackOfStudents") {};
        handler.readCSV();
        //PeopleManager.displayPeople(handler.rawPeople);

        handler.sortByCountry();
        //System.out.println(handler.peopleByCountry);

        handler.firstWillVisitSecond("poland", "italy");
        handler.firstWillVisitSecond("germany", "italy");
        handler.firstWillVisitSecond("morocco", "italy");
        handler.createVisits();
        for (CountryVisit visit : handler.countriesVisits) {
            System.out.println(visit); 
        }

        //System.out.println(handler.exchangeValues);
    }
}