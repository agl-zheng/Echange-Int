package current;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Exchange {
    private Person host;
    private Person guest;
    private String libelle;

    private double affinityScore ;
    private static final double DEFAULT_AFFINITY_SCORE = 10.0;

    // CONSTRUCTORS 
    public Exchange(Person host, Person guest) {
        this(host,guest,"");
    }

    public Exchange(Person host, Person guest, String libelle) {
        this.host = host;
        this.guest = guest;
        this.libelle = libelle;
    }

    // GETTERS

    public Person getHost() {
        return this.host;
    }

    public Person getGuest() {
        return this.guest;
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

    public void evaluateAffinity() {
        // Logique fonction à faire
        this.affinityScore = DEFAULT_AFFINITY_SCORE;

        // Gestion critère de type "boolean"
        // si c'est true, un critère n'est pas respecté donc on pénalise le score
        if (foodHandler()) this.affinityScore += 10;
        if (animalHandler()) this.affinityScore += 10;
        if (oneHobbyHandler()) this.affinityScore += 10;
        // gérer historique
        
        // Gestion de l'âge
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
            this.affinityScore += (int) Math.round(scoreAge * 10); // pondération arbitraire
        }

        // Lowering the score based on the number of common hobbies on a progressive scale
        // The more common hobbies, the lower the score
        this.affinityScore *= Math.pow(0.85, this.countCommonHobbies());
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

    // The following methods return true if the criteria is respected, false otherwise.
    // They are used to evaluate the compatibility of the exchange and their result is used to calculate the affinity score.
    // They are also used to display the compatibility of the exchange.

    public boolean oneHobbyHandler() {
        String hostHobbies = this.host.getCriteriaValue(Criteria.NEED_ONE_HOBBY);
        String guestHobbies = this.guest.getCriteriaValue(Criteria.NEED_ONE_HOBBY);
        if(!this.host.getHobbies().isEmpty() && !this.guest.getHobbies().isEmpty() && (hostHobbies.equals("true") || guestHobbies.equals("true")) && countCommonHobbies() < 1){
            return false;
        }
        return true;
    }

    public boolean animalHandler() {
        String hostHasAnimal = this.host.getCriteriaValue(Criteria.HOST_HAS_ANIMAL);
        String guestAllergy = this.guest.getCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY);

        if ("true".equals(guestAllergy) && "true".equals(hostHasAnimal)) {
            return false;
        }
        return true;
    }

    public boolean genderHandler() {
        String hostPrefGender = this.host.getCriteriaValue(Criteria.PAIR_GENDER);
        String guestGender = this.guest.getCriteriaValue(Criteria.GENDER);
        if (!hostPrefGender.equals(guestGender)) {
            return false;
        }
        return true;
    }

    public boolean foodHandler() {
        String hostFood = this.host.getCriteriaValue(Criteria.HOST_FOOD);
        String guestFood = this.guest.getCriteriaValue(Criteria.GUEST_FOOD_CONSTRAINT);
        try {
            if (!hostFood.equals(guestFood)) {
                return false;
            }
        } catch (NullPointerException e) {
            // Si l'un des critères n'est pas défini, on considère que c'est compatible
            return true;
        }
        return true;
    }

    public int birthDateHandler() {
        String hostBirthDate = this.host.getCriteriaValue(Criteria.BIRTH_DATE);
        String guestBirthDate = this.guest.getCriteriaValue(Criteria.BIRTH_DATE);
        return hostBirthDate.compareTo(guestBirthDate);
    }


    // DISPLAY
    @Override
    public String toString() {
        this.evaluateAffinity();
        String res = "In the exchange featuring [" +
                    "host: " + this.host.tinyToString() +
                    ", guest: " + this.guest.tinyToString() ;
        if (this.libelle != null && !this.libelle.isEmpty()) {
            res+=", libelle: '" + this.libelle + '\'' +
                    ']';
        } else {
            res += ']';
        }
        return res+= ", the affinity score is: " + this.affinityScore + ".";
    }
}