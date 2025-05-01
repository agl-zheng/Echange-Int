import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

// Qu'est-ce qu'une personne ?
// Une personne est un hôte ou un invité dans un échange, qui peut être l'un ou l'autre.
public class Person {
    private String firstName;
    private String lastName;
    private Map<Criteria, String> criteriaValues;
    // private LocalDateTime birhtDate;

    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        // this.birhtDate = birhtDate;
        this.criteriaValues = new HashMap<>();
    }

    // Associer une valeur à un critère
    public void addCriteriaValue(Criteria criteria, String value) {
        this.criteriaValues.put(criteria, value);
    }

    public void setCriteriaValue(Map<Criteria, String> criteria) {
        this.criteriaValues = criteria;
    }

    // Récupérer la valeur d'un critère
    public String getCriteriaValue(Criteria criteria) {
        return this.criteriaValues.get(criteria);
    }

    public String criteriaToString(){
        String res = " [";
        Set<Criteria> criteriaKeys= this.criteriaValues.keySet();
        for(Criteria i:criteriaKeys){
            res += i +" : " + this.criteriaValues.get(i) + " ; ";
        }
        return res + "]"; 
    }

    public boolean compatibleCriteria(String otherCriteria){
        return true;
    }


    @Override
    public String toString(){
        return "Person { " +
                " firstName='" + this.firstName + '\'' +
                ", lastName='" + this.lastName + '\'' +
                // ", birth date :" + this.birhtDate +  
                ", criteriaValues = " + this.criteriaToString() +
                '}';
    }
}