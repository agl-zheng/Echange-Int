import java.util.HashMap;
import java.util.Map;

// Qu'est-ce qu'une personne ?
// Une personne est un hôte ou un invité dans un échange, qui peut être l'un ou l'autre.
public class Person {
    private String firstName;
    private String lastName;
    private Map<Criteria, String> criteriaValues;

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.criteriaValues = new HashMap<>();
    }

    // Associer une valeur à un critère
    public void setCriteriaValue(Criteria criteria, String value) {
        criteriaValues.put(criteria, value);
    }

    // Récupérer la valeur d'un critère
    public String getCriteriaValue(Criteria criteria) {
        return criteriaValues.get(criteria);
    }

    @Override
    public String toString() {
        return "Person{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", criteriaValues=" + criteriaValues +
                '}';
    }
}