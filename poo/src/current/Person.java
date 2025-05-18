package current;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;

// Qu'est-ce qu'une personne ?
// Une personne est un hôte ou un invité dans un échange, qui peut être l'un ou l'autre.

public class Person {
    // Nom et prénom
    private String firstName;
    private String lastName;

    // La date de naissance est stockée dans les critères

    // Dictionnaire de critères associés à leur valeur stockée en chaîne de caractère
    private Map<Criteria, String> criteriaValues;

    // Liste contennant les passions 
    private ArrayList<String> hobby;
    
    // Constructeur de Person avec nom et prénom
    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.criteriaValues = new HashMap<>();
        this.hobby = new ArrayList<String>();
    }

    // Associer une valeur à un critère
    public void addCriteriaValue(Criteria criteria, String value) {
        this.criteriaValues.put(criteria, value);
    }
    
    //Ajout un nouveau Hobby
    public void addHobby(String criteria) {
        this.hobby.add(criteria);
    }

    // Récupérer la valeur d'un critère
    public String getCriteriaValue(Criteria criteria) {
        return this.criteriaValues.get(criteria);
    }
    
    // Renvoie la liste des hobbies
    public ArrayList<String> getHobby(){
        return this.hobby;
    }

    // Renvoie sous la forme d'une chaine de caractères les critères et les valeurs de la Person
    public String criteriaToString(){
        String res = " [";
        Set<Criteria> criteriaKeys= this.criteriaValues.keySet();
        for(Criteria i:criteriaKeys){
            res += i +" : " + this.criteriaValues.get(i) + " ; ";
        }
        return res + "]"; 
    }

    public String hobbyToString(){
        String res = "[";
        for(String i:this.hobby){
            res += i + " ; ";
        }
        return res + "]"; 
    }

    // Modélisation de la personne
    @Override
    public String toString(){
        return "Person { " +
                " firstName='" + this.firstName + '\'' +
                ", lastName='" + this.lastName + '\'' +
                ", \ncriteriaValues : " + this.criteriaToString() +
                ", •\nhobbies :" + this.hobbyToString() +
                '}';
    }

    // La gestion de la validité se trouve dans l'enum Criteria

    public boolean isThereIncoherence() {
        // On vérifie si la personne a un animal et est allergique
        String hostHasAnimal = this.getCriteriaValue(Criteria.HOST_HAS_ANIMAL);
        String guestAllergy = this.getCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY);

        if ("true".equals(guestAllergy) && "true".equals(hostHasAnimal)) {
            return true;
        }
        return false;
    }

    public String meetingSpecificCountryRules() {
        String country = this.getCriteriaValue(Criteria.COUNTRY_OF_ORIGIN).toUpperCase();

        try {
            SpecificCountryRule rule = SpecificCountryRule.valueOf(country);
            return rule.getRule();
        } catch (IllegalArgumentException e) {
            return "noRule"; // Aucun critère spécifique pour ce pays
        }
    }
}