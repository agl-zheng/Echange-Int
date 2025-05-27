package current;

import java.util.*;

public class CountryVisit {
    private String guestCountry;
    private String hostCountry;

    private List<Exchange> exchanges;

    // First argument is the guest country, second is the host country
    public CountryVisit(String guestCountry, String hostCountry) {
        this.guestCountry = guestCountry.toLowerCase();
        this.hostCountry = hostCountry.toLowerCase();
        this.exchanges = new ArrayList<Exchange>();
    }

    public void addExchange(Exchange exchange) {
        exchange.evaluateAffinity();
        try {
            if (exchange.getGuest().getCountry().equals(this.guestCountry) &&
                exchange.getHost().getCountry().equals(this.hostCountry)) {
                // Valid exchange, add it
            } else {
                System.out.println("Exchange " + exchange + " does not match the countries of this visit.");
                return; // Skip this exchange if it does not match the countries
            }
        } catch (NullPointerException e) {
            System.out.println("One of the persons in the exchange is null: " + e.getMessage());
            return; // Skip this exchange if any person is null
        } catch (Exception e) {
            System.out.println("Error while adding exchange: " + e.getMessage());
            return; // Skip this exchange if any other error occurs
        }
        // If we reached this point, the exchange is valid and can be added
        this.exchanges.add(exchange);
    }

    public void addArbitraryExchange(Person p1, Person p2) {
        Exchange e = new Exchange(p1, p2);
        e.evaluateAffinity();
        this.exchanges.add(e);
    }

    public List<Exchange> getBestExchanges() {
        List<Exchange> bestExchanges = new ArrayList<Exchange>();
        List<Person> hostPersons = new ArrayList<Person>();
        List<Person> guestPersons = new ArrayList<Person>();
        // Adding the persons to the lists
        for (Exchange e : exchanges) {
            if (e.getHost().getCountry().equals(this.hostCountry)) {
                hostPersons.add(e.getHost());
            }
            if (e.getGuest().getCountry().equals(this.guestCountry)) {
                guestPersons.add(e.getGuest());
            }
        }

        double minSum = Double.MAX_VALUE;
        List<Exchange> bestExchangesTemp = new ArrayList<Exchange>();
        for (int hostIdx = 0 ; hostIdx < hostPersons.size() ; hostIdx++) {
            List<Integer> usedHostIdx = new ArrayList<Integer>();
            List<Integer> usedGuestIdx = new ArrayList<Integer>();
            for (int guestIdx = 0 ; guestIdx < guestPersons.size() ; guestIdx++) {
                if (usedHostIdx.contains(hostIdx) || usedGuestIdx.contains(guestIdx)) {
                    continue; // Skip if this host or guest has already been used
                }
                Exchange e = new Exchange(hostPersons.get(hostIdx), guestPersons.get(guestIdx));
                e.evaluateAffinity();
                double currentSum = e.evaluateAffinity();
                
                // Check if this exchange is better than the best found so far
                if (currentSum < minSum) {
                    minSum = currentSum;
                    bestExchangesTemp.clear(); // Clear previous best exchanges
                    bestExchangesTemp.add(e); // Add the new best exchange
                } else if (currentSum == minSum) {
                    bestExchangesTemp.add(e); // Add to the list of best exchanges
                }
                
                usedHostIdx.add(hostIdx);
                usedGuestIdx.add(guestIdx);
            }
        }
        return bestExchangesTemp;
    }

    // DISPLAY 
    public String toString() {
        String res = "";
        for (Exchange e : exchanges) res+= e + "\n";
        return res ;
    }
}
