package application;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * This program helps you revise Java I/O streams and exception handling.
 * It demonstrates reading from and writing to a file, and handling exceptions.
 */
public class FluxAndExceptionsDemo {
    public static void main(String[] args) {
        String filename = "demo.txt";

        List<Person> persons = new ArrayList<Person>() ;

        Person alice = new Person("Alice", "Smith");
        alice.addCriteriaValue(Criteria.COUNTRY_OF_ORIGIN, "1414");
        Person bob = new Person("Bob", "Johnson");
        Person charlie = new Person("Charlie", "Chep");

        persons.add(alice);
        persons.add(bob);
        persons.add(charlie);

        // 1. Write to a file using try-with-resources
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("ID,COUNTRY\n");
            for (Person p : persons) {
                writer.write("" + p.getID() + "," + p.getCountry() + "\n");
            }
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

        List<Integer> IDs = new ArrayList<Integer>() ;
        List<String> Countrys = new ArrayList<String>() ;

        try(Scanner scanner = new Scanner(new File(filename))) {
            if (!scanner.hasNextLine()) return; // Empty file
            String headerLine = scanner.nextLine();
            String[] headers = headerLine.split(",");
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] values = line.split(",", -1);
                if (values.length != headers.length) continue;

                for (int i = 0 ; i < headers.length ; i++) {
                    String col = headers[i].trim();
                    String val = values[i].trim();

                    if(col.equals("ID")) {
                        IDs.add(Integer.valueOf(val));
                    }
                    if(col.equals("COUNTRY")) {
                        Countrys.add(val);
                    }
                }
            }
        } catch(FileNotFoundException e) {
            System.out.println(e.getMessage()) ;
        }

        System.out.println("IDS " + IDs) ;

        System.out.println("Countrys " + Countrys) ;

        // 2. Read from the file using try-with-resources
        try (Scanner s = new Scanner(new File(filename))) {
            String line;
            System.out.println("Reading file content:");
            while (s.hasNextLine()) {
                line = s.nextLine() ;
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        // 3. Ask user for a number and handle bad input
        
        int number = 0 ;
        try(Scanner scanner = new Scanner(System.in)){
            System.out.print("Enter a number: ");
            number = Integer.parseInt(scanner.nextLine());
            System.out.println("You entered: " + number);
        } catch (NumberFormatException e) {
            System.out.println("That's not a valid number!");
        }

        // 4. Demonstrate custom exception
        try {
            checkPositive(number);
        } catch (NegativeNumberException e) {
            System.out.println("Custom exception caught: " + e.getMessage());
        }
    }

    // Custom method that throws an exception
    public static void checkPositive(int n) throws NegativeNumberException {
        if (n < 0) throw new NegativeNumberException("Number is negative: " + n);
    }
}

// Custom exception class
class NegativeNumberException extends Exception {
    public NegativeNumberException(String msg) {
        super(msg);
    }
}