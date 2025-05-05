import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestPerson {
    public static void main(String[] args) {
        // Instanciation d'objets Personne
        Person alice = new Person("Alice", "Smith");
        alice.addCriteriaValue(Criteria.HOST_HAS_ANIMAL,"true");
        alice.addCriteriaValue(Criteria.PREFERENCE_GENDER,"Female");
        alice.addCriteriaValue(Criteria.DATE_OF_BIRTH,"2006-04-12");
        
        Person bob = new Person("Alice", "Smith");
        bob.addCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY,"fasle");
        bob.addCriteriaValue(Criteria.GENDER,"Male");
        bob.addCriteriaValue(Criteria.COUNTRY_OF_ORIGIN,"France");
        
        //Tests de la fonction permettant l'affichage de Person
        assertEquals("Person {  firstName='Alice', lastName='Smith', criteriaValues =  [PREFERENCE_GENDER : Female ; HOST_HAS_ANIMAL : true ; DATE_OF_BIRTH : 2006-04-12 ; ]}",alice.toString());
        assertEquals("Person {  firstName='Alice', lastName='Smith', criteriaValues =  [GUEST_ANIMAL_ALLERGY : fasle ; GENDER : Male ; COUNTRY_OF_ORIGIN : France ; ]}",bob.toString());    
    }
}