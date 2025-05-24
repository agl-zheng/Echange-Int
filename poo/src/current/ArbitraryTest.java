package current;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;

// Cette classe est un test visuel arbitraire.
public class ArbitraryTest {

    public static void main(String[] args){

        Person alice = new Person("Alice", "Smith");
        alice.addCriteriaValue(Criteria.HOST_HAS_ANIMAL, "true");
        alice.addCriteriaValue(Criteria.PAIR_GENDER, "Female");
        alice.addCriteriaValue(Criteria.COUNTRY_OF_ORIGIN, "France");
        System.out.println(alice.criteriaToString());

        Person bob = new Person("Bob", "Marley");
        Exchange exchange = new Exchange(alice, bob);
        System.out.println(exchange.toString());
    }
}
