package current;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public enum Criteria {
    GUEST_ANIMAL_ALLERGY('B'),
    HOST_HAS_ANIMAL('B'),
    PREFERENCE_GENDER('T'),
    GENDER('T'),
    DATE_OF_BIRTH('D'),
    COUNTRY_OF_ORIGIN('T'),
    NEED_ONE_HOBBY('B');

    private final char type; // Type du critère : 'B', 'T', 'N', ou 'D'

    Criteria(char type) {
        this.type = type;
    }

    public char getType() {
        return this.type;
    }

    // Gestion validité

    // On cherche ::
    // validites ::
    // incoherences :: (allergique mais j'ai un animal)
    // 
    // Cette fonction vérifie si le type de la valeur associée au critère est valide.

    public static boolean isCriteriaTypeValid(Criteria criteria, String value) {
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

    public static boolean isCriteriaValueValid(Criteria criteria, String value) {
        value = value.toLowerCase(); // on met tout en minuscule
        switch(criteria) {
            case PREFERENCE_GENDER:
                return value.equals("male") || value.equals("female") || value.equals("other");
            case GENDER:
                return value.equals("male") || value.equals("female") || value.equals("other");
            case DATE_OF_BIRTH:
            boolean isEighteenOrOlder;
                try {   //Cette partie gestion d'excception est plutôt à mettre lors de l'entrée des données.
                    return LocalDate.now().until(LocalDate.parse(value)).getYears() >= 18;
                } catch (DateTimeParseException e) {
                    System.out.println("Format Invaaalide,utilisez le format suivant yyyy-MM-dd."); 
                    return false;
                }
        }
        return true ;
    }
}