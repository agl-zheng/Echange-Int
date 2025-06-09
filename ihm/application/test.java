package application;

import java.util.ArrayList;
import java.util.List;

public class test {
    public static void main(String[] args){
        PeopleManager handler = new PeopleManager("StackOfStudents");
        PeopleManager.alwaysCheckCSVInputs = false;
        
        handler.readCSV();
        handler.sortByCountry();
        List<CountryVisit> cv = handler.getCountryVisitsFromHistory();
        // System.out.println(handler.history.get(0).getHost().);
        
        // System.out.println(cv.get(0));
        
    }
}
