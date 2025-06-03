public void serializeExchanges() {
    // Recharge l'historique actuel
    this.updateLocalHistory();
    List<Exchange> newExchanges = new ArrayList<>();

    for (CountryVisit visit : this.countryVisits) {
        for (Exchange e : visit.getBestExchanges()) {
            boolean alreadyExists = PeopleManager.history.stream().anyMatch(
                old -> old.getHost().getID() == e.getHost().getID()
                    && old.getGuest().getID() == e.getGuest().getID()
                    && visit.getYear() == old.getYear() // Assure-toi que Exchange a bien getYear()
            );
            if (!alreadyExists) {
                newExchanges.add(e);
            }
        }
    }

    PeopleManager.history.addAll(newExchanges);

    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PeopleManager.SERIALIZED_VISIT_HISTORY_PATH))) {
        oos.writeObject(PeopleManager.history);
    } catch (Exception e) {
        System.out.println("Serialization error: " + e.getMessage());
    }
}