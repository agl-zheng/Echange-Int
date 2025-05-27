package current;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ExchangeTest {

    private Person alice;
    private Person bob;
    private Exchange e1;

    @BeforeEach
    public void initTest() {
        alice = new Person("Astana", "Nur-sultan");
        bob = new Person("Bob", "Marley");
        e1 = new Exchange(alice, bob);
    }

    @Test
    public void testTheyLikeMusic() {
        e1.evaluateAffinity();
        assertTrue(e1.getAffinityScore()==10.0);

        bob.addHobby("Reggae");
        alice.addHobby("Reggae");
        e1.evaluateAffinity();
        assertTrue(e1.getAffinityScore()==8.5);
    }

    @Test
    public void testOneHobby() {
        alice.addCriteriaValue(Criteria.COUNTRY_OF_ORIGIN, "France");
        e1.evaluateAffinity();
        assertTrue(e1.getAffinityScore()==1020.0);

        bob.addHobby("Jamaica");
        alice.addHobby("Jamaica");
        e1.evaluateAffinity();
        assertTrue(e1.getAffinityScore()==8.5);
    }

    @Test
    public void testGender() {
        alice.addCriteriaValue(Criteria.PAIR_GENDER, "female");
        bob.addCriteriaValue(Criteria.GENDER, "male");
        e1.evaluateAffinity();
        assertTrue(e1.getAffinityScore()==15.0);

        bob.addCriteriaValue(Criteria.PAIR_GENDER, "male");
        e1.evaluateAffinity();
        assertTrue(e1.getAffinityScore()==22.5);

        bob.addCriteriaValue(Criteria.GENDER, "female");
        e1.evaluateAffinity();
        assertTrue(e1.getAffinityScore()==15.0);
    }
}