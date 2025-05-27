package current;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// Cette classe gère les personnes à partir d'un fichier CSV.
// Elle n'a pas de constructeur.

public class PeopleManager {
    // Everyone from the CSV file
    protected List<Person> rawPeople = new ArrayList<Person>();

    // A country featuring its people
    protected Map<String, List<Person>> peopleByCountry = new HashMap<String, List<Person>>();

    // A country visiting another (first is the guest, second is the host)
    protected Map<String, String> countriesAssociations = new HashMap<String, String>(); 

    // Exchanges between people, with their affinity scores
    protected List<CountryVisit> countriesVisits = new ArrayList<CountryVisit>();

    // Gestion chemin paramétré
    // Plus tard, gérer les différents OS
    final static String myPath = "res/";
    String myFile = "LotOfStudents.csv";
    String myFilePath = myPath + myFile;

    // Building and associating a file
    public PeopleManager(String fileName) {
        this.myFile = fileName+".csv";
        this.myFilePath = myPath + this.myFile;
    }

    // Version IA, refaire pour réviser CTP !
    public void readCSV() {
        try (Scanner scanner = new Scanner(new File(this.myFilePath))) {
            if (!scanner.hasNextLine()) return; // fichier vide
            String headerLine = scanner.nextLine();
            String[] headers = headerLine.split(",");
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(",", -1);
                if (values.length != headers.length) continue;

                String forename = "";
                String name = "";
                HashMap<Criteria, String> criteriaValues = new HashMap<>();
                ArrayList<String> hobbies = new ArrayList<>();

                for (int i = 0; i < headers.length; i++) {
                    String col = headers[i].trim().toUpperCase();
                    String val = values[i].trim();
                    if (val.isEmpty()) continue;

                    if (col.equals("FORENAME")) forename = val;
                    else if (col.equals("NAME")) name = val;
                    else if (col.equals("HOBBIES")) {
                        String[] hobbyArr = val.split(";");
                        for (String h : hobbyArr) {
                            if (!h.trim().isEmpty()) hobbies.add(h.trim());
                        }
                    } else {
                        try {
                            Criteria crit = Criteria.valueOf(col);
                            criteriaValues.put(crit, val);
                        } catch (IllegalArgumentException e) {
                            // Ignore unknown columns
                        }
                    }
                }
                if (!forename.isEmpty() && !name.isEmpty()) {
                    Person p = new Person(forename, name, criteriaValues, hobbies);
                    rawPeople.add(p);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé : " + e.getMessage());
        }
    }

    public static void displayPeople(List<Person> people) {
        for (Person p : people) {
            System.out.println("-------------------------------------------------------------------------");
            System.out.println(p);
        }
    }

    // SORTING

    public void sortByCountry() {
        for (Person p : this.rawPeople) {
            String country = p.getCriteriaValue(Criteria.COUNTRY_OF_ORIGIN);
            if (country == null || country.isEmpty()) continue; // Skip if no country

            List<Person> countryList = peopleByCountry.getOrDefault(country, new ArrayList<>());
            countryList.add(p);
            peopleByCountry.put(country, countryList);
        }
    }

    // A country visiting another

    public void firstWillVisitSecond(String country1, String country2) {
        try {
            this.countriesAssociations.put(country1, country2);
        } catch (NullPointerException e) {
            System.out.println("One of the countries is associated to a null value : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error while associating the countries : " + e.getMessage());
        }   
    }

    // ASSOCIATING SCORES

    // Exchange associated to an affinity score
    // we'll try any exchange possible, in a bruteforce logic

    // Associating scores from a guest country to a host country

    public void associateScores() {
        try {
            for (String country1 : this.countriesAssociations.keySet()) {
                String country2 = this.countriesAssociations.get(country1);
                if (country2 == null || country2.isEmpty()) continue; // Skip if no host country

                List<Person> guests = peopleByCountry.get(country1);
                List<Person> hosts = peopleByCountry.get(country2);

                if (guests == null || hosts == null) continue; // Skip if no guests or hosts

                // Once we arrived here, we are sure there will be some people

                CountryVisit visit = new CountryVisit(country1, country2);

                for (Person guest : guests) {
                    for (Person host : hosts) {
                        Exchange e = new Exchange(host, guest);
                        // The score is stored in the exchange object, no need for a separate variable
                        e.evaluateAffinity();
                        visit.addExchange(e);
                    }
                }
                this.countriesVisits.add(visit);
            }         
        } catch (NullPointerException e) {
            System.out.println("One of the countries is associated to a null value : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error while associating the scores : " + e.getMessage());
        }
    }
    // MATCHING
}