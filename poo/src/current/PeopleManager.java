package current;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

// This class handles the persons from the CSV File
// Its role is to associate history to the persons, and persons to their country
// Globally, this class acts as the main medium between the user and the code
// It is meant to be called in a "Main" class, as visible in the class 

public class PeopleManager {
    // Everyone from the CSV file
    protected List<Person> rawPeople = new ArrayList<Person>();

    // A country featuring its people
    protected Map<String, List<Person>> peopleByCountry = new HashMap<String, List<Person>>();

    // A country visiting another (first is the guest, second is the host)
    protected Map<String, String> countriesAssociations = new HashMap<String, String>(); 

    // Exchanges between people, with their affinity scores
    protected List<CountryVisit> countryVisits = new ArrayList<CountryVisit>();

    // History of the past exchanges (Static)
    public static List<Exchange> history = new ArrayList<Exchange>();
    
    // Some file names | file paths
    // Final paths that may not be modified

    // Resources path
    final static String myPath = "res/";

    // Serialized exports
    final static String myHistoryFile = "SerializedVisitHistory";
    final static String myHistoryPath = myPath + myHistoryFile;

    // Readable exports (won't be used in the program further)
    final static String myHumanlyReadableFile = "HumanlyReadableVisitHistory.csv";
    final static String myHumanlyReadablePath = myPath + myHumanlyReadableFile;

    // Changeable paths (Person database)
    String myPersonFile ; // Called in constructor
    String myPeoplePath ;

    // CONSTRUCTORS

    // A file given by default
    public PeopleManager() {
        this("StackOfStudents");
    }

    // Using the file specified
    public PeopleManager(String fileName) {
        this.myPersonFile = fileName+".csv";
        this.myPeoplePath = myPath + this.myPersonFile;
    }

    // CSV Import
    // Version IA, refaire pour réviser CTP !
    public void readCSV() {
        try (Scanner scanner = new Scanner(new File(this.myPeoplePath))) {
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
                        /* Important mention :
                        The Criteria validation and check for its validity is in the Person class.
                        It is called when adding a new criteria.
                        If it is not valid, whether concerning the type or the value entered, the Criteria won't be added and marked as empty.
                        But for our logic, the person will still be added. The invalid criteria will just be ignored and converted to empty.
                        */ 
                        
                        try {
                            Criteria crit = Criteria.valueOf(col);
                            criteriaValues.put(crit, val);
                        } catch (IllegalArgumentException e) {
                            // Ignore unknown columns
                        }
                    }
                }
                if (!forename.isEmpty() && !name.isEmpty()) {
                    // Creating the person
                    Person p = new Person(forename, name, criteriaValues, hobbies);

                    // Checking incoherence in the Person criterias (check function doc)
                    // If there is one, we won't add this person to the practical dataset
                    if (p.isThereIncoherence()) {
                        System.out.println("Sorry, but " + p.tinyToString() + " had an animal while being allergic to them... We can't trust this person.");
                    }
                    else { 
                        rawPeople.add(p);
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé : " + e.getMessage());
        }
    }

    // CSV Export
    public void exportCSV() {
        try (FileWriter fw = new FileWriter(myHumanlyReadablePath)) {
            fw.write("HOST_COUNTRY,GUEST_COUNTRY,START_DATE,END_DATE,HOST_ID,GUEST_ID,AFFINITY_SCORE\r\n");
            for (CountryVisit visit : this.countryVisits) {
                String hostCountry = visit.getHostCountry();
                String guestCountry = visit.getGuestCountry();
                String startDate = "";
                if (visit.getStart() != null) startDate = visit.getStart().toString();
                String endDate = "";
                if (visit.getEnd() != null) endDate = visit.getEnd().toString();
                for (Exchange e : visit.getBestExchangesBruteforce()) {
                    int hostId = e.getHost().getID();
                    int guestId = e.getGuest().getID();
                    double score = e.evaluateAffinity();
                    fw.write(hostCountry + "," + guestCountry + "," + startDate + "," + endDate + "," +
                            hostId + "," + guestId + "," + String.format("%.2f", score) + "\r\n");
                }
            }
        } catch (Exception e) {
            System.out.println("Writing error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // SERIALIZATION 

    // We will save exchanges labelled as the best exchanges possible
    // As these best exchanges are done, they are part of history
    // Adding everything on one only stream to do things properly
    public void serializeExchanges() {
        List<Exchange> allExchanges = new ArrayList<>();
        for (CountryVisit visit : this.countryVisits) {
            for (Exchange e : visit.getBestExchanges()) {
                System.out.println(e);
                allExchanges.add(e);
            }
        }
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(PeopleManager.myHistoryPath))) {
            oos.writeObject(allExchanges);
        } catch (Exception e) {
            System.out.println(e.getStackTrace());
        }
    }


    // Associating history
    public void updateLocalHistory() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(new File(PeopleManager.myHistoryPath)))) {
            // Read the list of exchanges
            // History is now the list of exchanges read from the file
            PeopleManager.history = (List<Exchange>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SORTING

    // Sorting the people by their country using a map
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

    // Creating country visits based on the associations
    // All the Person from the CSV File will be added to the country visit following the guest | host nature of their country in the visit
    public void createVisits() {
        for (Map.Entry<String, String> entry : this.countriesAssociations.entrySet()) {
            String guestCountry = entry.getKey();
            String hostCountry = entry.getValue();

            List<Person> guestPersons = this.peopleByCountry.get(guestCountry);
            List<Person> hostPersons = this.peopleByCountry.get(hostCountry);

            if (guestPersons != null && hostPersons != null) {
                CountryVisit visit = new CountryVisit(guestCountry, hostCountry);
                visit.addGuests(guestPersons);
                visit.addHosts(hostPersons);
                this.countryVisits.add(visit);
            }
        }
    }

    // GETTERS

    // Get a CountryVisit object matching the countries in argument
    public CountryVisit getCountryVisit(String country1, String country2) {
        for (CountryVisit visit : this.countryVisits) {
            if (visit.getGuestCountry().equalsIgnoreCase(country1) && visit.getHostCountry().equalsIgnoreCase(country2)) {
                return visit;
            }
        }
        return null; // No visit found
    }

    // DISPLAY
    public static void displayPeople(List<Person> people) {
        for (Person p : people) {
            System.out.println("-------------------------------------------------------------------------");
            System.out.println(p);
        }
    }
}