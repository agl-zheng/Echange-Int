package current;

import static org.junit.jupiter.api.Assertions.assertEquals;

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
    public void testEighteenDelightedExchanges() {
        handler.firstWillVisitSecond("poland", "italy");
        handler.createVisits();

        CountryVisit visit = handler.getCountryVisit("poland", "italy");
        assertEquals("poland", visit.getGuestCountry());
        assertEquals("italy", visit.getHostCountry());

        // 18 best exchanges (18 polish people visiting 20 italian people)
        assertEquals(visit.getBestExchangesBruteforce().size(), 18);
    }

    @Test 
    public void testRoomForTwoPoorItalians() {
        handler.firstWillVisitSecond("poland", "italy");
        handler.firstWillVisitSecond("spain", "italy");

        handler.createVisits();
        CountryVisit visit1 = handler.getCountryVisit("poland", "italy");
        CountryVisit visit2 = handler.getCountryVisit("spain", "italy");

        assertEquals("poland", visit1.getGuestCountry());
        assertEquals("italy", visit1.getHostCountry());
        assertEquals("spain", visit2.getGuestCountry());
        assertEquals("italy", visit2.getHostCountry());

        assertEquals(visit1.getBestExchangesBruteforce().size(), 18);
        // As we saw, there are 2 italian people that are not associated to any polish person. So there are two left !

        assertEquals(visit2.getBestExchangesBruteforce().size(), 2);
        // There were 14 spanish people though. It shows that the 18 italians associated to polish people are not available for any further exchange !
        

    }
}