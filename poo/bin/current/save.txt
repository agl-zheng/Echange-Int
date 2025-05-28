package current;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CountryVisit {
    private String guestCountry;
    private String hostCountry;

    private List<Person> guestPersons = new ArrayList<>();
    private List<Person> hostPersons = new ArrayList<>();
    
    private List<Exchange> bestExchanges;

    // First argument is the guest country, second is the host country
    public CountryVisit(String guestCountry, String hostCountry) {
        this.guestCountry = guestCountry.toLowerCase();
        this.hostCountry = hostCountry.toLowerCase();
    }

    // "SETTERS"

    public void addArbitraryExchange(Person p1, Person p2) {
        Exchange e = new Exchange(p1, p2);
        e.evaluateAffinity();
        this.bestExchanges.add(e);
    }
    
    // Adding guests
    public void addGuests(List<Person> guests) {
        for (Person p : guests) {
            if (p.getCriteriaValue(Criteria.COUNTRY_OF_ORIGIN).equalsIgnoreCase(this.guestCountry)) {
                this.guestPersons.add(p);
            }
        }
    }

    // Adding hosts
    public void addHosts(List<Person> hosts) {
        for (Person p : hosts) {
            if (p.getCriteriaValue(Criteria.COUNTRY_OF_ORIGIN).equalsIgnoreCase(this.hostCountry)) {
                this.hostPersons.add(p);
            }
        }
    }

    /*
    On génère toutes les permutations possibles des guests.
    Pour chaque permutation, on associe le i-ème host au i-ème guest et on calcule la somme des affinités.
    On garde la combinaison qui donne la somme minimale.
    Cette méthode garantit le meilleur appariement possible, mais n’est utilisable que pour de petits effectifs.
    */

    public List<Exchange> getBestExchangesBruteforce() {
        List<Person> hosts = new ArrayList<>(hostPersons);
        List<Person> guests = new ArrayList<>(guestPersons);

        // FIX C PAS BON CA !!!! KASIA
        int n = Math.min(hosts.size(), guests.size());

        List<Exchange> best = null;
        double minSum = Double.MAX_VALUE;

        // Génère toutes les permutations possibles des guests
        List<List<Person>> permutations = new ArrayList<>();
        permute(guests, 0, permutations);

        for (List<Person> permutedGuests : permutations) {
            double sum = 0;
            List<Exchange> current = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                Exchange e = new Exchange(hosts.get(i), permutedGuests.get(i));
                sum += e.evaluateAffinity();
                current.add(e);
            }
            if (sum < minSum) {
                minSum = sum;
                best = new ArrayList<>();
                for (Exchange ex : current) {
                    best.add(new Exchange(ex.getHost(), ex.getGuest()));
                }
            }
        }
        System.out.println("Bruteforce Total Affinity: " + minSum);
        this.bestExchanges = best;
        return this.bestExchanges;
    }

    // Génère toutes les permutations d'une liste (algorithme classique)
    private void permute(List<Person> arr, int k, List<List<Person>> result) {
        if (k == arr.size()) {
            result.add(new ArrayList<>(arr));
        } else {
            for (int i = k; i < arr.size(); i++) {
                Collections.swap(arr, i, k);
                permute(arr, k + 1, result);
                Collections.swap(arr, k, i);
            }
        }
    }

    // Méthode gloutonne : rapide, mais ne garantit pas le meilleur appariement
    // À utiliser pour de grands effectifs

    public List<Exchange> getBestExchangesGreedy() {
        List<Exchange> result = new ArrayList<>();
        Set<Person> usedHosts = new HashSet<>();
        Set<Person> usedGuests = new HashSet<>();

        while (usedHosts.size() < this.hostPersons.size() && usedGuests.size() < this.guestPersons.size()) {
            Exchange best = null;
            double minAffinity = Double.MAX_VALUE;
            Person bestHost = null;
            Person bestGuest = null;

            for (Person host : hostPersons) {
                if (usedHosts.contains(host)) continue;
                for (Person guest : guestPersons) {
                    if (usedGuests.contains(guest)) continue;
                    Exchange e = new Exchange(host, guest);
                    double affinity = e.evaluateAffinity();
                    if (affinity < minAffinity) {
                        minAffinity = affinity;
                        best = e;
                        bestHost = host;
                        bestGuest = guest;
                    }
                }
            }
            if (best != null) {
                result.add(best);
                usedHosts.add(bestHost);
                usedGuests.add(bestGuest);
            } else {
                break; // plus de couples possibles
            }
        }
        double totalAffinity = result.stream().mapToDouble(Exchange::evaluateAffinity).sum();
        System.out.println("Greedy Total Affinity: " + totalAffinity);
        this.bestExchanges = result;
        return this.bestExchanges;
    }
    // DISPLAY 
}
