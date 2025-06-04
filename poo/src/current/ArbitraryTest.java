package current;

// This class is used to visually test the banPair and isBanned logic
public class ArbitraryTest {
    public static void main(String[] args) {
        PeopleManager handler = new PeopleManager("StackOfStudents");

        // Create two persons with manual IDs for testing
        Person alice = new Person("Alice", "Smith");
        Person bob = new Person("Bob", "Marley");
        Person charlie = new Person("Charlie", "Brown");

        // Suppose you have a way to set IDs manually for the test

        // Ban the pair Alice/Bob
        handler.banExchange(alice, bob);

        // Create exchanges
        Exchange e1 = new Exchange(alice, bob);
        Exchange e2 = new Exchange(alice, charlie);

        // Visual test: should print true for Alice/Bob, false for Alice/Charlie
        System.out.println("Is Alice/Bob banned? " + PeopleManager.isBanned(e1));      // true
        System.out.println("Is Alice/Charlie banned? " + PeopleManager.isBanned(e2));  // false

        // Try the reverse order
        Exchange e3 = new Exchange(bob, alice);
        System.out.println("Is Bob/Alice banned? " + PeopleManager.isBanned(e3));      // true
    }
}