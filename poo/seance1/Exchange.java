public class Exchange {
    private Person host;
    private Person guest;

    public Exchange(Person host, Person guest) {
        this.host = host;
        this.guest = guest;
    }

    public Person getHost() {
        return host;
    }

    public Person getGuest() {
        return guest;
    }

    // Vérifie la compatibilité entre le host et le guest
    public boolean isCompatible() {
        String hostHasAnimal = host.getCriteriaValue(Criteria.HOST_HAS_ANIMAL);
        String guestAllergy = guest.getCriteriaValue(Criteria.GUEST_ANIMAL_ALLERGY);

        // Exemple de règle : un guest allergique ne peut pas être hébergé par un host avec un animal
        if ("true".equals(guestAllergy) && "true".equals(hostHasAnimal)) {
            return false;
        }

        String hostPrefGender = host.getCriteriaValue(Criteria.PREFERENCE_GENDER);
        String guestGender = guest.getCriteriaValue(Criteria.GENDER);

        if (!hostPrefGender.equals(guestGender)) {
            return false;
        }

        // Ajouter d'autres règles de compatibilité ici
        return true;
    }

    @Override
    public String toString() {
        return "Exchange{" +
                "host=" + host +
                ", guest=" + guest +
                '}';
    }
}