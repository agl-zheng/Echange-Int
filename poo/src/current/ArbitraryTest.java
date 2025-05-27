package current;

// Cette classe est un test visuel arbitraire.
public class ArbitraryTest {
    public static void main(String[] args){

        Person alice = new Person("Alice", "Smith");
        Person bob = new Person("Bob", "Marley");
        Exchange e1 = new Exchange(alice, bob);
        System.out.println(e1);
        alice.addCriteriaValue(Criteria.PAIR_GENDER, "female");
        bob.addCriteriaValue(Criteria.GENDER, "male");
        System.out.println(e1);
        
        bob.addCriteriaValue(Criteria.GENDER, "female");
        // bob.addHobby("Reggae");
        // alice.addHobby("Reggae");
        //bob.addCriteriaValue(Criteria.BIRTH_DATE, "2021-07-15");
        System.out.println(e1);

        // On voit que l'échange est dynamique et la personne changéee dans sa classe l'est aussi dans l'échange.
    }
}
