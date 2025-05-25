package current;

// Cette classe est un test visuel arbitraire.
public class ArbitraryTest {
    public static void main(String[] args){

        Person alice = new Person("Alice", "Smith");
        alice.addCriteriaValue(Criteria.HOST_HAS_ANIMAL, "true");
        alice.addCriteriaValue(Criteria.PAIR_GENDER, "Female");
        alice.addCriteriaValue(Criteria.COUNTRY_OF_ORIGIN, "France");
        //System.out.println(alice.criteriaToString());

        Person bob = new Person("Bob", "Marley");
        Exchange e1 = new Exchange(alice, bob);
        System.out.println(e1);
        bob.setLastName("Dupont");
        bob.addHobby("Reggae");
        alice.addHobby("Reggae");
        System.out.println(e1);

        // On voit que l'échange est dynamique et la personne changéee dans sa classe l'est aussi dans l'échange.
    }
}
