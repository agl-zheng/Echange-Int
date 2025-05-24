package current;

public class Main {
    public static void main(String[] args) {
        // Classe anonyme concrète pour instancier PersonHandler
        PeopleManager handler = new PeopleManager() {};
        handler.readCSV();
        PeopleManager.displayPeople(handler.people);
    }
}