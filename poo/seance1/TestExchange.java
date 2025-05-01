import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TestExchange {

    public static void main(String[] args) {
        

        //Instanciation de deux objets Personne
        Person alice = new Person("Alice", "Smith");
        Person bob = new Person("Bob", "Bob");
        Exchange exchange = new Exchange(alice,bob);
        
        //Test avec une configuration de critère
        alice.addCriteriaValue(Criteria.HOST_HAS_ANIMAL,"true");
        bob.addCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY,"true");
        alice.addCriteriaValue(Criteria.PREFERENCE_GENDER,"Male");
        bob.addCriteriaValue(Criteria.GENDER,"Male");
        
        assertFalse(exchange.isCompatible());

        //Test avec une deuxième configuration
        alice.addCriteriaValue(Criteria.HOST_HAS_ANIMAL,"false");
        bob.addCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY,"true");
        alice.addCriteriaValue(Criteria.PREFERENCE_GENDER,"Female");
        bob.addCriteriaValue(Criteria.GENDER,"Male");

        assertFalse(exchange.isCompatible());

        //Test avec une troisème configuration
        alice.addCriteriaValue(Criteria.HOST_HAS_ANIMAL,"false");
        bob.addCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY,"true");
        alice.addCriteriaValue(Criteria.PREFERENCE_GENDER,"Male");
        bob.addCriteriaValue(Criteria.GENDER,"Male");

        assertTrue(exchange.isCompatible());

    }
}