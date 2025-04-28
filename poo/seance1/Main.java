public class Main {
    public static void main(String[] args) {
        // Créer un étudiant
        Person alice = new Person("Alice", "Smith");

        // Définir les critères pour Alice
        alice.setCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY, "true"); // Alice est allergique aux animaux
        alice.setCriteriaValue(Criteria.COUNTRY_OF_ORIGIN, "France");

        // Afficher les informations d'Alice
        System.out.println(alice);

        // Vérifier si Alice est allergique aux animaux
        String isAllergic = alice.getCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY);
        String country = alice.getCriteriaValue(Criteria.COUNTRY_OF_ORIGIN);
        System.out.println("Alice est allergique aux animaux ? " + isAllergic);
        System.out.println("Alice est de quel pays ? " + country);
    }
}