package current;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

// Cette classe gère les personnes à partir d'un fichier CSV.
// Elle n'a pas de constructeur.

public class PeopleManager {
    List<Person> people = new ArrayList<Person>();

    // Gestion chemin paramétré
    // Plus tard, gérer les différents OS
    final static String myPath = "res/";
    final static String myFile = "FewStudents.csv";
    final static String myFilePath = myPath + myFile;

    // Version IA, refaire pour réviser CTP !
    public void readCSV() {
        try (BufferedReader br = new BufferedReader(new FileReader(PeopleManager.myFilePath))) {
            String headerLine = br.readLine();
            if (headerLine == null) return; // le fichier est vide
            String[] headers = headerLine.split(",");
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",",-1); // -1 pour garder les valeurs même si elles contiennent des virgules
                if (values.length != headers.length) continue;

                String forename = "";
                String name = "";
                HashMap<Criteria, String> criteriaValues = new HashMap<>();
                ArrayList<String> hobbies = new ArrayList<>();

                for (int i = 0; i < headers.length; i++) {
                    String col = headers[i].trim().toUpperCase();
                    String val = values[i].trim();
                    if (val.isEmpty()) continue;

                    // Suppose columns "FIRSTNAME" and "LASTNAME" for names
                    if (col.equals("FORENAME")) forename = val;
                    else if (col.equals("NAME")) name = val;
                    // Suppose column "HOBBIES" contains hobbies separated by ';'
                    else if (col.equals("HOBBIES")) {
                        String[] hobbyArr = val.split(";");
                        for (String h : hobbyArr) {
                            if (!h.trim().isEmpty()) hobbies.add(h.trim());
                        }
                    }
                    // Otherwise, try to match with Criteria
                    else {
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
                    people.add(p);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Fichier non trouvé : " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier CSV : " + e.getMessage());
        }
    }

    public static void displayPeople(List<Person> people) {
        for (Person p : people) {
            System.out.println("-------------------------------------------------------------------------");
            System.out.println(p);
        }
    }
}