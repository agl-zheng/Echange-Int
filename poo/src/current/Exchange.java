package current;

import static org.junit.jupiter.api.Assertions.fail;

import java.util.ArrayList;

public class Exchange {
    private Person host;
    private Person guest;
    private String libelle;
    

    // Constructeurs surchargés
    public Exchange(Person host, Person guest) {
        this(host,guest,"");
    }

    public Exchange(Person host, Person guest, String libelle) {
        this.host = host;
        this.guest = guest;
        this.libelle = libelle;
    }

    public Exchange(Person host, Person guest, String libelle, ArrayList<String> rules) {
        this(host,guest,libelle);
    }

    // Getters

    public Person getHost() {
        return this.host;
    }

    public Person getGuest() {
        return this.guest;
    }

    // Vérifie la compatibilité entre le host et le guest
    // TODO: Mettre les cas ou les critères ne sont pas définies ou les obliger à les mettre donc changer les tests
    public boolean isCompatible() {
        // Gestion des animaux
        String hostHasAnimal = this.host.getCriteriaValue(Criteria.HOST_HAS_ANIMAL);
        String guestAllergy = this.guest.getCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY);

        if ("true".equals(guestAllergy) && "true".equals(hostHasAnimal)) {
            return false;
        }

        // Gestion du genre
        String hostPrefGender = this.host.getCriteriaValue(Criteria.PREFERENCE_GENDER);
        String guestGender = this.guest.getCriteriaValue(Criteria.GENDER);
        if (!hostPrefGender.equals(guestGender)) {
            return false;
        }

        String hostHobby = this.host.getCriteriaValue(Criteria.NEED_ONE_HOBBY);
        String guestHobby = this.guest.getCriteriaValue(Criteria.NEED_ONE_HOBBY);
        if(!this.host.getHobby().isEmpty() && !this.guest.getHobby().isEmpty() && (hostHobby.equals("true") || guestHobby.equals("true")) && countCommonHobby() < 1){
            return false;
        }
        return true;
    }

    // Certains pays ont des règles spécifiques
    // Par exemple, un étudiant français doit avoir au moins un critère satisfait avec 
    // son pair car sinon le risque de cassure ets trop important.

    //Donne le nombre de centre d'interrêt en commun
    public int countCommonHobby(){
        ArrayList<String> hostHobby = this.host.getHobby();
        ArrayList<String> guestHobby = this.guest.getHobby();
        int commonHobbies = 0;
        for (String hobby : hostHobby) {
            if (guestHobby.contains(hobby)) {
                commonHobbies++;
            }
        }
        return commonHobbies;
    }

    // Obsolète
    // public String isThereSpecificCountryRules() {
    //     this.rules.add(this.host.meetingSpecificCountryRules());
    //     this.rules.add(this.guest.meetingSpecificCountryRules());
    // }

    @Override
    public String toString() {
        if (this.libelle != null && !this.libelle.isEmpty()) {
            return "Exchange{" +
                    "host=" + this.host +
                    ", guest=" + this.guest +
                    ", libelle='" + this.libelle + '\'' +
                    '}';
        }
        return "Exchange{" +
                "host=" + this.host +
                ", guest=" + this.guest +
                '}';
    }
}