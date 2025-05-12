package current;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

// Qu'est-ce qu'une personne ?
// Une personne est un hôte ou un invité dans un échange, qui peut être l'un ou l'autre.

public class Person {
    // Nom et prénom
    private String firstName;
    private String lastName;

    // La date de naissance est stockée dans les critères

    // Dictionnaire de critères associés à leur valeur stockée en chaîne de caractère
    private Map<Criteria, String> criteriaValues;

    // Constructeur de Person avec nom et prénom
    public Person(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.criteriaValues = new HashMap<>();
    }

    // Associer une valeur à un critère
    public void addCriteriaValue(Criteria criteria, String value) {
        this.criteriaValues.put(criteria, value);
    }

    // Récupérer la valeur d'un critère
    public String getCriteriaValue(Criteria criteria) {
        return this.criteriaValues.get(criteria);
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

    // Modélisation de la personne
    @Override
    public String toString(){
        return "Person { " +
                " firstName='" + this.firstName + '\'' +
                ", lastName='" + this.lastName + '\'' +
                ", criteriaValues = " + this.criteriaToString() +
                '}';
    }

    // GESTION VALIDITE des criteres avec exception

    // On cherche ::
    // validites ::
    // incoherences :: (allergique mais j'ai un animal)
    // 
    // Cette fonction vérifie si le type de la valeur associée au critère est valide.

    public boolean isCriteriaTypeValid(Criteria criteria, String value) {
        char type = criteria.getType();
        switch(type) {
            case 'B':
                value = value.toLowerCase(); // on met tout en minuscule
                // On vérifie si la valeur est "true" ou "false"
                return value.equals("true") || value.equals("false");
            case 'T':
                return (value.length()>0); // TODO: Add validation for text criteria
            case 'N':
                try {
                    Integer.parseInt(value);
                    return true;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid number format: " + value);
                    System.out.println("Exception: " + e.getMessage());
                    return false;
                }
            case 'D':
        }
        return false;
    }

    //
    public boolean isCriteriaValueValid(Criteria criteria, String value) {
        value = value.toLowerCase(); // on met tout en minuscule
        switch(criteria) {
            case PREFERENCE_GENDER:
                return value.equals("male") || value.equals("female") || value.equals("other");
            case GENDER:
                return value.equals("male") || value.equals("female") || value.equals("other");
        }
        return true ;
    }

    public boolean isThereIncoherence() {
        // On vérifie si la personne a un animal et est allergique
        String hostHasAnimal = this.getCriteriaValue(Criteria.HOST_HAS_ANIMAL);
        String guestAllergy = this.getCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY);

        if ("true".equals(guestAllergy) && "true".equals(hostHasAnimal)) {
            return true;
        }
        return false;
    }


}