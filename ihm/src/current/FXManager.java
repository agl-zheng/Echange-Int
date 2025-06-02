package current ;

import java.time.LocalDate;

public class FXManager extends PeopleManager {
    public FXManager(String file) {
        super(file);
    }

    public void displayCurrentExchanges() {
        LocalDate today = LocalDate.now();

        // Parcourt toutes les visites de pays pour afficher les échanges en cours aujourd'hui
        for (CountryVisit visit : this.countryVisits) {
            LocalDate start = visit.getStart();
            LocalDate end = visit.getEnd();
            if ((today.isEqual(start) || today.isAfter(start)) && (today.isEqual(end) || today.isBefore(end))) {
                System.out.println("Visite en cours : " + visit);
                for (Exchange ex : visit.getBestExchanges()) {
                    System.out.println("  " + ex);
                }
            }
        }
    }
}