package current;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Real situations using different csv files
public class CountryVisitTest {

    private PeopleManager handler;

    @BeforeEach
    public void initTest() {
        handler = new PeopleManager("StackOfStudents") {};
        handler.readCSV();
        handler.sortByCountry();
    }

    @Test 
    public void testPoland() {
        handler.firstWillVisitSecond("poland", "italy");
    }
}