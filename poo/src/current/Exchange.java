package current;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Exchange implements Serializable{
    private Person host;
    private Person guest;
    private String libelle;

    private double affinityScore = DEFAULT_AFFINITY_SCORE;
    private static final double DEFAULT_AFFINITY_SCORE = 10.0;

    public boolean affected = false ;

    // CONSTRUCTORS 
    public Exchange(Person host, Person guest) {
        this.host = host;
        this.guest = guest;
        this.libelle = "" + LocalDate.now().getYear() + "_" + guest.getShortCountry() + guest.getID() + "->" + host.getShortCountry() + host.getID();
    }

    // GETTERS

    public Person getHost() {
        return this.host;
    }

    public Person getGuest() {
        return this.guest;
    }

    public double getAffinityScore() {
        return this.affinityScore;
    }

    // Change the affinity score of the exchange by adding a value (int) following the ratio of the criteria.
    public void changeScore(int value, Criteria criteria) {
        // No Integer.MAX_VALUE to avoid problems, not needed
        if (criteria.isMandatory) value+=9999;
        this.affinityScore += value * criteria.getRatio() ; // Default ratio is 1.0 
    }

    // Multiply the affinity score by a factor (double)
    public void changeScore(double value, Criteria criteria) {
        if (criteria.isMandatory) value+=9999;
        this.affinityScore *= (value * criteria.getRatio());
    }

    // Compatibility check
    // Outdated method, but kept for compatibility with the previous version.
    // May be called in the case where a Criteria is mandatory and does not allow the exchange to be made.

    public boolean isCompatible() {
        // Gestion des animaux
        String hostHasAnimal = this.host.getCriteriaValue(Criteria.HOST_HAS_ANIMAL);
        String guestAllergy = this.guest.getCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY);

        if ("true".equals(guestAllergy) && "true".equals(hostHasAnimal)) {
            return false;
        }

        // Gestion du genre
        String hostPrefGender = this.host.getCriteriaValue(Criteria.PAIR_GENDER);
        String guestGender = this.guest.getCriteriaValue(Criteria.GENDER);
        if (!hostPrefGender.equals(guestGender)) {
            return false;
        }

        String hostHobbies = this.host.getCriteriaValue(Criteria.NEED_ONE_HOBBY);
        String guestHobbies = this.guest.getCriteriaValue(Criteria.NEED_ONE_HOBBY);
        if(!this.host.getHobbies().isEmpty() && !this.guest.getHobbies().isEmpty() && (hostHobbies.equals("true") || guestHobbies.equals("true")) && countCommonHobbies() < 1){
            return false;
        }
        return true;
    }

    // Évalue l'affinité entre le host et le guest
    // Cette méthode se base sur la version 3 des graphes.
    // Elle est adaptée du Python.

    public double evaluateAffinity() {
        // Resseting affinity score
        this.affinityScore = DEFAULT_AFFINITY_SCORE; 
        // Following handlers treat "boolean" preferences
        // If it is true, a criteria is not fulfilled, following in a score penality

        // Food differences
        if (foodHandler()) changeScore(10, Criteria.GUEST_FOOD_CONSTRAINT);

        // Animal differences
        if (animalHandler()) changeScore(10, Criteria.GUEST_ANIMAL_ALLERGY);

        // Do they need at least one common hobby?
        if (oneHobbyHandler()) changeScore(10, Criteria.NEED_ONE_HOBBY);

        // History check
        // True means they have been together before
        // False means they have never been

        String history = historyHandler();
        // Lowering the score by a lot if the two wanted the same
        if (history.equals("sameX2")) changeScore(0.1, Criteria.HISTORY);

        // Lowering the score by a bit if one of the two wanted the same and the other doesn't mind
        if (history.equals("sameX1")) changeScore(0.7, Criteria.HISTORY);
        
        // Raising it by a ton if one of the two wanted another person
        // Criteria has two mandatory modes so we have to do the mandatoriness in the parameters 
        if (history.equals("other")) changeScore(5010, Criteria.HISTORY);

        // Other history results are not important. We'll skip
        
        // Age difference
        this.affinityScore += (int) Math.round(this.birthDateHandler() * 10);

        // Gender compatibility
        if (hostGenderHandler()) changeScore(1.5, Criteria.PAIR_GENDER);
        if (guestGenderHandler()) changeScore(1.5, Criteria.GENDER);

        // Lowering the score based on the number of common hobbies on a progressive scale
        // The more common hobbies, the lower the score
        this.affinityScore *= Math.pow(0.85, this.countCommonHobbies());

        // Rounding the score to two decimals
        this.affinityScore = Math.round(this.affinityScore * 100.0) / 100.0;
        return this.affinityScore;
    }

    // Certains pays ont des règles spécifiques
    // Par exemple, un étudiant français doit avoir au moins un critère satisfait avec 
    // son pair car sinon le risque de cassure ets trop important.

    //Donne le nombre de centre d'interêt en commun
    //Dans le cadre du critère "NEED_ONE_HOBBY"

    // CALCUL
    public int countCommonHobbies(){
        ArrayList<String> hostHobbies = this.host.getHobbies();
        ArrayList<String> guestHobbies = this.guest.getHobbies();
        int commonHobbies = 0;
        for (String hobby : hostHobbies) {
            if (guestHobbies.contains(hobby)) {
                commonHobbies++;
            }
        }
        return commonHobbies;
    }

    public double birthDateHandler() {
        String hostBirth = this.host.getCriteriaValue(Criteria.BIRTH_DATE);
        String guestBirth = this.guest.getCriteriaValue(Criteria.BIRTH_DATE);
        if (hostBirth != null && guestBirth != null && !hostBirth.isEmpty() && !guestBirth.isEmpty()) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDate today = LocalDate.now();
            LocalDate hostDate = LocalDate.parse(hostBirth, formatter);
            LocalDate guestDate = LocalDate.parse(guestBirth, formatter);

            int hostAge = Period.between(hostDate, today).getYears();
            int guestAge = Period.between(guestDate, today).getYears();
            double ageMoyen = (hostAge + guestAge) / 2.0;

            int diffMois = Math.abs((hostDate.getYear() - guestDate.getYear()) * 12 + (hostDate.getMonthValue() - guestDate.getMonthValue()));

            double scoreAge = 0;
            if (diffMois <= 18) {
                scoreAge += (diffMois / 12.0) * Math.pow(0.9, ageMoyen);
                scoreAge *= 0.9;
            } else {
                scoreAge += (diffMois / 12.0) * Math.pow(0.9, ageMoyen);
                scoreAge *= 1.5;
            }
            return scoreAge;
            // pondération arbitraire
        }
        return 0.0;
    }

    // The following methods return true if the criteria is respected, false otherwise.
    // They are used to evaluate the compatibility of the exchange and their result is used to calculate the affinity score.
    // They are also used to display the compatibility of the exchange.

    public boolean oneHobbyHandler() {
        String hostRule = this.host.getCriteriaValue(Criteria.NEED_ONE_HOBBY);
        String guestRule = this.guest.getCriteriaValue(Criteria.NEED_ONE_HOBBY);    

        if ("true".equals(hostRule) || "true".equals(guestRule)) {
            return this.countCommonHobbies() < 1;
        }
        return false;
    }

    public boolean animalHandler() {
        String hostHasAnimal = this.host.getCriteriaValue(Criteria.HOST_HAS_ANIMAL);
        String guestAllergy = this.guest.getCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY);

        if ("true".equals(guestAllergy) && "true".equals(hostHasAnimal)) {
            return true;
        }
        return false;
    }

    public boolean hostGenderHandler() {
        String hostPrefGender = this.host.getCriteriaValue(Criteria.PAIR_GENDER);
        String guestGender = this.guest.getCriteriaValue(Criteria.GENDER);
        try {
            if (!hostPrefGender.equals(guestGender)) {
                return true;
            }
        } catch (NullPointerException e) {
            // Si l'un des critères n'est pas défini, on considère que c'est compatible
            return false;
        }

        return false;
    }

    public boolean guestGenderHandler() {
        String guestPrefGender = this.guest.getCriteriaValue(Criteria.PAIR_GENDER);
        String hostGender = this.host.getCriteriaValue(Criteria.GENDER);
        try {
            if (!guestPrefGender.equals(hostGender)) {
                return true;
            }
        } catch (NullPointerException e) {
            // Si l'un des critères n'est pas défini, on considère que c'est compatible
            return false;
        }
        return false;
    }

    public boolean foodHandler() {
        String hostFood = this.host.getCriteriaValue(Criteria.HOST_FOOD);
        String guestFood = this.guest.getCriteriaValue(Criteria.GUEST_FOOD_CONSTRAINT);
        try {
            if (!hostFood.equals(guestFood)) {
                return true;
            }
        } catch (NullPointerException e) {
            // Si l'un des critères n'est pas défini, on considère que c'est compatible
            return false;
        }
        return false;
    }

    // Returning the preference if at least one of the two persons expressed it
    // Used after in comparison to the serialized history
    public String pastPreferences() {
        // Value of the exchange preference 
        String res = "" ;

        String guestHistoryPreference = this.getGuest().getCriteriaValue(Criteria.HISTORY);
        String hostHistoryPreference = this.getHost().getCriteriaValue(Criteria.HISTORY);

        // Both want "same"
        if (guestHistoryPreference.equals("same") && hostHistoryPreference.equals("same")) {
            res = "sameX2";
        }
        // If one prefers being with the same and the other doesn't want another person, it will be same for the two
        else if (guestHistoryPreference.equals("same") && !hostHistoryPreference.equals("other") ||
                hostHistoryPreference.equals("same") && !guestHistoryPreference.equals("other")) {
            res = "sameX1";
        }
        // If one prefers other, it will be other for the two
        else if (guestHistoryPreference.equals("other") || hostHistoryPreference.equals("other")) {
            res = "other";
        }

        // At the end, it's empty, same, or other
        return res ;
    }

    // Returning a string qualifying the history handling (empty, same, other)
    public String historyHandler() {
        for (Exchange e : PeopleManager.history) {
            // They have been together before ?
            if ((this.areThereSamePeople(e)) && (this.pastPreferences().equals("sameX1"))) {
                return "sameX1";
            }
            if ((this.areThereSamePeople(e)) && (this.pastPreferences().equals("sameX2"))) {
                return "sameX2";
            }
            if ((this.areThereSamePeople(e)) && (this.pastPreferences().equals("other"))) {
                return "other";
            }
        }
        // They have never been together before, then it doesn't matter, it's skipped anyway
        return "" ;
    }

    // Checking if the same people are featured in the other exchange, in the same roles or reverted
    public boolean areThereSamePeople(Exchange other) {
        if (other == null) return false;
        // Same host/guest or inverted host/guest
        boolean direct = this.getHost().getID() == other.getHost().getID() &&
                        this.getGuest().getID() == other.getGuest().getID();
        boolean inverse = this.getHost().getID() == other.getGuest().getID() &&
                        this.getGuest().getID() == other.getHost().getID();
        return direct || inverse;
    }

    // DISPLAY
    public String toBigString() {
        this.evaluateAffinity();
        String res = "Exchange featuring [" +
                    "host: " + this.host.tinyToString() +
                    ", guest: " + this.guest.tinyToString() ;
        if (this.libelle != null && !this.libelle.isEmpty()) {
            res+=", libelle: '" + this.libelle + '\'' +
                    ']';
        } else {
            res += ']';
        }
        return res+= " with a affinity score valued at: " + this.affinityScore + ".";
    }

    public String toTinyString() {
        this.evaluateAffinity();
        return this.libelle ; 
    }

    public String toString() {
        return this.toTinyString()+":"+this.getAffinityScore();
    }
}