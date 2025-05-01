import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class TestPerson {
    public static void main(String[] args) {
        // Créer un étudiant
        // LocalDateTime naiss = new LocalDateTime();
        Person alice = new Person("Alice", "Smith");

        // Définir les critères pour Alice
        alice.addCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY, "true"); // Alice est allergique aux animaux
        alice.addCriteriaValue(Criteria.COUNTRY_OF_ORIGIN, "France");

        // Afficher les informations d'Alice
        System.out.println(alice + "");

        // Vérifier si Alice est allergique aux animaux
        // String isAllergic = alice.getCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY);
        // String country = alice.getCriteriaValue(Criteria.COUNTRY_OF_ORIGIN);
        // System.out.println("Alice est allergique aux animaux ? " + isAllergic);
        // System.out.println("Alice est de quel pays ? " + country);
    }
}