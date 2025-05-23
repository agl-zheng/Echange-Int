package current;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

public abstract class PersonHandler {
    List<Person> people = new ArrayList<Person>();

    // Gestion chemin paramétré
    // Plus tard, gérer les différents OS
    final static String myPath = "src/res/";
    final static String myFile = "people.csv";
    final static String myFilePath = myPath + myFile;

    // Version IA, refaire pour réviser CTP !
    public void readCSV() {
        try (BufferedReader br = new BufferedReader(new FileReader(PersonHandler.myFilePath))) {
            String headerLine = br.readLine();
            if (headerLine == null) return; // le fichier est vide
            String[] headers = headerLine.split(",");
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length != headers.length) continue;

                String firstName = "";
                String lastName = "";
                HashMap<Criteria, String> criteriaValues = new HashMap<>();
                ArrayList<String> hobbies = new ArrayList<>();

                for (int i = 0; i < headers.length; i++) {
                    String col = headers[i].trim().toUpperCase();
                    String val = values[i].trim();
                    if (val.isEmpty()) continue;

                    // Suppose columns "FIRSTNAME" and "LASTNAME" for names
                    if (col.equals("FIRSTNAME")) firstName = val;
                    else if (col.equals("LASTNAME")) lastName = val;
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
                if (!firstName.isEmpty() && !lastName.isEmpty()) {
                    Person p = new Person(firstName, lastName, criteriaValues, hobbies);
                    people.add(p);
                }
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la lecture du fichier CSV : " + e.getMessage());
        }
    }
}